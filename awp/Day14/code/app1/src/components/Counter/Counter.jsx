import React, { useState } from 'react'

function Counter() {
  // counter: getter to read the current value of state member
  // setCounter: setter to update value of state member
  const [counter, setCounter] = useState(0)

  const onIncrement = () => {
    setCounter(counter + 1)
  }

  const onDecrement = () => {
    setCounter(counter - 1)
  }

  return (
    <div>
      <h1>Counter</h1>
      <h2>value of counter = {counter}</h2>
      <h3>this is another header in component</h3>

      <button onClick={onIncrement}>increment</button>
      <button onClick={onDecrement}>decrement</button>
    </div>
  )
}

export default Counter
