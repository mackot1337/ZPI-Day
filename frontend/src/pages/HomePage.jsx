function HomePage({ user, onOpenList, onOpenProgram }) {
  return (
    <main>
      <h1>Strona główna</h1>
      <p>{user.firstName} {user.lastName}</p>
      {user.role === 'STUDENT' && <button onClick={onOpenList}>Spis projektów</button>}
      {user.role === 'KOORDYNATOR' && <button onClick={onOpenProgram}>Ułóż program dnia</button>}
    </main>
  )
}

export default HomePage
