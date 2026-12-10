# Dallas Visa Center — Java Backend

RESTful backend service for **Dallas Visa Center**, built with **Java 21**, **Spring Boot 3.4.3**, and **Spring Data MongoDB** (migrated from Node.js/Express).

## Tech Stack
- **Java 21** (Eclipse Temurin)
- **Spring Boot 3.4.3** (`spring-boot-starter-web`, `spring-boot-starter-data-mongodb`)
- **MongoDB Atlas** (`visaDB` database: `visa` and `applied` collections)
- **Maven** & **Docker**

---

## Prerequisites
- JDK 21+
- Maven 3.9+
- MongoDB Atlas credentials

---

## Environment Variables
Set the following environment variables before running the server:

| Variable | Description | Default |
| :--- | :--- | :--- |
| `VISA_USER` | MongoDB Atlas username | `user` |
| `VISA_PASS` | MongoDB Atlas password | `pass` |
| `PORT` | HTTP server port | `4000` |

---

## Running Locally (Windows PowerShell)

```powershell
$env:VISA_USER="your_mongo_user"
$env:VISA_PASS="your_mongo_password"
mvn spring-boot:run
```

The server will start on `http://localhost:4000`.  
To stop it, press `Ctrl + C` in the terminal.

---

## Docker

```bash
docker build -t visa-center-server .
docker run -p 4000:4000 -e VISA_USER=your_user -e VISA_PASS=your_pass visa-center-server
```

---

## API Endpoints

### Health & Visas (`VisaController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/` | Health check (`"Visa server is running"`) |
| `GET` | `/visas` | Get latest 6 visas (sorted by `Timestamp` desc) |
| `GET` | `/visa` | Get all visas (optional `?searchParams=` filter on `visa` type) |
| `GET` | `/visa/{id}` | Get a single visa by ID |
| `POST` | `/visa` | Create a new visa (returns `{ acknowledged, insertedId }`) |
| `GET` | `/addedvisas/{email}` | Get visas created by `createdEmail` |
| `PUT` | `/addedvisas/{id}` | Update a visa by ID (returns `{ acknowledged, modifiedCount }`) |
| `DELETE` | `/addedvisas/{id}` | Delete a visa by ID (returns `{ acknowledged, deletedCount }`) |

### Visa Applications (`AppliedVisaController`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/appliedVisa/{email}` | Get applications by `applierEmail` (optional `?searchParams=` filter on `Country`) |
| `POST` | `/appliedVisa` | Submit a visa application (returns `{ acknowledged, insertedId }`) |
| `DELETE` | `/appliedVisa/{id}` | Cancel/delete an application by ID (returns `{ acknowledged, deletedCount }`) |
