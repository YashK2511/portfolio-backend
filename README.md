# Portfolio Backend

A Spring Boot backend application for a personal portfolio website. This application handles contact form submissions, stores them in a MySQL database, and sends email notifications.

## Technologies Used

- **Java:** 21
- **Framework:** Spring Boot 3.5.6
- **Database:** MySQL
- **Template Engine:** Thymeleaf
- **Build Tool:** Maven

## Features

- **Contact Form API:** REST endpoint to receive contact form submissions.
- **Database Storage:** Saves contact details (Name, Email, Message) to a MySQL database.
- **Email Notification:** Sends an email notification upon successful form submission.
- **CORS Support:** Configured to allow requests from frontend applications.

## Setup Instructions

### Prerequisites

- Java 21 SDK installed.
- Maven installed (or use the provided `mvnw` wrapper).
- MySQL Server installed and running.

### Database Configuration

1. Create a MySQL database named `portfolio_db` (or update `application.properties` with your database name).
2. Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/portfolio_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Email Configuration

Update `src/main/resources/application.properties` with your SMTP settings to enable email sending:

```properties
spring.mail.host=smtp.example.com
spring.mail.port=587
spring.mail.username=your_email@example.com
spring.mail.password=your_email_password
```

### Build and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/YashK2511/portfolio-backend.git
   ```
2. Navigate to the project directory:
   ```bash
   cd portfolio-backend
   ```
3. Build the project:
   ```bash
   ./mvnw clean install
   ```
4. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`.

## API Endpoints

### POST /api/contact

Submit a new contact message.

**Request Body:**
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "message": "Hello, I would like to connect!"
}
```

**Response:**
Returns the saved contact object.

## License

This project is licensed under the MIT License.
