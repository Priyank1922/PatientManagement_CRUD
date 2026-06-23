# Patient Management System

A Spring Boot-based Patient Management System that provides CRUD (Create, Read, Update, Delete) operations for managing patient records in a hospital or clinic.

## Features

- Add new patient records
- View all patients
- View patient details by ID
- Update patient information
- Delete patient records
- Manage billing status (Paid/Pending)
- Store admission and discharge details
- Track diagnosis and doctor information

---

## Technologies Used

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL Database
- Maven
- REST API

---

## Project Structure

```
src
 ├── controller
 ├── service
 ├── repository
 ├── model
 
```

---

## Patient Entity

| Field         | Data Type | Description       |
|---------------|-----------|-------------------|
| id            | Long      | Unique Patient ID |
| name          | String    | Patient Name      |
| dob           | LocalDate | Date of Birth     |
| diagnose      | String    | Patient Diagnosis |
| billAmount    | Double    | Total Bill Amount |
| doctorName    | String    | Assigned Doctor   |
| admitDate     | LocalDate | Admission Date    |
| dischargeDate | LocalDate | Discharge Date    |
| billStatus    | String    | Paid / Pending    |

---

## REST API Endpoints

### Create Patient

```http
POST :
http://localhost:8080/patient
```

### Get All Patients

```http
GET :
http://localhost:8080/patient
```

### Get Patient By ID

```http
GET :
http://localhost:8080/patient/1
```

### Update Patient

```http
PUT :
http://localhost:8080/patient/2
```

### Delete Patient

```http
DELETE :
http://localhost:8080/patient/3
```

---

## Sample JSON Request

```json
{
  "name": "Rahul Sharma",
  "dob": "1998-05-12",
  "diagnose": "Viral Fever",
  "billAmount": 5000,
  "doctorName": "Dr. Amit Verma",
  "admitDate": "2025-07-01",
  "dischargeDate": "2025-07-05",
  "billStatus": "PAID"
}
```





## Author

**Priyank Mehta**

Java Developer | Spring Boot Developer
