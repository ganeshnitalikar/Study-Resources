import { configureStore } from '@reduxjs/toolkit'
import counterSlice from './features/counterSlice'

// global store
export const store = configureStore({
  reducer: {
    // counterSlice's reducer is added to the global store
    counter: counterSlice,
  },
})
