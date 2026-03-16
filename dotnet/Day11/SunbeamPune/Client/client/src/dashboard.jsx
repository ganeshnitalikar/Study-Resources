import { useEffect, useState } from 'react';
import '../node_modules/bootstrap/dist/css/bootstrap.min.css';
import axios from 'axios';

function Dashboard() 
{
    const [emps,setEmps] = useState([]);
    const [emp, setEmp] = useState({No:0,Name:'',Address:''});
    
    var url = 'http://localhost:5292/api/emps';

    useEffect(()=>{
        axios.get(url).then((response)=>{
            setEmps(response.data);
        }).catch((error)=>{
            console.log(error);
        });
    });
    
    return (<>
                <div className='container text-center'>
                    <h1 className='text-center text-primary mt-5'>Welcome to Dashboard</h1>
                    <div className='table-responsive'>
                        <table className='table table-bordered table-striped mt-5'>
                            <thead className='bg-dark text-white'>
                                <tr>
                                    <th>No</th>
                                    <th>Name</th>
                                    <th>Address</th>
                                </tr>
                            </thead>
                            <tbody>
                                {
                                    emps.map((emp)=>{
                                        return (
                                            <tr key={emp.no}>
                                                <td>{emp.no}</td>
                                                <td>{emp.name}</td>
                                                <td>{emp.address}</td>
                                            </tr>
                                        );
                                    })
                                }
                            </tbody>
                        </table>    
                    </div>

                </div>
            </>);
}

export default Dashboard;