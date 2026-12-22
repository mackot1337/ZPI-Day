import { useState } from 'react'
import HomePage from './pages/HomePage.jsx'
import LoginPage from './pages/LoginPage.jsx'
import ProjectListPage from './pages/ProjectListPage.jsx'

function App() {
  const [session, setSession] = useState(null)
  const [page, setPage] = useState('home')

  if (!session) {
    return <LoginPage onLogin={setSession} />
  }
  if (page === 'list') {
    return <ProjectListPage session={session} onBack={() => setPage('home')} />
  }
  return <HomePage user={session.user} onOpenList={() => setPage('list')} />
}

export default App
