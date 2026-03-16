import { Link, Route, Routes } from 'react-router-dom'
import './App.css'
import AboutUs from './pages/AboutUs/AboutUs'
import Home from './pages/Home/Home'
import Login from './pages/Login/Login'
import Register from './pages/Register/Register'

function App() {
  return (
    <div>
      <h1>App Component</h1>

      <ul>
        <li>
          <Link to='/home'>Home</Link>
        </li>
        <li>
          <Link to='/about-us'>About Us</Link>
        </li>
        <li>
          <Link to='/login'>Login</Link>
        </li>
        <li>
          <Link to='/register'>Register</Link>
        </li>
      </ul>

      <Routes>
        <Route
          path='login'
          element={<Login />}
        />
        <Route
          path='register'
          element={<Register />}
        />
        <Route
          path='home'
          element={<Home />}
        />
        <Route
          path='about-us'
          element={<AboutUs />}
        />
      </Routes>
    </div>
  )
}

export default App
