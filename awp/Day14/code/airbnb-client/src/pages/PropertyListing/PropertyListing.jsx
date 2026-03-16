import React, { useState } from 'react'
import Navbar from '../../components/Navbar/Navbar'
import { getProperties } from '../../services/properties'
import './PropertyListing.css'
import { config } from '../../services/config'

function PropertyListing() {
  const [properties, setProperties] = useState([])

  const getPropertiesList = async () => {
    const response = await getProperties()
    if (response['status'] == 'success') {
      // set the properties and re-render the component UI
      setProperties(response['data'])
    }
  }

  return (
    <div>
      <Navbar />
      <div className='container'>
        <h2 className='page-header'>Property Listing</h2>
        <button
          onClick={getPropertiesList}
          className='btn btn-success'
        >
          get properties
        </button>

        <table className='table'>
          <thead>
            <tr>
              <th>Id</th>
              <th>Thumbnail</th>
              <th>Title</th>
              <th>Details</th>
              <th>Rent</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {properties.map((property) => {
              return (
                <tr key={property['id']}>
                  <td>{property['id']}</td>
                  <td>
                    <img
                      className='thumbnail'
                      src={`${config.server}/${property['profileImage']}`}
                      alt=''
                    />
                  </td>
                  <td>{property['title']}</td>
                  <td>{property['details']}</td>
                  <td>{property['rent']}</td>
                  <td>
                    <button className='btn btn-danger btn-sm'>delete</button>
                  </td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </div>
    </div>
  )
}

export default PropertyListing
