# Stock Tracker Application

A Spring Boot application that tracks stock market data using scheduled jobs with Quartz Scheduler and KLS data fetching capabilities.

## Project Structure

```
stock-tracker/
├── src/
│   └── main/
│       └── java/
│           └── com/example/
│               ├── client/
│               │   └── FMPClient.java
│               ├── config/
│               │   └── QuartzConfig.java
│               ├── controller/
│               │   └── StockController.java
│               ├── dto/
│               │   └── MarketSummaryResponse.java
│               ├── entity/
│               │   └── StockData.java
│               ├── klse/
│               │   └── KLSEFetcher.java
│               ├── repository/
│               │   └── StockDataRepository.java
│               ├── scheduler/
│               │   └── StockDataQuartzJob.java
│               ├── service/
│               │   └── StockDataService.java
│               └── StockTrackerApplication.java
└── resources/
    ├── static/
    ├── templates/
    └── application.properties
```

## Features

- **Stock Data Tracking**: Fetches and stores stock market data
- **Scheduled Jobs**: Uses Quartz Scheduler for automated data collection
- **FMP API Integration**: Integrates with Financial Modeling Prep API
- **KLSE Integration**: Supports Kuala Lumpur Stock Exchange data
- **REST API**: Provides endpoints for accessing stock data
- **MySQL Database**: Persistent storage with connection pooling (HikariCP)
- **Auto Schema Management**: JPA entities automatically create database tables
- **Web Scraping**: Uses JSoup for HTML parsing and data extraction
- **HTTP Client**: Apache HttpClient for external API calls with retry logic
- **OpenFeign**: Declarative REST client integration
- **Zero Database Setup**: Automatically creates database and tables on startup

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java 8 or higher** (Project is configured for Java 8)
- **Maven 3.6+**
- **MySQL Database** (version 5.7 or higher recommended)
- **Git** (for cloning the repository)

## Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd stock-tracker
   ```

2. **Configure the database**
   
   Edit `src/main/resources/application.properties` and **update the database credentials**:
   
   ```properties
   spring.application.name=stock-tracker

   # MySQL Database configuration
   # IMPORTANT: Change username and password to your MySQL credentials
   spring.datasource.url=jdbc:mysql://localhost:3306/stockdb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&createDatabaseIfNotExist=true
   spring.datasource.username=YOUR_MYSQL_USERNAME
   spring.datasource.password=YOUR_MYSQL_PASSWORD

   # JPA/Hibernate configuration
   spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.format_sql=true

   # Connection pool settings (optional but recommended)
   spring.datasource.hikari.maximum-pool-size=20
   spring.datasource.hikari.minimum-idle=5
   spring.datasource.hikari.connection-timeout=30000
   spring.datasource.hikari.idle-timeout=600000
   spring.datasource.hikari.max-lifetime=1800000

   # Application port
   server.port=8080

   # FMP API Configuration
   fmp.api.base-url=https://financialmodelingprep.com/api/v3
   fmp.api.key=NNEhfCCJrJRoEo9XU2X4b530NNbrB2Cb

   # HTTP Client Configuration
   http.client.timeout=30000
   http.client.max-retries=3

   # Disable H2 console since we're using MySQL
   spring.h2.console.enabled=false
   ```
   
   **⚠️ IMPORTANT**: Replace `YOUR_MYSQL_USERNAME` and `YOUR_MYSQL_PASSWORD` with your actual MySQL database credentials.

3. **API Configuration**
   
   The application is configured to use **Financial Modeling Prep (FMP) API**. The API key is already included in the configuration, but you may want to:
   - Get your own FMP API key from [financialmodelingprep.com](https://financialmodelingprep.com)
   - Replace the existing API key if needed
   - Monitor API usage limits

## Quick Start

**Prerequisites**: Ensure MySQL is installed and running on your system.

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd stock-tracker
   ```

2. **Set up MySQL database**
   
   The application will automatically:
   - Create the database `stockdb` if it doesn't exist
   - Create all necessary tables based on JPA entities
   - Set up the database schema using Hibernate
   
   You only need to:
   - Ensure MySQL is running
   - Update the username/password in `application.properties`
   - Make sure your MySQL user has sufficient privileges (CREATE, DROP, ALTER, INSERT, UPDATE, DELETE, SELECT)

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

## Running the Application

### Method 1: Using Maven

1. **Install dependencies**
   ```bash
   mvn clean install
   ```

2. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

### Method 2: Using JAR file

1. **Build the JAR**
   ```bash
   mvn clean package
   ```

2. **Run the JAR**
   ```bash
   java -jar target/stock-tracker-0.0.1-SNAPSHOT.jar
   ```

### Method 3: Using IDE

1. Import the project into your IDE (IntelliJ IDEA, Eclipse, etc.)
2. Run the `StockTrackerApplication.java` main class

## Application Configuration

## Dependencies Overview

This project uses the following key dependencies:

- **Spring Boot 2.7.18** - Main framework
- **Spring Boot Starter Web** - REST API capabilities
- **Spring Boot Starter Data JPA** - Database operations
- **Spring Boot Starter Quartz** - Job scheduling
- **Spring Cloud OpenFeign** - Declarative REST clients
- **JSoup 1.16.1** - HTML parsing and web scraping
- **Apache HttpClient 4.5.13** - HTTP operations
- **Jackson Databind 2.12.7.1** - JSON processing
- **MySQL Connector 8.0.33** - MySQL database driver
- **H2 Database** - In-memory database for testing
- **Spring Boot DevTools** - Development utilities

Create a database named `stock_tracker` in your chosen database system:

```sql
-- For MySQL
CREATE DATABASE stock_tracker;

-- Grant permissions (adjust username as needed)
GRANT ALL PRIVILEGES ON stock_tracker.* TO 'your_username'@'localhost';
```

### Scheduler Configuration

The application uses Quartz for scheduling. Jobs are configured in `QuartzConfig.java`. You can modify the scheduling frequency by updating the cron expressions.

## API Endpoints

Once the application is running, you can access the following endpoints:

- **Base URL**: `http://localhost:8080`

### Stock Data Endpoints

- `GET /api/stocks` - Retrieve all stock data
- `GET /api/stocks/{symbol}` - Get specific stock by symbol
- `POST /api/stocks` - Add new stock data
- `PUT /api/stocks/{id}` - Update stock data
- `DELETE /api/stocks/{id}` - Delete stock data

### Market Summary

- `GET /api/market/summary` - Get market summary information

## Testing the Application

1. **Start the application** using one of the methods above

2. **Verify the application is running**
   ```bash
   curl http://localhost:8080/api/stocks
   ```

3. **Test database connection**
   
   Connect to your MySQL database and verify the tables were created:
   ```sql
   -- Connect to MySQL
   mysql -u root -p
   
   -- Use the database
   USE stockdb;
   
   -- Check if tables were created
   SHOW TABLES;
   
   -- Test the stock_data table
   SELECT * FROM stock_data;
   ```
   
   You should see the `stock_data` table listed and the SELECT query should run without errors (even if it returns no rows initially).

4. **Check application logs** for successful startup
   ```
   2024-XX-XX XX:XX:XX INFO  - Started StockTrackerApplication
   2024-XX-XX XX:XX:XX INFO  - Stock data job started
   2024-XX-XX XX:XX:XX INFO  - Database tables created successfully
   ```

5. **Verify API endpoints are accessible**
   ```bash
   # Test market summary endpoint
   curl http://localhost:8080/api/market/summary
   
   # Test stocks endpoint
   curl http://localhost:8080/api/stocks
   ```

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify database is running
   - Check connection parameters in `application.properties`
   - Ensure database user has proper permissions

2. **Port Already in Use**
   - Change port in `application.properties`:
     ```properties
     server.port=8081
     ```

3. **API Key Issues**
   - Verify API keys are correctly set
   - Check API rate limits
   - Ensure API endpoints are accessible

4. **Quartz Scheduler Issues**
   - Check database tables are created for Quartz
   - Verify job configurations in `QuartzConfig.java`

### Logs

Application logs are available in:
- Console output (default)
- `logs/` directory (if configured)

To enable debug logging, add to `application.properties`:
```properties
logging.level.com.example=DEBUG
logging.level.org.quartz=DEBUG
```

## Development

### Adding New Features

1. **New Stock Data Sources**: Implement new fetcher classes in the `klse` package
2. **Additional Schedulers**: Create new job classes extending `QuartzJobBean`
3. **New Endpoints**: Add controllers in the `controller` package

### Running Tests

```bash
mvn test
```

## Production Deployment

For production deployment:

1. **Update application.properties** for production database
2. **Set environment variables** for sensitive data:
   ```bash
   export DB_PASSWORD=your_production_password
   export FMP_API_KEY=your_production_api_key
   ```
3. **Build production JAR**:
   ```bash
   mvn clean package -Pprod
   ```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## Support

For issues and questions:
- Check the logs for error messages
- Review this README for common solutions
- Create an issue in the repository

## Technical Notes

- **Java Version**: Configured for Java 8 compatibility
- **Spring Boot Version**: 2.7.18 (stable LTS version)
- **Spring Cloud Version**: 2021.0.9 (compatible with Spring Boot 2.7.x)
- **Build Tool**: Maven with Spring Boot plugin
- **Database Support**: MySQL (production) and H2 (development/testing)
- **Web Scraping**: JSoup for parsing HTML content
- **HTTP Operations**: Apache HttpClient for reliable HTTP communications
- **Microservices Ready**: Spring Cloud integration for distributed systems

## License

Ingenious Labs Assignment Project