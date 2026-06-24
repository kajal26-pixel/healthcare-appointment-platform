function AuthPanel({
  accountForm,
  accountStatus,
  token,
  onAccountChange,
  onRegister,
  onLogin,
}) {
  return (
    <section className="panel">
      <h2>Account</h2>

      <form className="form">
        <label>
          Name
          <input
            name="fullName"
            type="text"
            placeholder="John Doe"
            value={accountForm.fullName}
            onChange={onAccountChange}
          />
        </label>

        <label>
          Email
          <input
            name="email"
            type="email"
            placeholder="john@example.com"
            value={accountForm.email}
            onChange={onAccountChange}
          />
        </label>

        <label>
          Password
          <input
            name="password"
            type="password"
            placeholder="Enter password"
            value={accountForm.password}
            onChange={onAccountChange}
          />
        </label>

        <div className="actions">
          <button type="button" onClick={onRegister}>
            Register
          </button>

          <button type="button" className="secondary" onClick={onLogin}>
            Login
          </button>
        </div>

        {accountStatus && <p className="status">{accountStatus}</p>}
        {token && <p className="status success">Logged In</p>}
      </form>
    </section>
  )
}

export default AuthPanel