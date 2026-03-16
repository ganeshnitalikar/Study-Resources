import React from 'react'
import { useDispatch, useSelector } from 'react-redux'
import { increment, decrement } from '../features/counterSlice'

function Counter1() {
  // store => counterSlice => { value: 100 }
  const counter = useSelector((store) => store.counter.value)

  // get the reference of dispatch function
  const dispatch = useDispatch()

  return (
    <div>
      <h2>Counter 1</h2>
      <div>counter = {counter}</div>
      <button onClick={() => dispatch(increment())}>increment</button>
      <button onClick={() => dispatch(decrement())}>decrement</button>
    </div>
  )
}

export default Counter1
