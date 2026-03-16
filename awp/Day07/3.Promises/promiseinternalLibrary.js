// Library developed by the senior developers
// libraray using the callback functions

// some dummy data
// employees
const emps = [
    {
        "id": 1,
        "name": "Anil",
        "salary": 10000,
        "mobile": "9876543210",
        "deptno": 10
    },
    {
        "id": 2,
        "name": "Mukesh",
        "salary": 20000,
        "mobile": "8976543210",
        "deptno": 10
    },
    {
        "id": 3,
        "name": "Ramesh",
        "salary": 30000,
        "mobile": "7896543210",
        "deptno": 20

    },
    {
        "id": 4,
        "name": "Suresh",
        "salary": 40000,
        "mobile": "8796543210",
        "deptno": 20
    },
    {
        "id": 5,
        "name": "Ram",
        "salary": 50000,
        "mobile": "7986543210",
        "deptno": 30
    }
]

// depratments
const depts = [
    {
        "deptno": 10,
        "dname": "Administartion"
    }, {
        "deptno": 20,
        "dname": "Development"
    }, {
        "deptno": 30,
        "dname": "Operations"
    }
]

function getEmployees() {
    // Perform the XHR and will fetch the emps data
    const promise = new Promise((resolve, reject) => {
        // what to do after the data is fetched
        if (emps)
            resolve({ "data": emps, "error": null })
        else
            reject({ data: null, error: "Something went Wrong while fetching emps" })
    })
    return promise
}

function getDepartments() {
    // Perform the XHR and will fetch the emps data
    const promise = new Promise((resolve, reject) => {
        // what to do after the data is fetched
        if (depts)
            resolve({ "data": depts, "error": null })
        else
            reject({ "data": null, error: "Something went Wrong while fetching depts" })
    })
    return promise
}