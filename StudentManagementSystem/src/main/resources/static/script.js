const API = "http://localhost:8080/students";

/* -------------------- Add Student -------------------- */

async function addStudent() {

    const student = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        department: document.getElementById("department").value,
        gender: document.getElementById("gender").value,
        dob: document.getElementById("dob").value,
        phone: document.getElementById("phone").value
    };

    try {

        const response = await fetch(API, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(student)
        });

        if (!response.ok) {
            throw new Error("Failed to add student");
        }

        alert("Student Added Successfully");

    } catch (error) {
        alert(error.message);
    }

}


/* -------------------- View All Students -------------------- */

async function getAllStudents() {

    try {

        const response = await fetch(API);
        const students = await response.json();

        let rows = "";

        students.forEach(student => {

            rows += `
            <tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.department}</td>
                <td>${student.gender}</td>
                <td>${student.dob}</td>
                <td>${student.phone}</td>
            </tr>
            `;

        });

        document.getElementById("studentTable").innerHTML = rows;

    } catch (error) {

        alert(error.message);

    }

}


/* -------------------- Search By ID -------------------- */

async function getStudent() {

    const id = document.getElementById("searchId").value;

    try {

        const response = await fetch(`${API}/${id}`);
        const student = await response.json();

        document.getElementById("studentTable").innerHTML = `
        <tr>
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.email}</td>
            <td>${student.department}</td>
            <td>${student.gender}</td>
            <td>${student.dob}</td>
            <td>${student.phone}</td>
        </tr>
        `;

    } catch (error) {

        alert(error.message);

    }

}


/* -------------------- Search By Name -------------------- */

async function searchByName() {

    const name = document.getElementById("searchName").value;

    try {

        const response = await fetch(`${API}/searchByName?name=${name}`);

        const students = await response.json();

        let rows = "";

        students.forEach(student => {

            rows += `
            <tr>
                <td>${student.id}</td>
                <td>${student.name}</td>
                <td>${student.email}</td>
                <td>${student.department}</td>
                <td>${student.gender}</td>
                <td>${student.dob}</td>
                <td>${student.phone}</td>
            </tr>
            `;

        });

        document.getElementById("studentTable").innerHTML = rows;

    } catch (error) {

        alert(error.message);

    }

}


/* -------------------- Update Student -------------------- */

async function updateStudent() {

    const id = document.getElementById("updateId").value;

    const student = {

        name: document.getElementById("updateName").value,
        email: document.getElementById("updateEmail").value,
        department: document.getElementById("updateDepartment").value,
        gender: document.getElementById("updateGender").value,
        dob: document.getElementById("updateDob").value,
        phone: document.getElementById("updatePhone").value

    };

    try {

        const response = await fetch(`${API}/update?id=${id}`, {

            method: "PUT",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(student)

        });

        const message = await response.text();

        alert(message);

    } catch (error) {

        alert(error.message);

    }

}


/* -------------------- Delete Student -------------------- */

async function deleteStudentById() {

    const id = document.getElementById("deleteId").value;

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        const message = await response.text();

        alert(message);

    } catch (error) {

        alert(error.message);

    }

}