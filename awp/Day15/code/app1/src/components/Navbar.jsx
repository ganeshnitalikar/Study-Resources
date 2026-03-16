import React from 'react'
import { Link } from 'react-router-dom'

function Navbar() {
  return (
    <div>
      <ul>
        <li>
          <Link to='/home'>home</Link>
        </li>
        <li>
          <Link to='/home/properties'>properties</Link>
        </li>
        <li>
          <Link to='/home/add-property'>add property</Link>
        </li>
        <li>
          <Link to='/home/about-us'>about us</Link>
        </li>
        <li>
          <Link to='/home/contact-us'>contact us</Link>
        </li>
      </ul>
    </div>
  )
}

export default Navbar
