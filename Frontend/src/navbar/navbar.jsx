import './navbar.css'

function Navbar() {
  return (
    <header className="navbar">
      <a className="brand" href="#home">ExpenseFlow</a>

      <nav className="nav-links" aria-label="Primary navigation">
        <a href="#dashboard">Dashboard</a>
        <a href="#expenses">Expenses</a>
        <a href="#reports">Reports</a>
      </nav>
      <a className="nav-action" href="#add-expense">+ Add Expense</a>
    </header>
  )
}

export default Navbar;