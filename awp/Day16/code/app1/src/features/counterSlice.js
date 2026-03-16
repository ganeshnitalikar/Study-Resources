import { createSlice } from '@reduxjs/toolkit'

// create a slice
const counterSlice = createSlice({
  name: 'counter',
  initialState: {
    value: 0,
  },
  reducers: {
    // increment the state value
    increment: (state) => {
      state.value += 1
    },

    // decrement the state value
    decrement: (state) => {
      state.value -= 1
    },
  },
})

// export the counterSlice actions
export const { increment, decrement } = counterSlice.actions

// export default reducer object of counterSlice
// the reducer object contains the reducer function references
export default counterSlice.reducer
