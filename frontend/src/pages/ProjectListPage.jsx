import { useEffect, useState } from 'react'
import { authHeader } from '../api.js'

const STATUS = {
  PRZYJETA: 'PRZYJĘTA',
  DO_POPRAWY: 'DO POPRAWY',
  DO_WERYFIKACJI: 'DO WERYFIKACJI',
}

function formatDate(iso) {
  const [year, month, day] = iso.split('-')
  return day + '.' + month + '.' + year
}

function ProjectListPage({ session, onBack }) {
  const [error, setError] = useState('')
  const [list, setList] = useState(null)

  useEffect(() => {
    let cancelled = false
    async function load() {
      const response = await fetch('/api/editions/1/projects', {
        headers: { Authorization: authHeader(session.login, session.password) },
      })
      if (cancelled) {
        return
      }
      if (response.status === 500) {
        setError('Nie udało się odczytać spisu projektów. Otwórz spis ponownie.')
        return
      }
      if (!response.ok) {
        setError(await response.text())
        return
      }
      setList(await response.json())
    }
    load()
    return () => {
      cancelled = true
    }
  }, [session])

  return (
    <main>
      <h1>Spis projektów{list ? ' — ZPI-Day ' + formatDate(list.date) : ''}</h1>
      {error && <p>{error}</p>}
      {!error && !list && <p>Wczytywanie...</p>}
      {list && list.empty && <p>Brak projektów na ZPI-Day {formatDate(list.date)}.</p>}
      {list && !list.empty && (
        <table border="1" cellPadding="6">
          <thead>
            <tr>
              <th>Temat projektu</th>
              <th>Zespół</th>
              <th>Opiekun</th>
              <th>Status fiszki</th>
            </tr>
          </thead>
          <tbody>
            {list.projects.map((project) => (
              <tr key={project.projectId}>
                <td>{project.topic}</td>
                <td>{project.team}</td>
                <td>{project.supervisor}</td>
                <td>{project.cardStatus ? STATUS[project.cardStatus] : '— (brak fiszki)'}</td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
      <p>
        <button onClick={onBack}>Powrót</button>
      </p>
    </main>
  )
}

export default ProjectListPage
