# 📚 Student Management System — API Documentation

> **Base URL:** `http://localhost:8080`  
> **Format:** All requests and responses use `application/json`  
> **Version:** 1.0.0

---

## Table of Contents

1. [User Controller](#1-user-controller)
2. [Course Controller](#2-course-controller)
3. [Student Controller](#3-student-controller)
4. [Enrollment Controller](#4-enrollment-controller)

---

## 1. User Controller

**Base URL:** `/api/users`

### Endpoints Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/users` | Get all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create a new user |
| PUT | `/api/users/{id}` | Update a user |
| DELETE | `/api/users/{id}` | Delete a user |
| POST | `/api/users/login` | Login |

---

### GET `/api/users`
Retrieves a list of all users.

**Request:** None

**Response:** `200 OK`
```json
[
  { "id": 1, "username": "admin", "role": "ADMIN" },
  { "id": 2, "username": "staff1", "role": "STAFF" }
]
```

---

### GET `/api/users/{id}`
Retrieves a single user by ID.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | User ID |

**Response:** `200 OK`
```json
{ "id": 1, "username": "admin", "role": "ADMIN" }
```

---

### POST `/api/users`
Creates a new user.

**Request Body:**
```json
{
  "username": "newuser",
  "password": "mypassword",
  "role": "STAFF"
}
```

**Response:** `200 OK`
```json
{ "id": 3, "username": "newuser", "role": "STAFF" }
```

---

### PUT `/api/users/{id}`
Updates an existing user.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | User ID |

**Request Body:**
```json
{
  "username": "updatedUser",
  "password": "newpassword",
  "role": "ADMIN"
}
```

**Response:** `200 OK`
```json
{ "id": 3, "username": "updatedUser", "role": "ADMIN" }
```

---

### DELETE `/api/users/{id}`
Deletes a user by ID.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | User ID |

**Response:** `200 OK`
```json
"User deleted successfully"
```

---

### POST `/api/users/login`
Authenticates a user.

**Request Body:**
```json
{
  "username": "admin",
  "password": "123456"
}
```

**Response:** `200 OK`
```json
{
  "id": 1,
  "username": "admin",
  "role": "ADMIN",
  "token": "123e4567-e89b-12d3-a456-426614174000"
}
```

> ⚠️ **Note:** Store the returned token in React state or sessionStorage and include it in subsequent requests if required.

---

## 2. Course Controller

**Base URL:** `/api/courses`

### Endpoints Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/courses` | Get all courses |
| GET | `/api/courses/{id}` | Get course by ID |
| POST | `/api/courses` | Create a new course |
| PUT | `/api/courses/{id}` | Update a course |
| DELETE | `/api/courses/{id}` | Delete a course |
| GET | `/api/courses/search?name=XYZ` | Search courses by name |

---

### GET `/api/courses`
Retrieves a list of all courses.

**Request:** None

**Response:** `200 OK`
```json
[
  { "id": 1, "name": "Mathematics", "description": "Basic Math Course", "credits": 3 },
  { "id": 2, "name": "Physics", "description": "Introduction to Physics", "credits": 4 }
]
```

---

### GET `/api/courses/{id}`
Retrieves a single course by ID.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Course ID |

**Response:** `200 OK`
```json
{ "id": 1, "name": "Mathematics", "description": "Basic Math Course", "credits": 3 }
```

---

### POST `/api/courses`
Creates a new course.

**Request Body:**
```json
{
  "name": "Chemistry",
  "description": "Basic Chemistry Course",
  "credits": 3
}
```

**Response:** `200 OK`
```json
{ "id": 3, "name": "Chemistry", "description": "Basic Chemistry Course", "credits": 3 }
```

---

### PUT `/api/courses/{id}`
Updates an existing course.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Course ID |

**Request Body:**
```json
{
  "name": "Advanced Chemistry",
  "description": "Advanced Chemistry Course",
  "credits": 4
}
```

**Response:** `200 OK`
```json
{ "id": 3, "name": "Advanced Chemistry", "description": "Advanced Chemistry Course", "credits": 4 }
```

---

### DELETE `/api/courses/{id}`
Deletes a course by ID.

**Response:** `200 OK`
```json
"Course deleted successfully"
```

---

### GET `/api/courses/search?name=XYZ`
Searches courses by partial name match.

**Query Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `name` | String | Partial or full course name |

**Example:** `GET /api/courses/search?name=chem`

**Response:** `200 OK`
```json
[
  { "id": 3, "name": "Chemistry", "description": "Basic Chemistry Course", "credits": 3 }
]
```

---

## 3. Student Controller

**Base URL:** `/api/students`

### Endpoints Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create a new student |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |
| GET | `/api/students/searchByFirstName?firstName=XYZ` | Search by first name |
| GET | `/api/students/searchByLastName?lastName=XYZ` | Search by last name |
| GET | `/api/students/byEmail?email=abc@example.com` | Get student by email |

---

### GET `/api/students`
Retrieves a list of all students.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "dateOfBirth": "2000-01-01",
    "gender": "Male",
    "address": "123 Street",
    "createdBy": { "id": 1, "username": "admin" }
  }
]
```

---

### GET `/api/students/{id}`
Retrieves a single student by ID.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Student ID |

**Response:** `200 OK` — Single student object (same structure as above)

---

### POST `/api/students`
Adds a new student.

**Request Body:**
```json
{
  "firstName": "Alice",
  "lastName": "Brown",
  "email": "alice@example.com",
  "dateOfBirth": "2002-03-15",
  "gender": "Female",
  "address": "789 Road",
  "createdBy": { "id": 1 }
}
```

**Response:** `200 OK` — Created student object with full `createdBy` details.

---

### PUT `/api/students/{id}`
Updates student information.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Student ID |

**Request Body:** Same structure as POST.

**Response:** `200 OK` — Updated student object.

---

### DELETE `/api/students/{id}`
Deletes a student by ID.

**Response:** `200 OK`
```json
"Student deleted successfully"
```

---

### GET `/api/students/searchByFirstName?firstName=XYZ`
Finds students whose first name contains the given string.

**Query Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `firstName` | String | Partial or full first name |

**Response:** `200 OK` — Array of matching student objects.

---

### GET `/api/students/searchByLastName?lastName=XYZ`
Finds students whose last name contains the given string.

**Query Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `lastName` | String | Partial or full last name |

**Response:** `200 OK` — Array of matching student objects.

---

### GET `/api/students/byEmail?email=abc@example.com`
Retrieves a student by exact email match.

**Query Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `email` | String | Student's email address |

**Response:** `200 OK` — Single student object.

---

## 4. Enrollment Controller

**Base URL:** `/api/enrollments`

### Endpoints Overview

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/enrollments` | Get all enrollments |
| GET | `/api/enrollments/{id}` | Get enrollment by ID |
| POST | `/api/enrollments` | Create a new enrollment |
| PUT | `/api/enrollments/{id}` | Update an enrollment |
| DELETE | `/api/enrollments/{id}` | Delete an enrollment |
| GET | `/api/enrollments/byStudent/{studentId}` | Get enrollments by student |
| GET | `/api/enrollments/byCourse/{courseId}` | Get enrollments by course |
| GET | `/api/enrollments/byStudentAndCourse` | Get enrollment by student + course |

---

### GET `/api/enrollments`
Retrieves all enrollments.

**Response:** `200 OK`
```json
[
  {
    "id": 1,
    "student": { "id": 1, "firstName": "John", "lastName": "Doe" },
    "course": { "id": 1, "name": "Mathematics" },
    "enrollmentDate": "2026-06-01",
    "grade": "A"
  }
]
```

---

### GET `/api/enrollments/{id}`
Retrieves a single enrollment by ID.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Enrollment ID |

**Response:** `200 OK` — Single enrollment object.

---

### POST `/api/enrollments`
Enrolls a student in a course.

**Query Parameters:**
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `studentId` | Long | ✅ Yes | ID of the student |
| `courseId` | Long | ✅ Yes | ID of the course |
| `enrollmentDate` | String (yyyy-MM-dd) | ❌ No | Defaults to current date |

**Example:** `POST /api/enrollments?studentId=3&courseId=2&enrollmentDate=2026-06-03`

**Response:** `200 OK`
```json
{
  "id": 3,
  "student": { "id": 3, "firstName": "Alice", "lastName": "Brown" },
  "course": { "id": 2, "name": "Physics" },
  "enrollmentDate": "2026-06-03",
  "grade": null
}
```

> 📝 `grade` is `null` on creation and can be updated later.

---

### PUT `/api/enrollments/{id}`
Updates an existing enrollment (e.g., assign a grade).

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `id` | Long | Enrollment ID |

**Query Parameter:**
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| `grade` | String | ❌ No | New grade value |

**Example:** `PUT /api/enrollments/3?grade=A+`

**Response:** `200 OK`
```json
{
  "id": 3,
  "student": { "id": 3, "firstName": "Alice", "lastName": "Brown" },
  "course": { "id": 2, "name": "Physics" },
  "enrollmentDate": "2026-06-03",
  "grade": "A+"
}
```

---

### DELETE `/api/enrollments/{id}`
Deletes an enrollment by ID.

**Response:** `200 OK`
```json
"Enrollment deleted successfully"
```

---

### GET `/api/enrollments/byStudent/{studentId}`
Retrieves all enrollments for a specific student.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `studentId` | Long | Student ID |

**Response:** `200 OK` — Array of enrollment objects.

---

### GET `/api/enrollments/byCourse/{courseId}`
Retrieves all enrollments for a specific course.

**Path Parameter:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `courseId` | Long | Course ID |

**Response:** `200 OK` — Array of enrollment objects.

---

### GET `/api/enrollments/byStudentAndCourse`
Retrieves the enrollment for a specific student in a specific course.

**Query Parameters:**
| Parameter | Type | Description |
|-----------|------|-------------|
| `studentId` | Long | Student ID |
| `courseId` | Long | Course ID |

**Example:** `GET /api/enrollments/byStudentAndCourse?studentId=3&courseId=2`

**Response:** `200 OK` — Single enrollment object.

---

## Data Models

### User
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier |
| `username` | String | Login username |
| `role` | String | `ADMIN` or `STAFF` |

### Course
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier |
| `name` | String | Course name |
| `description` | String | Course description |
| `credits` | Integer | Credit hours |

### Student
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier |
| `firstName` | String | First name |
| `lastName` | String | Last name |
| `email` | String | Email address |
| `dateOfBirth` | String (yyyy-MM-dd) | Date of birth |
| `gender` | String | Gender |
| `address` | String | Address |
| `createdBy` | User object | User who created the record |

### Enrollment
| Field | Type | Description |
|-------|------|-------------|
| `id` | Long | Unique identifier |
| `student` | Student object | Enrolled student |
| `course` | Course object | Enrolled course |
| `enrollmentDate` | String (yyyy-MM-dd) | Date of enrollment |
| `grade` | String | Grade (nullable) |

---

*Documentation generated for Student Management System v1.0.0*