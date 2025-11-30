# Gaming Application - Quick Start Guide

## Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.6+
- Docker (optional)

## Option 1: Run with Maven & npm (Development)

### Start Backend (Terminal 1)
```powershell
cd c:\Hackathon_Conf\backend\game-service
mvn clean install -DskipTests
mvn spring-boot:run
```

Backend will start on: http://localhost:8080
- API endpoints: http://localhost:8080/api
- H2 Console: http://localhost:8080/h2-console

### Start Frontend (Terminal 2)
```powershell
cd c:\Hackathon_Conf\frontend
npm install
npm run dev
```

Frontend will start on: http://localhost:3000

## Option 2: Run with Docker

### Build and start both services
```powershell
cd c:\Hackathon_Conf
docker-compose up --build
```

Or run in detached mode:
```powershell
docker-compose up -d --build
```

### Stop services
```powershell
docker-compose down
```

Access:
- Frontend: http://localhost:3000
- Backend: http://localhost:8080

## Default Login Credentials

**Admin User:**
- Username: `admin`
- Password: `admin123`

**Regular User:**
- Username: `player1`
- Password: `player123`

## API Endpoints

### Authentication (No token required)
- POST `/api/auth/login` - Login
- POST `/api/auth/register` - Register new user

### Games (Token required)
- GET `/api/games` - Get all games
- GET `/api/games/status/LIVE` - Get live games
- GET `/api/games/status/UPCOMING` - Get upcoming games
- GET `/api/games/status/COMPLETED` - Get completed games
- GET `/api/games/random` - Get random game
- POST `/api/games` - Create game
- PUT `/api/games/{id}` - Update game
- DELETE `/api/games/{id}` - Delete game

### Teams (Token required)
- GET `/api/teams` - Get all teams
- POST `/api/teams` - Create team
- PUT `/api/teams/{id}` - Update team
- DELETE `/api/teams/{id}` - Delete team

### Employees/Players (Token required)
- GET `/api/employees` - Get all employees
- POST `/api/employees` - Create employee
- PUT `/api/employees/{id}` - Update employee
- DELETE `/api/employees/{id}` - Delete employee

### Participants (Token required)
- POST `/api/participants/register` - Register for game
- GET `/api/participants/game/{gameId}` - Get participants by game
- GET `/api/participants/employee/{employeeId}` - Get games by employee

## H2 Database Console

URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:gamedb`
- Username: `sa`
- Password: (leave empty)

## Troubleshooting

### Backend won't start
- Check Java version: `java -version`
- Check port 8080 is free: `netstat -ano | findstr :8080`
- Clean Maven cache: `mvn clean`

### Frontend won't start
- Check Node version: `node -v`
- Check port 3000 is free: `netstat -ano | findstr :3000`
- Delete node_modules and reinstall: `rm -rf node_modules; npm install`

### Authentication issues
- Clear browser localStorage
- Check token in browser DevTools > Application > Local Storage
- Verify backend is running on port 8080

### Docker issues
- Check Docker is running: `docker --version`
- Remove old containers: `docker-compose down -v`
- Rebuild images: `docker-compose up --build --force-recreate`

## Application Features

1. **Live Games** - View games currently in progress with real-time scores
2. **Upcoming Games** - See scheduled games and register to participate
3. **Historical Games** - Browse completed games and results
4. **Random Picker** - Get a random game suggestion
5. **Player Registration** - Manage players and game registrations

## Architecture

- **Frontend:** React 18 + Vite + React Router
- **Backend:** Spring Boot 3.1.5 + Spring Security + JWT
- **Database:** H2 (in-memory)
- **Authentication:** JWT with Bearer tokens
- **Game Types:** Basketball, Volleyball, Badminton, Table Tennis (Indoor games only)
