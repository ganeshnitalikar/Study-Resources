import React from 'react'
import Navbar from '../components/Navbar'
import { Outlet } from 'react-router-dom'

function Home() {
  return (
    <div>
      <Navbar />
      <h1>Home</h1>
      <Outlet />
    </div>
  )
}

export default Home
