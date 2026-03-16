import React from 'react'
import { useDispatch, useSelector } from 'react-redux'
import { increment, decrement } from '../features/counterSlice'

function Counter2() {
  const counter = useSelector((store) => store.counter.value)

  // get the dispatch function reference
  const dispatch = useDispatch()

  return (
    <div>
      <h2>Counter 2</h2>
      <div>counter = {counter}</div>
      <button onClick={() => dispatch(increment())}>increment</button>
      <button onClick={() => dispatch(decrement())}>decrement</button>
    </div>
  )
}

export default Counter2
