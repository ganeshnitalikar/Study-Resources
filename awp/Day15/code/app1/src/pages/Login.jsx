import React from 'react'
import { useNavigate } from 'react-router-dom'

function Login() {
  const navigate = useNavigate()

  const onLogin = () => {
    navigate('/home')
  }

  return (
    <div>
      <h1>Login</h1>
      <button onClick={onLogin}>Login</button>
    </div>
  )
}

export default Login
