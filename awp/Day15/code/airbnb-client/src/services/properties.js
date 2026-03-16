import axios from 'axios'
import { config } from './config'

export async function getProperties() {
  try {
    // create url
    const url = `${config.server}/property`

    // create headers with require token
    // send GET request and get the response
    const response = await axios.get(url, {
      headers: {
        token: localStorage.getItem('token'),
      },
    })

    // return response body
    return response.data
  } catch (ex) {
    console.log(`exception: `, ex)
  }
}

export async function deleteProperty(id) {
  try {
    // create url
    const url = `${config.server}/property/${id}`

    // create headers with require token
    const response = await axios.delete(url, {
      headers: {
        token: localStorage.getItem('token'),
      },
    })

    // return response body
    return response.data
  } catch (ex) {
    console.log(`exception: `, ex)
  }
}
