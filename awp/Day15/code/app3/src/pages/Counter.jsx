import React, { useEffect, useState } from 'react'

function Counter() {
  useEffect(() => {
    console.log(`Counter Component is loaded`)

    return () => {
      // this function gets called when component is unloaded
      console.log('Counter component is unloaded')
    }
  }, [])

  const [counter1, setCounter1] = useState(0)
  const [counter2, setCounter2] = useState(0)
  const [square, setSquare] = useState(0)

  useEffect(() => {
    // this function gets called when there is change in state
    console.log(`state changed`)
  })

  useEffect(() => {
    console.log('counter1 is changed')
    setSquare(counter1 ** 2)
  }, [counter1])

  useEffect(() => {
    console.log('counter2 is changed')
  }, [counter2])

  return (
    <div>
      <h1>Counter</h1>
      <div>counter1: {counter1}</div>
      <div>counter2: {counter2}</div>

      <div>square of counter = {square}</div>

      <button onClick={() => setCounter1(counter1 + 1)}>update counter1</button>
      <button onClick={() => setCounter2(counter2 + 1)}>update counter2</button>
    </div>
  )
}

export default Counter
