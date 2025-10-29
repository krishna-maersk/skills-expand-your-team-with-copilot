# Theater Seat Booking REST API

A Spring Boot REST API for managing theater seat bookings with user authentication, seat categories, and show timings.

## Features

- ✅ User registration and authentication (HTTP Basic Auth)
- ✅ View available seats
- ✅ Book seats for specific show timings
- ✅ Cancel bookings
- ✅ Check booking status
- ✅ Seat categories (VIP, Regular) with different pricing
- ✅ Show timings management
- ✅ H2 in-memory database
- ✅ Swagger/OpenAPI documentation
- ✅ Comprehensive unit tests
- ✅ Global exception handling

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- H2 Database
- Springdoc OpenAPI (Swagger)
- Lombok
- Maven
- JUnit 5 & Mockito

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+

### Build and Run

1. **Clone the repository:**
```bash
git clone <repository-url>
cd skills-expand-your-team-with-copilot
```

2. **Build the project:**
```bash
mvn clean install
```

3. **Run the application:**
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### Run Tests

```bash
mvn test
```

## API Documentation

### Swagger UI

Once the application is running, access the Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

### H2 Console

Access the H2 database console at:
```
http://localhost:8080/h2-console
```
- JDBC URL: `jdbc:h2:mem:theaterdb`
- Username: `sa`
- Password: (leave empty)

## API Endpoints

### Authentication

#### Register a New User
```http
POST /api/auth/register
Content-Type: application/json

{
  "username": "john",
  "password": "password123",
  "email": "john@example.com"
}
```

### Seats

All seat endpoints require HTTP Basic Authentication.

#### Get All Available Seats
```http
GET /api/seats/available
Authorization: Basic <credentials>
```

#### Get Available Seats by Category
```http
GET /api/seats/available?category=VIP
Authorization: Basic <credentials>
```

#### Get All Seats
```http
GET /api/seats
Authorization: Basic <credentials>
```

### Show Timings

#### Get All Show Timings
```http
GET /api/shows
Authorization: Basic <credentials>
```

#### Get Show Timing by ID
```http
GET /api/shows/{id}
Authorization: Basic <credentials>
```

### Bookings

#### Create a Booking
```http
POST /api/bookings
Authorization: Basic <credentials>
Content-Type: application/json

{
  "seatId": 1,
  "showId": 1
}
```

#### Cancel a Booking
```http
PUT /api/bookings/{id}/cancel
Authorization: Basic <credentials>
```

#### Get Booking Status
```http
GET /api/bookings/{id}
Authorization: Basic <credentials>
```

#### Get User's Bookings
```http
GET /api/bookings/my-bookings
Authorization: Basic <credentials>
```

## Default Test Data

The application comes pre-loaded with sample data:

### Users
- **Username:** `john`, **Password:** `password123` (Regular user)
- **Username:** `admin`, **Password:** `admin123` (Admin user)

### Seats
- **Row A & B:** VIP seats (₹500 each)
- **Row C & D:** Regular seats (₹250 each)
- **Row E:** Regular seats (₹200 each)

### Show Timings
- The Matrix - Multiple shows
- Inception - Multiple shows
- Interstellar - Multiple shows

## Example Usage with cURL

### 1. Register a New User
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "alice",
    "password": "alice123",
    "email": "alice@example.com"
  }'
```

### 2. Get Available Seats
```bash
curl -X GET http://localhost:8080/api/seats/available \
  -u john:password123
```

### 3. Get VIP Seats Only
```bash
curl -X GET "http://localhost:8080/api/seats/available?category=VIP" \
  -u john:password123
```

### 4. Get Show Timings
```bash
curl -X GET http://localhost:8080/api/shows \
  -u john:password123
```

### 5. Book a Seat
```bash
curl -X POST http://localhost:8080/api/bookings \
  -u john:password123 \
  -H "Content-Type: application/json" \
  -d '{
    "seatId": 1,
    "showId": 1
  }'
```

### 6. Get Your Bookings
```bash
curl -X GET http://localhost:8080/api/bookings/my-bookings \
  -u john:password123
```

### 7. Cancel a Booking
```bash
curl -X PUT http://localhost:8080/api/bookings/1/cancel \
  -u john:password123
```

### 8. Check Booking Status
```bash
curl -X GET http://localhost:8080/api/bookings/1 \
  -u john:password123
```

## Project Structure

```
src/
├── main/
│   ├── java/com/theater/booking/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data transfer objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Exception classes
│   │   ├── repository/      # JPA repositories
│   │   ├── service/         # Business logic
│   │   └── TheaterBookingApplication.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/com/theater/booking/
        ├── controller/      # Controller tests
        └── service/         # Service tests
```

## Security

- The API uses HTTP Basic Authentication
- Passwords are encrypted using BCrypt
- CSRF protection is disabled for API endpoints
- All endpoints except `/api/auth/register` require authentication

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is created as an exercise for GitHub Copilot coding agent.
