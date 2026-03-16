import React, { useEffect, useState } from 'react'
import { deleteProperty, getProperties } from '../../services/properties'
import './PropertyListing.css'
import { config } from '../../services/config'
import { toast } from 'react-toastify'

function PropertyListing() {
  const [properties, setProperties] = useState([])

  const getPropertiesList = async () => {
    const response = await getProperties()
    console.log(response)
    if (response['status'] == 'success') {
      // set the properties and re-render the component UI
      setProperties(response['data'])
    }
  }

  useEffect(() => {
    // load the properties automatically when this component is launched
    getPropertiesList()
  }, [])

  const onDeleteProperty = async (id) => {
    const response = await deleteProperty(id)
    if (response['status'] == 'success') {
      toast.success('Successfully deleted property')

      // call the get api again to load new list of properties
      getPropertiesList()
    } else {
      toast.error(response['error'])
    }
  }

  return (
    <div>
      <div className='container'>
        <h2 className='page-header'>Property Listing</h2>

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
                    <button
                      onClick={() => {
                        onDeleteProperty(property['id'])
                      }}
                      className='btn btn-danger btn-sm'
                    >
                      delete
                    </button>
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
