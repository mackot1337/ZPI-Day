function HomePage({ user, onOpenList }) {
  return (
    <main>
      <h1>Strona główna</h1>
      <p>{user.firstName} {user.lastName}</p>
      <button onClick={onOpenList}>Spis projektów</button>
    </main>
  )
}

export default HomePage
