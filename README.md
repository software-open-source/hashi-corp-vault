# HashiCorp Vault Spring Boot Integration

This project demonstrates how to integrate HashiCorp Vault with a Spring Boot application for secure secrets management.

## Features
- Securely fetch secrets from HashiCorp Vault
- Spring Boot configuration for Vault integration
- REST API endpoints for secret access

## Prerequisites
- Java 21+
- Maven
- Docker (for running Vault via `docker-compose`)

## Getting Started

### 1. Clone the repository
```sh
git clone <repo-url>
cd hashi-corp-vault
```

### 2. Start HashiCorp Vault (Dev Mode)
Use Docker Compose to start Vault:
```sh
docker-compose up -d
```

### 3. Configure Vault
- Access Vault UI at [http://localhost:8200](http://localhost:8200)
- Use the root token from the container logs
- Add secrets as needed

### 4. Build and Run the Application
```sh
mvnw spring-boot:run
```

### 5. API Endpoints
- `GET /vault/secret/{key}`: Retrieve a secret from Vault

## Project Structure
- `src/main/java/.../vault/`: Main application and Vault integration code
- `src/main/resources/`: Configuration and templates
- `docker-compose.yml`: Vault service definition
- `pom.xml`: Maven dependencies

## Configuration
Edit `src/main/resources/application.properties` to set Vault address, token, and other properties.

## License
This project is open source under the MIT License.
