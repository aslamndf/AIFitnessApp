# AI Fitness App

A comprehensive, microservices-based fitness application with AI capabilities. This project demonstrates a modern cloud-native architecture using Spring Boot, Spring Cloud, and React with a distributed system design.

## Overview

The AI Fitness App is designed to help users track their fitness activities and leverage AI services for personalized fitness insights and recommendations. The application follows a microservices architecture pattern with dedicated services for different concerns, ensuring scalability, maintainability, and independent deployment capabilities.

## Key Features

- 🏃 **Activity Tracking** - Log and monitor your fitness activities in real-time
- 🤖 **AI Integration** - Leverages AI services for intelligent fitness recommendations and analysis
- 👤 **User Management** - Comprehensive user authentication and profile management
- 📊 **Dashboard** - Intuitive frontend interface for viewing fitness metrics and activity history
- 🔌 **API Gateway** - Unified entry point for all microservices with routing and load balancing
- 📡 **Service Discovery** - Eureka-based service registry for dynamic service location
- ⚙️ **Centralized Configuration** - Spring Cloud Config Server for managing application properties across services

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.5.10
- **Java Version**: 21
- **Cloud**: Spring Cloud (2025.0.1)
- **Service Discovery**: Netflix Eureka
- **Data Access**: Spring Data JPA
- **Reactive**: Spring WebFlux
- **API**: Spring REST Controllers

### Frontend
- **Framework**: React 19.0.0
- **Build Tool**: Vite
- **State Management**: Redux Toolkit
- **UI Framework**: Material-UI (MUI)
- **HTTP Client**: Axios
- **Authentication**: OAuth 2.0 with PKCE flow
- **Styling**: Emotion (CSS-in-JS)
- **Routing**: React Router 7.2.0
- **Linting**: ESLint

## Project Structure

```
AI Fitness App/
├── activity-service/          # Microservice for activity management
├── aiservice/                  # AI-powered fitness service
├── user-service/               # User authentication and profile management
├── ApiGateway/                 # API Gateway (routing & load balancing)
├── configServer/               # Spring Cloud Config Server
├── eureka/                      # Service discovery server
└── fitness-app-frontend/       # React-based frontend application
```

## Services Description

### Activity Service
Handles all activity-related operations including logging, retrieving, and managing fitness activities. Uses JPA for data persistence and communicates with other services via REST APIs.

### AI Service
Provides AI-driven features for fitness analysis and recommendations. Integrates with the activity service to generate insights based on user activity data.

### User Service
Manages user authentication, authorization, and profile information. Implements user registration, login, and user data management.

### API Gateway
Acts as the single entry point for all client requests. Routes requests to appropriate microservices, handles cross-cutting concerns like authentication, and provides load balancing.

### Config Server
Centralized configuration management for all microservices. Allows dynamic property management without redeploying services.

### Eureka Server
Service registry and discovery server that enables services to register and discover each other dynamically.

### Frontend Application
Modern React-based single-page application (SPA) built with Vite. Provides a responsive user interface for interacting with the fitness application, featuring activity tracking, user authentication, and fitness insights visualization.

## Getting Started

### Prerequisites
- Java 21 or higher
- Node.js 18+ and npm
- Maven 3.8+
- Git

### Installation & Setup

#### Backend Services
1. Navigate to the project root directory
2. Start the infrastructure services in order:
   ```bash
   # Start Eureka Service Discovery
   cd eureka/eureka
   ./mvnw spring-boot:run
   
   # Start Config Server (in another terminal)
   cd configServer/configServer
   ./mvnw spring-boot:run
   
   # Start API Gateway (in another terminal)
   cd ApiGateway/ApiGateway
   ./mvnw spring-boot:run
   
   # Start User Service (in another terminal)
   cd user-service/user-service
   ./mvnw spring-boot:run
   
   # Start Activity Service (in another terminal)
   cd activity-service/activity-service
   ./mvnw spring-boot:run
   
   # Start AI Service (in another terminal)
   cd aiservice/aiservice
   ./mvnw spring-boot:run
   ```

#### Frontend Application
1. Navigate to the frontend directory:
   ```bash
   cd fitness-app-frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the development server:
   ```bash
   npm run dev
   ```
4. Open your browser and navigate to `http://localhost:5173` (or the URL shown in the terminal)

### Building for Production

#### Backend
```bash
cd [service-directory]/[service-name]
./mvnw clean package
```

#### Frontend
```bash
cd fitness-app-frontend
npm run build
```

## Configuration

Each microservice can be configured through the Config Server. Application-specific properties are located in:
- `configServer/configServer/src/main/resources/config/`

Key configuration files:
- `activity-service.yml` - Activity service configuration
- And other service-specific configuration files

## API Endpoints

The API Gateway exposes endpoints for all microservices. All requests should be routed through the gateway on the configured port.

### Available Endpoints (via API Gateway)
- `/api/activities/*` - Activity management endpoints
- `/api/users/*` - User management endpoints
- `/api/ai/*` - AI service endpoints

## Architecture Highlights

### Microservices Architecture
- **Independent Deployment**: Each service can be deployed independently
- **Scalability**: Services can be scaled individually based on load
- **Resilience**: Failure in one service doesn't affect others
- **Technology Flexibility**: Services can use different technologies if needed

### Service Discovery
Uses Netflix Eureka for dynamic service registration and discovery, enabling services to find and communicate with each other without hardcoded addresses.

### Configuration Management
Spring Cloud Config Server provides centralized management of configuration properties, allowing changes without redeploying services.

### API Gateway Pattern
Provides a single entry point for clients, handling routing, authentication, and cross-cutting concerns.

## Development

### Project Standards
- **Java Version**: 21
- **Spring Boot Version**: 3.5.10
- **Code Style**: Follow Maven conventions and Spring Boot best practices

### Running Tests
```bash
cd [service-directory]/[service-name]
./mvnw test
```

### Linting Frontend Code
```bash
cd fitness-app-frontend
npm run lint
```

## Contributing

Contributions are welcome! Please ensure that:
1. Code follows the project's style guidelines
2. All tests pass
3. New features include appropriate tests
4. Documentation is updated as needed

## Troubleshooting

### Services not registering with Eureka
- Ensure Eureka server is running and accessible
- Check service application.yml configuration for correct Eureka URL

### Frontend cannot connect to API
- Verify API Gateway is running on the expected port
- Check CORS configuration in API Gateway
- Ensure authentication tokens are valid

### Config Server not loading properties
- Verify Config Server is running
- Check that configuration files are in the correct directory
- Review service application.yml for correct config server URL

## License

This project is provided as-is for educational and commercial use.

## Support

For issues, questions, or contributions, please create an issue in the repository.

---

**Built with ❤️ using Spring Boot, Spring Cloud, and React**

