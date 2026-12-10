
const API_URL = "const API_URL = "http://localhost:8080/GreenCampus/api/students";";

// Load students from Java backend
async function loadStudents() {
    const tableBody = document.getElementById("studentTableBody");

    if (!tableBody) return;

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch students");
        }

        const students = await response.json();

        tableBody.innerHTML = "";

        students.forEach(student => {
            const row = document.createElement("tr");

            [
                student.rollNumber,
                student.fullName,
                student.email,
                student.phone,
                student.department,
                student.year,
                student.section,
                student.attendance
            ].forEach(value => {
                const cell = document.createElement("td");
                cell.textContent = value ?? "";
                row.appendChild(cell);
            });

            tableBody.appendChild(row);
        });

        const total = document.getElementById("totalStudents");
        if (total) {
            total.textContent = students.length;
        }

    } catch (error) {
        console.error(error);
        const message = document.getElementById("message");
        if (message) {
            message.textContent = "Could not load students. Check the server.";
        }
    }
}

// Add a new student
const studentForm = document.getElementById("studentForm");

if (studentForm) {
    studentForm.addEventListener("submit", async function(event) {
        event.preventDefault();

        const student = {
            rollNumber: document.getElementById("rollNumber").value,
            fullName: document.getElementById("fullName").value,
            email: document.getElementById("email").value,
            phone: document.getElementById("phone").value,
            department: document.getElementById("department").value,
            year: Number(document.getElementById("year").value),
            section: document.getElementById("section").value,
            attendance: Number(document.getElementById("attendance").value)
        };

        try {
            const response = await fetch(API_URL, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(student)
            });

            if (!response.ok) {
                throw new Error("Failed to add student");
            }

            const result = await response.json();

            if (result.success) {
                document.getElementById("message").textContent =
                    "Student added successfully!";

                studentForm.reset();
                loadStudents();
            } else {
                document.getElementById("message").textContent =
                    "Student could not be added.";
            }

        } catch (error) {
            console.error(error);
            document.getElementById("message").textContent =
                "Backend connection failed.";
        }
    });
}

// Run when the page loads
loadStudents();
