import { useState } from 'react'
import { authHeader } from '../api.js'

function toApiTime(value) {
  if (!value) {
    return null
  }
  return value.length === 16 ? value + ':00' : value
}

function NewEventPage({ session, program, onSaved, onCancel }) {
  const [name, setName] = useState('')
  const [projectId, setProjectId] = useState('')
  const [start, setStart] = useState('')
  const [end, setEnd] = useState('')
  const [displayForm, setDisplayForm] = useState('')
  const [errors, setErrors] = useState([])
  const [resigned, setResigned] = useState(false)

  async function save(event) {
    event.preventDefault()
    setErrors([])
    const response = await fetch('/api/editions/1/program/events', {
      method: 'POST',
      headers: {
        Authorization: authHeader(session.login, session.password),
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        name,
        projectId: projectId ? Number(projectId) : null,
        start: toApiTime(start),
        end: toApiTime(end),
        displayForm: displayForm || null,
      }),
    })
    if (response.status === 400) {
      setErrors(await response.json())
      return
    }
    if (!response.ok) {
      setErrors(['Nie udało się zapisać wydarzenia.'])
      return
    }
    onSaved(await response.json())
  }

  if (resigned) {
    return (
      <main>
        <h1>Nowe wydarzenie programu</h1>
        <p>Przerwano układanie programu dnia. Wprowadzane wydarzenie nie zostało zapisane.</p>
        <button onClick={onCancel}>OK</button>
      </main>
    )
  }

  return (
    <main>
      <h1>Nowe wydarzenie programu</h1>
      {errors.length > 0 && (
        <ul>
          {errors.map((error) => (
            <li key={error}>{error}</li>
          ))}
        </ul>
      )}
      <form onSubmit={save}>
        <p>
          <label>
            Nazwa wydarzenia <input value={name} onChange={(event) => setName(event.target.value)} />
          </label>
        </p>
        <p>
          <label>
            Projekt (opcjonalnie){' '}
            <select value={projectId} onChange={(event) => setProjectId(event.target.value)}>
              <option value="">—</option>
              {program.projects.map((project) => (
                <option key={project.projectId} value={project.projectId}>
                  {project.team} — {project.topic}
                </option>
              ))}
            </select>
          </label>
        </p>
        <p>
          <label>
            Data rozpoczęcia <input type="datetime-local" value={start} onChange={(event) => setStart(event.target.value)} />
          </label>
        </p>
        <p>
          <label>
            Data zakończenia <input type="datetime-local" value={end} onChange={(event) => setEnd(event.target.value)} />
          </label>
        </p>
        <p>
          Forma pokazu{' '}
          <label>
            <input type="radio" name="forma" value="SCENA" checked={displayForm === 'SCENA'} onChange={(event) => setDisplayForm(event.target.value)} /> SCENA
          </label>{' '}
          <label>
            <input type="radio" name="forma" value="SESJA_POSTEROWA" checked={displayForm === 'SESJA_POSTEROWA'} onChange={(event) => setDisplayForm(event.target.value)} /> SESJA POSTEROWA
          </label>
        </p>
        <button type="submit">Zapisz</button>{' '}
        <button type="button" onClick={() => setResigned(true)}>Rezygnuj</button>
      </form>
    </main>
  )
}

export default NewEventPage
