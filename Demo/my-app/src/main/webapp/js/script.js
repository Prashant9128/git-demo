// Student Management System JavaScript

const API_BASE = '/api/students';

// Initialize on page load
document.addEventListener('DOMContentLoaded', function() {
    console.log('Student Management System loaded');
    loadDashboard();
    loadAllStudents();
    setupEventListeners();
});

// Setup event listeners
function setupEventListeners() {
    // Add Student Form
    document.getElementById('addStudentForm').addEventListener('submit', function(e) {
        e.preventDefault();
        addNewStudent();
    });

    // Edit Student Form
    document.getElementById('editStudentForm').addEventListener('submit', function(e) {
        e.preventDefault();
        updateExistingStudent();
    });

    // Search by name
    document.getElementById('searchName').addEventListener('keyup', function() {
        if (this.value.trim()) {
            searchStudents();
        }
    });

    // Filter by course
    document.getElementById('filterCourse').addEventListener('change', function() {
        if (this.value) {
            filterByCourse(this.value);
        }
    });
}

// Load Dashboard Statistics
function loadDashboard() {
    fetch(`${API_BASE}?action=stats`)
        .then(response => response.json())
        .then(data => {
            document.getElementById('totalStudents').textContent = data.totalStudents;
            document.getElementById('averageGpa').textContent = data.averageGpa.toFixed(2);
            document.getElementById('totalCourses').textContent = data.courses.length;
        })
        .catch(error => console.error('Error loading dashboard:', error));
}

// Load all students
function loadAllStudents() {
    fetch(`${API_BASE}?action=all`)
        .then(response => response.json())
        .then(students => displayStudents(students))
        .catch(error => console.error('Error loading students:', error));
}

// Display students
function displayStudents(students) {
    const container = document.getElementById('studentsContainer');
    container.innerHTML = '';

    if (!Array.isArray(students) || students.length === 0) {
        container.innerHTML = '<p style="grid-column: 1/-1; text-align: center; padding: 2rem;">No students found</p>';
        return;
    }

    students.forEach(student => {
        const gpaClass = student.gpa >= 3.5 ? 'gpa-high' : student.gpa >= 3.0 ? 'gpa-medium' : 'gpa-low';
        const card = document.createElement('div');
        card.className = 'student-card';
        card.innerHTML = `
            <h3>${student.name}</h3>
            <div class="student-info">
                <label>ID:</label>
                <span>${student.id}</span>
            </div>
            <div class="student-info">
                <label>Email:</label>
                <span>${student.email}</span>
            </div>
            <div class="student-info">
                <label>Phone:</label>
                <span>${student.phone}</span>
            </div>
            <div class="student-info">
                <label>Course:</label>
                <span>${student.course}</span>
            </div>
            <div class="student-info">
                <label>GPA:</label>
                <span><span class="gpa-badge ${gpaClass}">${student.gpa.toFixed(2)}</span></span>
            </div>
            <div class="student-info">
                <label>Enrolled:</label>
                <span>${student.enrollmentDate}</span>
            </div>
            <div class="student-actions">
                <button class="btn btn-success" onclick="openEditModal(${student.id})">Edit</button>
                <button class="btn btn-danger" onclick="deleteStudent(${student.id})">Delete</button>
            </div>
        `;
        container.appendChild(card);
    });

    loadDashboard();
}

// Add new student
function addNewStudent() {
    const name = document.getElementById('name').value;
    const email = document.getElementById('email').value;
    const phone = document.getElementById('phone').value;
    const course = document.getElementById('course').value;
    const gpa = parseFloat(document.getElementById('gpa').value);

    if (!name || !email || !phone || !course || !gpa) {
        alert('Please fill all fields');
        return;
    }

    const params = new URLSearchParams({
        action: 'add',
        name: name,
        email: email,
        phone: phone,
        course: course,
        gpa: gpa
    });

    fetch(`${API_BASE}`, {
        method: 'POST',
        body: params
    })
    .then(response => response.json())
    .then(data => {
        if (data.error) {
            alert('Error: ' + data.error);
        } else {
            alert('Student added successfully!');
            document.getElementById('addStudentForm').reset();
            loadAllStudents();
        }
    })
    .catch(error => {
        console.error('Error:', error);
        alert('Error adding student');
    });
}

// Search students by name
function searchStudents() {
    const name = document.getElementById('searchName').value;
    if (!name) {
        loadAllStudents();
        return;
    }

    fetch(`${API_BASE}?action=search&name=${encodeURIComponent(name)}`)
        .then(response => response.json())
        .then(students => displayStudents(students))
        .catch(error => console.error('Error searching:', error));
}

// Filter by course
function filterByCourse(course) {
    if (!course) {
        loadAllStudents();
        return;
    }

    fetch(`${API_BASE}?action=course&course=${encodeURIComponent(course)}`)
        .then(response => response.json())
        .then(students => displayStudents(students))
        .catch(error => console.error('Error filtering:', error));
}

// Open edit modal
function openEditModal(id) {
    fetch(`${API_BASE}?action=id&id=${id}`)
        .then(response => response.json())
        .then(student => {
            document.getElementById('editId').value = student.id;
            document.getElementById('editName').value = student.name;
            document.getElementById('editEmail').value = student.email;
            document.getElementById('editPhone').value = student.phone;
            document.getElementById('editCourse').value = student.course;
            document.getElementById('editGpa').value = student.gpa;
            document.getElementById('editModal').classList.add('show');
        })
        .catch(error => console.error('Error fetching student:', error));
}

// Close edit modal
function closeModal() {
    document.getElementById('editModal').classList.remove('show');
}

// Update existing student
function updateExistingStudent() {
    const id = document.getElementById('editId').value;
    const name = document.getElementById('editName').value;
    const email = document.getElementById('editEmail').value;
    const phone = document.getElementById('editPhone').value;
    const course = document.getElementById('editCourse').value;
    const gpa = parseFloat(document.getElementById('editGpa').value);

    const params = new URLSearchParams({
        action: 'update',
        id: id,
        name: name,
        email: email,
        phone: phone,
        course: course,
        gpa: gpa
    });

    fetch(`${API_BASE}`, {
        method: 'POST',
        body: params
    })
    .then(response => response.json())
    .then(data => {
        if (data.error) {
            alert('Error: ' + data.error);
        } else {
            alert('Student updated successfully!');
            closeModal();
            loadAllStudents();
        }
    })
    .catch(error => {
        console.error('Error:', error);
        alert('Error updating student');
    });
}

// Delete student
function deleteStudent(id) {
    if (confirm('Are you sure you want to delete this student?')) {
        const params = new URLSearchParams({
            action: 'delete',
            id: id
        });

        fetch(`${API_BASE}`, {
            method: 'POST',
            body: params
        })
        .then(response => response.json())
        .then(data => {
            if (data.error) {
                alert('Error: ' + data.error);
            } else {
                alert('Student deleted successfully!');
                loadAllStudents();
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Error deleting student');
        });
    }
}

// Close modal when clicking outside
window.onclick = function(event) {
    const modal = document.getElementById('editModal');
    if (event.target === modal) {
        closeModal();
    }
}

console.log('📚 Student Management System Ready');
console.log('Java Version: 21.0.7 LTS');
console.log('Build Tool: Maven 3.9.11');
