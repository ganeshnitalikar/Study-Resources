import React, { useEffect } from 'react'

function Home() {
  useEffect(() => {
    console.log(`Home Component is loaded`)

    return () => {
      // this function gets called when component is unloaded
      console.log('Home component is unloaded')
    }
  }, [])

  return (
    <div>
      <h1>Home</h1>
    </div>
  )
}

export default Home
