import React, { useContext } from 'react'
import { CounterContext, ThemeContext } from '../App'

function Counter2() {
  // use the context and get counter and setCounter
  const { counter, setCounter } = useContext(CounterContext)
  const { theme } = useContext(ThemeContext)

  const onIncrement = () => {
    setCounter(counter + 1)
  }

  const onDecrement = () => {
    setCounter(counter - 1)
  }

  const getBackgroundColor = () => {
    return theme == 'light' ? 'gray' : 'red'
  }

  return (
    <div>
      <h2>Counter2</h2>
      <div>counter: {counter}</div>
      <div
        style={{
          backgroundColor: getBackgroundColor(),
          width: 100,
          height: 100,
        }}
      ></div>
      <button onClick={onIncrement}>increment</button>
      <button onClick={onDecrement}>decrement</button>
    </div>
  )
}

export default Counter2
