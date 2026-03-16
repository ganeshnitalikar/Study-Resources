import React from 'react'
import { useDispatch, useSelector } from 'react-redux'
import { increment, decrement } from '../features/counterSlice'

function Counter3() {
  const counter = useSelector((store) => store.counter.value)

  // get dispatch function reference
  const dispatch = useDispatch()

  return (
    <div>
      <h2>Counter 3</h2>
      <div>counter = {counter}</div>
      <button onClick={() => dispatch(increment())}>increment</button>
      <button onClick={() => dispatch(decrement())}>decrement</button>
    </div>
  )
}

export default Counter3
