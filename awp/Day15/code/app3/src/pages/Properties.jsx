import React, { useEffect } from 'react'

function Properties() {
  // handle component loaded/mounted event
  useEffect(() => {
    // this function gets executed immediately after the component is loaded
    console.log(`Properties component is loaded`)

    return () => {
      // this function gets called when component is unloaded
      console.log('Properties component is unloaded')
    }
  }, [])

  return (
    <div>
      <h1>Properties</h1>
    </div>
  )
}

export default Properties
