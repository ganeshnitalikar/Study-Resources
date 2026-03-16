import React, { useEffect } from 'react'

function AboutUs() {
  useEffect(() => {
    console.log(`About Us Component is loaded`)

    return () => {
      // this function gets called when component is unloaded
      console.log('About us component is unloaded')
    }
  }, [])

  return (
    <div>
      <h1>About Us</h1>
    </div>
  )
}

export default AboutUs
