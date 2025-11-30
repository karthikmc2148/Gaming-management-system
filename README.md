# Gaming Application - Tournament Management System

A comprehensive gaming application with React frontend and Spring Boot microservices backend, featuring H2 database for data persistence.

## Features

### 🎮 Core Features
- **Live Games**: View ongoing games with real-time scores and live indicators
- **Historical Games**: Browse completed games with winners and final scores
- **Upcoming Games**: See scheduled games and register to participate
- **Random Game Picker**: Randomly select an upcoming game to watch
- **Employee Management**: Add and manage employees who can register for games
- **Game Registration**: Employees can opt-in to participate in games

### 🏆 Game Types Supported
- Football
- Basketball
- Cricket
- Volleyball
- Tennis
- Badminton
- Table Tennis

## Technology Stack

### Backend
- **Spring Boot 3.1.5** - Microservices framework
- **H2 Database** - In-memory database
- **Spring Data JPA** - Data persistence
- **Lombok** - Reduce boilerplate code
- **Maven** - Dependency management

### Frontend
- **React 18.2** - UI library
- **React Router DOM** - Client-side routing
- **Axios** - HTTP client
- **React Icons** - Icon library
- **Vite** - Build tool and dev server

## Project Structure

```
Hackathon_Conf/
├── backend/
│   └── game-service/
│       ├── src/main/java/com/gaming/
│       │   ├── entity/          # JPA entities
│       │   ├── repository/      # Data repositories
│       │   ├── service/         # Business logic
│       │   ├── controller/      # REST controllers
│       │   ├── dto/             # Data transfer objects
│       │   └── config/          # Configuration classes
│       ├── src/main/resources/
│       │   └── application.yml  # Application configuration
│       └── pom.xml              # Maven dependencies
│
└── frontend/
    ├── src/
    │   ├── components/          # React components
    │   ├── services/            # API service layer
    │   ├── App.jsx              # Main app component
    │   └── main.jsx             # Entry point
    ├── package.json             # NPM dependencies
    └── vite.config.js           # Vite configuration
```

## Setup and Installation

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- Maven 3.6 or higher

### Backend Setup

1. Navigate to the backend directory:
```powershell
cd backend\game-service
```

2. Build the project:
```powershell
mvn clean install
```

3. Run the Spring Boot application:
```powershell
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

**H2 Console**: Access at `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:gamedb`
- Username: `sa`
- Password: (leave blank)

### Frontend Setup

1. Navigate to the frontend directory:
```powershell
cd frontend
```

2. Install dependencies:
```powershell
npm install
```

3. Start the development server:
```powershell
npm run dev
```

The frontend will start on `http://localhost:3000`

## API Endpoints

### Games API
- `GET /api/games` - Get all games
- `GET /api/games/historical` - Get completed games
- `GET /api/games/live` - Get live games
- `GET /api/games/upcoming` - Get upcoming games
- `GET /api/games/random` - Get random upcoming game
- `GET /api/games/{id}` - Get game by ID
- `POST /api/games` - Create new game
- `PUT /api/games/{id}` - Update game
- `DELETE /api/games/{id}` - Delete game

### Teams API
- `GET /api/teams` - Get all teams
- `GET /api/teams/{id}` - Get team by ID
- `POST /api/teams` - Create new team
- `PUT /api/teams/{id}` - Update team
- `DELETE /api/teams/{id}` - Delete team

### Employees API
- `GET /api/employees` - Get all employees
- `GET /api/employees/{id}` - Get employee by ID
- `POST /api/employees` - Create new employee
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee

### Participants API
- `POST /api/participants/register` - Register employee for game
- `GET /api/participants/game/{gameId}` - Get participants by game
- `GET /api/participants/employee/{employeeId}` - Get games by employee
- `DELETE /api/participants/{id}` - Unregister participant

## Sample Data

The application comes with pre-loaded sample data:

### Teams
- Warriors (Basketball)
- Lakers (Basketball)
- Thunder (Football)
- Eagles (Football)
- Strikers (Soccer)
- Titans (Football)

### Employees
- John Smith (Engineering)
- Sarah Johnson (Marketing)
- Mike Williams (Sales)
- Emily Davis (HR)
- David Brown (Engineering)

### Games
- 2 Completed games (Historical)
- 2 Live games (In-progress)
- 3 Upcoming games (Scheduled)

## Features in Detail

### 1. Live Games
- Auto-refreshes every 5 seconds
- Shows current scores
- Live indicator animation
- Participant count

### 2. Historical Games
- Displays completed games
- Shows winners with trophy icons
- Final scores and game details
- Chronologically ordered

### 3. Upcoming Games
- Future scheduled games
- Time remaining until game starts
- Quick registration feature
- Team selection option

### 4. Random Picker
- Animated dice roll effect
- Randomly selects from upcoming games
- Detailed game information
- Team showcase with logos

### 5. Employee Registration
- Add new employees
- View employee directory
- Track registered games per employee
- Quick registration for games

## UI/UX Features

- **Gradient Backgrounds**: Modern purple gradient theme
- **Animations**: Smooth transitions and hover effects
- **Live Indicators**: Blinking badges for live games
- **Responsive Design**: Works on desktop, tablet, and mobile
- **Card-based Layout**: Clean, organized presentation
- **Modal Dialogs**: Intuitive registration process
- **Color-coded Status**: Different colors for live, upcoming, and completed games

## Development

### Adding New Game Types
Edit `backend/game-service/src/main/java/com/gaming/entity/GameType.java` and add new enum values.

### Modifying Styles
All component styles are in their respective CSS files in `frontend/src/components/`.

### Database Schema
The H2 database schema is auto-created from JPA entities on application startup.

## Troubleshooting

### Backend Issues
- Ensure Java 17+ is installed: `java -version`
- Check port 8080 is available
- Verify Maven installation: `mvn -version`

### Frontend Issues
- Clear npm cache: `npm cache clean --force`
- Delete node_modules and reinstall: `rm -rf node_modules; npm install`
- Check port 3000 is available

### CORS Issues
The backend is configured with `@CrossOrigin(origins = "*")` for development. For production, configure specific origins.

## Production Deployment

### Backend
1. Build JAR: `mvn clean package`
2. Run: `java -jar target/game-service-1.0.0.jar`
3. Consider using PostgreSQL/MySQL instead of H2 for production

### Frontend
1. Build: `npm run build`
2. Deploy `dist` folder to web server
3. Update API base URL in `src/services/api.js`

## Future Enhancements
- Real-time score updates using WebSockets
- User authentication and authorization
- Live streaming integration
- Mobile app version
- Advanced statistics and analytics
- Tournament bracket management
- Push notifications for game updates

## License
This project is created for hackathon/educational purposes.

## Support
For issues or questions, please create an issue in the repository.
