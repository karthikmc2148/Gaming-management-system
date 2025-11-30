# Gaming Application - User Guide

## Quick Start

### Easy Setup (Recommended)
1. Open PowerShell in the `Hackathon_Conf` directory
2. Run: `.\start.ps1`
3. Wait for both services to start
4. Open browser to `http://localhost:3000`

### Manual Setup
**Terminal 1 - Backend:**
```powershell
cd backend\game-service
mvn clean install
mvn spring-boot:run
```

**Terminal 2 - Frontend:**
```powershell
cd frontend
npm install
npm run dev
```

## Application Features

### 1. Live Games Screen
**Access:** Click "Live Games" in navigation or go to homepage

**Features:**
- Real-time game scores
- Blinking "LIVE" indicator
- Auto-refresh every 5 seconds
- Team logos and names
- Current participant count
- Game venue and description

**Use Case:**
- Watch ongoing games
- Monitor live scores
- See who's currently playing

### 2. Upcoming Games Screen
**Access:** Click "Upcoming" in navigation

**Features:**
- View scheduled games
- See time remaining until game starts
- Register for games
- Select team preference
- View number of registered participants

**Use Case:**
- Browse future games
- Register to participate
- Plan your schedule

**How to Register:**
1. Click "Register" button on any game card
2. Select your employee profile from dropdown
3. Optionally select a team
4. Click "Confirm Registration"

### 3. Historical Games Screen
**Access:** Click "History" in navigation

**Features:**
- View completed games
- See final scores
- Winner highlighted with trophy icon
- Game date and time
- Venue information

**Use Case:**
- Review past games
- Check game results
- View game history

### 4. Random Game Picker
**Access:** Click "Random Pick" in navigation

**Features:**
- Animated dice roll effect
- Randomly selects upcoming game
- Detailed game showcase
- Team information with logos
- Game statistics

**Use Case:**
- Can't decide which game to watch?
- Let the app pick for you!
- Discover new games

**How to Use:**
1. Click "Pick Random Game" button
2. Watch the dice roll animation
3. View selected game details
4. Click "Pick Another Game" to try again

### 5. Employee Registration Screen
**Access:** Click "Register" in navigation

**Features:**
- Employee directory
- Add new employees
- View employee details
- See registered games per employee

**How to Add Employee:**
1. Click "Add New Employee" button
2. Fill in details:
   - Full Name (required)
   - Email (required)
   - Department (required)
   - Phone Number (optional)
3. Click "Add Employee"

**How to View Employee Games:**
1. Click on any employee card in the list
2. View their details on the right panel
3. See list of games they're registered for

## Navigation Guide

### Main Navigation Bar
Located at the top of the screen with the following sections:

- **🏆 Gaming Arena** (Logo) - Returns to homepage
- **🏆 Live Games** - View ongoing games
- **📅 Upcoming** - Browse and register for future games
- **📜 History** - View completed games
- **🎲 Random Pick** - Get random game suggestion
- **👥 Register** - Manage employees

### Visual Indicators

**Live Games:**
- Red pulsing badge
- Auto-refreshing scores
- Participant count

**Upcoming Games:**
- Orange countdown badge
- Time remaining display
- Registration button

**Completed Games:**
- Green completion badge
- Winner highlighted in gold
- Trophy icon for winners

## Game Types

The application supports various sports:
- ⚽ Football
- 🏀 Basketball
- 🏏 Cricket
- 🏐 Volleyball
- 🎾 Tennis
- 🏸 Badminton
- 🏓 Table Tennis

Each game card shows the sport type in a badge at the top-right corner.

## Data Management

### H2 Database Console
**Access:** `http://localhost:8080/h2-console`

**Credentials:**
- JDBC URL: `jdbc:h2:mem:gamedb`
- Username: `sa`
- Password: (leave blank)

**Available Tables:**
- `TEAMS` - Team information
- `GAMES` - Game details
- `EMPLOYEES` - Employee records
- `GAME_PARTICIPANTS` - Registration data

### Sample Data
The application comes pre-loaded with:
- 6 teams
- 7 games (2 completed, 2 live, 3 upcoming)
- 5 employees

## API Testing

### Using Browser
You can test API endpoints directly in the browser:
- All games: `http://localhost:8080/api/games`
- Live games: `http://localhost:8080/api/games/live`
- Upcoming: `http://localhost:8080/api/games/upcoming`
- Historical: `http://localhost:8080/api/games/historical`
- Teams: `http://localhost:8080/api/teams`
- Employees: `http://localhost:8080/api/employees`

### Using Postman/Insomnia
Import these endpoints for testing:

**Create Game:**
```json
POST http://localhost:8080/api/games
{
  "name": "Championship Match",
  "gameType": "FOOTBALL",
  "status": "UPCOMING",
  "scheduledTime": "2025-11-25T18:00:00",
  "venue": "Main Stadium",
  "description": "Season finale",
  "team1": { "id": 1 },
  "team2": { "id": 2 }
}
```

**Register for Game:**
```json
POST http://localhost:8080/api/participants/register
{
  "gameId": 5,
  "employeeId": 1,
  "teamId": 1
}
```

## Troubleshooting

### Backend Not Starting
1. Check Java version: `java -version` (need 17+)
2. Check Maven: `mvn -version`
3. Verify port 8080 is free
4. Check console for errors

### Frontend Not Starting
1. Check Node.js: `node --version` (need 16+)
2. Clear cache: `npm cache clean --force`
3. Reinstall: `rm -rf node_modules; npm install`
4. Verify port 3000 is free

### Can't Connect to Backend
1. Ensure backend is running on port 8080
2. Check browser console for CORS errors
3. Verify API URL in `frontend/src/services/api.js`

### Data Not Showing
1. Check browser console for errors
2. Verify backend is running
3. Check H2 console for data
4. Refresh the page

## Tips and Best Practices

### For Best Experience:
1. Use Chrome, Firefox, or Edge browser
2. Keep both backend and frontend running
3. Don't close the PowerShell windows
4. Refresh page if data seems stale

### Performance:
- Live games auto-refresh every 5 seconds
- Don't register same employee twice for same game
- Use random picker when undecided

### Development:
- Backend changes require restart
- Frontend has hot-reload enabled
- Check console logs for debugging

## Support

For issues:
1. Check the console logs (browser F12)
2. Review the README.md
3. Check backend terminal for errors
4. Verify all services are running

## Advanced Features

### Custom Game Creation
Use H2 console or API to create custom games:
1. Create teams first
2. Then create games with team references
3. Update game status as needed

### Score Updates
For live games, update scores via API:
```json
PUT http://localhost:8080/api/games/{id}
{
  "team1Score": 3,
  "team2Score": 2,
  "status": "LIVE"
}
```

### Bulk Operations
Use the H2 console for bulk data operations:
- Insert multiple teams
- Create game schedules
- Update game statuses

## Keyboard Shortcuts

- `Ctrl + R` - Refresh page
- `F12` - Open developer console
- `Ctrl + Shift + I` - Open developer tools

## Mobile Experience

The application is responsive and works on mobile devices:
- Navigation adapts to smaller screens
- Cards stack vertically
- Touch-friendly buttons
- Optimized for all screen sizes

Enjoy using the Gaming Application! 🎮🏆
