import { Link, Route, Routes } from 'react-router-dom'
import './App.css'
import AboutUs from './pages/AboutUs'
import Counter from './pages/Counter'
import Properties from './pages/Properties'
import Home from './pages/Home'

function App() {
  return (
    <div>
      <ul>
        <li>
          <Link to='/home'>Home</Link>
        </li>
        <li>
          <Link to='/counter'>Counter</Link>
        </li>
        <li>
          <Link to='/properties'>Properties</Link>
        </li>
        <li>
          <Link to='/about-us'>About Us</Link>
        </li>
      </ul>

      <Routes>
        <Route
          path='home'
          element={<Home />}
        />

        <Route
          path='about-us'
          element={<AboutUs />}
        />

        <Route
          path='counter'
          element={<Counter />}
        />

        <Route
          path='properties'
          element={<Properties />}
        />
      </Routes>
    </div>
  )
}

export default App
