import { useState } from 'react'
import { authHeader } from '../api.js'

function LoginPage({ onLogin }) {
  const [login, setLogin] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState('')

  async function signIn(event) {
    event.preventDefault()
    setError('')
    const response = await fetch('/api/auth/me', {
      headers: { Authorization: authHeader(login, password) },
    })
    if (!response.ok) {
      setError('Wymagane logowanie.')
      return
    }
    const user = await response.json()
    if (user.role !== 'STUDENT' && user.role !== 'KOORDYNATOR') {
      setError('Ta rola nie ma jeszcze ekranu.')
      return
    }
    onLogin({ login, password, user })
  }

  return (
    <main>
      <h1>Logowanie</h1>
      <form onSubmit={signIn}>
        <p>
          <label>
            Login <input value={login} onChange={(event) => setLogin(event.target.value)} />
          </label>
        </p>
        <p>
          <label>
            Hasło <input type="password" value={password} onChange={(event) => setPassword(event.target.value)} />
          </label>
        </p>
        <button type="submit">Zaloguj</button>
      </form>
      {error && <p>{error}</p>}
    </main>
  )
}

export default LoginPage
