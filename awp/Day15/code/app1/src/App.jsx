import { Navigate, Route, Routes } from 'react-router-dom'
import './App.css'
import Login from './pages/Login'
import Home from './pages/Home'
import AboutUs from './pages/AboutUs'
import ContactUs from './pages/ContactUs'
import Properties from './pages/Properties'
import AddProperty from './pages/AddProperty'

function App() {
  return (
    <div>
      <Routes>
        <Route
          path='/'
          element={<Navigate to='/login' />}
        />
        <Route
          path='login'
          element={<Login />}
        />
        <Route
          path='home'
          element={<Home />}
        >
          <Route
            path='about-us'
            element={<AboutUs />}
          />
          <Route
            path='contact-us'
            element={<ContactUs />}
          />
          <Route
            path='properties'
            element={<Properties />}
          />
          <Route
            path='add-property'
            element={<AddProperty />}
          />
        </Route>
      </Routes>
    </div>
  )
}

export default App
