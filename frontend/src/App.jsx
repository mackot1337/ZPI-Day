import { useState } from 'react'
import DayProgramPage from './pages/DayProgramPage.jsx'
import HomePage from './pages/HomePage.jsx'
import LoginPage from './pages/LoginPage.jsx'
import NewEventPage from './pages/NewEventPage.jsx'
import ProjectListPage from './pages/ProjectListPage.jsx'

function App() {
  const [session, setSession] = useState(null)
  const [page, setPage] = useState('home')
  const [program, setProgram] = useState(null)
  const [notice, setNotice] = useState('')

  if (!session) {
    return <LoginPage onLogin={setSession} />
  }
  if (page === 'list') {
    return <ProjectListPage session={session} onBack={() => setPage('home')} />
  }
  if (page === 'program') {
    return (
      <DayProgramPage
        session={session}
        program={program}
        notice={notice}
        onProgram={setProgram}
        onAdd={() => {
          setNotice('')
          setPage('event')
        }}
        onFinish={() => {
          setProgram(null)
          setNotice('')
          setPage('home')
        }}
      />
    )
  }
  if (page === 'event') {
    return (
      <NewEventPage
        session={session}
        program={program}
        onSaved={(updated) => {
          setProgram(updated)
          setPage('program')
        }}
        onCancel={() => setPage('program')}
      />
    )
  }
  return (
    <HomePage
      user={session.user}
      onOpenList={() => setPage('list')}
      onOpenProgram={() => {
        setProgram(null)
        setNotice('')
        setPage('program')
      }}
    />
  )
}

export default App
