import { useEffect, useState } from 'react'
import { authHeader } from '../api.js'

function formatDate(iso) {
  const [year, month, day] = iso.split('-')
  return day + '.' + month + '.' + year
}

function formatTime(value) {
  return value.slice(11, 16)
}

function formLabel(form) {
  return form === 'SESJA_POSTEROWA' ? 'SESJA POSTEROWA' : form
}

function DayProgramPage({ session, program, notice, onProgram, onAdd, onFinish }) {
  const [error, setError] = useState('')

  useEffect(() => {
    if (program) {
      return
    }
    let cancelled = false
    async function load() {
      const response = await fetch('/api/editions/1/program', {
        headers: { Authorization: authHeader(session.login, session.password) },
      })
      if (cancelled) {
        return
      }
      if (response.status === 500) {
        setError('Nie udało się odczytać projektów, decyzji lidera i programu. Otwórz układanie programu ponownie.')
        return
      }
      if (!response.ok) {
        setError(await response.text())
        return
      }
      onProgram(await response.json())
    }
    load()
    return () => {
      cancelled = true
    }
  }, [session, program, onProgram])

  return (
    <main>
      <h1>Program dnia{program ? ' — ZPI-Day ' + formatDate(program.date) : ''}</h1>
      {notice && <p>{notice}</p>}
      {error && <p>{error}</p>}
      {!error && !program && <p>Wczytywanie...</p>}
      {program && (
        <>
          <h2>Decyzje lidera</h2>
          <table border="1" cellPadding="6">
            <thead>
              <tr>
                <th>Temat projektu</th>
                <th>Zespół</th>
                <th>Decyzja lidera</th>
              </tr>
            </thead>
            <tbody>
              {program.decisions.map((decision) => (
                <tr key={decision.projectId}>
                  <td>{decision.topic}</td>
                  <td>{decision.team}</td>
                  <td>{decision.grade}</td>
                </tr>
              ))}
            </tbody>
          </table>
          <h2>Program</h2>
          <table border="1" cellPadding="6">
            <thead>
              <tr>
                <th>Rozpoczęcie</th>
                <th>Zakończenie</th>
                <th>Nazwa wydarzenia</th>
                <th>Forma pokazu</th>
                <th>Projekt</th>
              </tr>
            </thead>
            <tbody>
              {program.events.map((event) => (
                <tr key={event.eventId}>
                  <td>{formatTime(event.start)}</td>
                  <td>{formatTime(event.end)}</td>
                  <td>{event.name}</td>
                  <td>{formLabel(event.displayForm)}</td>
                  <td>{event.team || '—'}</td>
                </tr>
              ))}
            </tbody>
          </table>
          <p>
            <button onClick={onAdd}>Dodaj wydarzenie</button>{' '}
            <button onClick={onFinish}>Zakończ układanie</button>
          </p>
        </>
      )}
    </main>
  )
}

export default DayProgramPage
