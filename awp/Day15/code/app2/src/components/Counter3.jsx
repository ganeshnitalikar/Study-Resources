import React, { useContext } from 'react'
import { CounterContext } from '../App'

function Counter3() {
  console.log(useContext(CounterContext))
  const { counter, setCounter } = useContext(CounterContext)

  const onIncrement = () => {
    setCounter(counter + 1)
  }

  const onDecrement = () => {
    setCounter(counter - 1)
  }

  return (
    <div>
      <h2>Counter3</h2>
      <div>counter: {counter}</div>
      <button onClick={onIncrement}>increment</button>
      <button onClick={onDecrement}>decrement</button>
    </div>
  )
}

export default Counter3
