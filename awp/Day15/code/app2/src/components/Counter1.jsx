import React, { useContext } from 'react'
import { CounterContext, ThemeContext } from '../App'

function Counter1() {
  // use the context and get counter and setCounter
  const { counter, setCounter } = useContext(CounterContext)
  const { theme } = useContext(ThemeContext)

  const onIncrement = () => {
    setCounter(counter + 1)
  }

  const onDecrement = () => {
    setCounter(counter - 1)
  }

  return (
    <div>
      <h2>Counter1</h2>
      <h4>theme: {theme}</h4>
      <div>counter: {counter}</div>
      <button onClick={onIncrement}>increment</button>
      <button onClick={onDecrement}>decrement</button>
    </div>
  )
}

export default Counter1
