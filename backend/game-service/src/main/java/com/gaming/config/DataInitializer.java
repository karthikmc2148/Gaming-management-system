package com.gaming.config;

import com.gaming.entity.*;
import com.gaming.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    private final TeamRepository teamRepository;
    private final GameRepository gameRepository;
    private final EmployeeRepository employeeRepository;
    private final GameParticipantRepository gameParticipantRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(TeamRepository teamRepository, GameRepository gameRepository, EmployeeRepository employeeRepository, GameParticipantRepository gameParticipantRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.teamRepository = teamRepository;
        this.gameRepository = gameRepository;
        this.employeeRepository = employeeRepository;
        this.gameParticipantRepository = gameParticipantRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        initializeUsers();
        initializeTeams();
        initializeEmployees();
        initializeGames();
        initializeParticipants();
    }

    private void initializeUsers() {
        // Create admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@gaming.com");
        admin.setName("Admin User");
        Set<String> adminRoles = new HashSet<>();
        adminRoles.add("ADMIN");
        adminRoles.add("USER");
        admin.setRoles(adminRoles);
        userRepository.save(admin);

        // Create regular user
        User user = new User();
        user.setUsername("player1");
        user.setPassword(passwordEncoder.encode("player123"));
        user.setEmail("player1@gaming.com");
        user.setName("Player One");
        Set<String> userRoles = new HashSet<>();
        userRoles.add("USER");
        user.setRoles(userRoles);
        userRepository.save(user);
    }

    private void initializeTeams() {
        Team team1 = new Team(null, "Warriors", "🏀", "Professional basketball team from California", null);
        Team team2 = new Team(null, "Lakers", "⭐", "Championship basketball team with 17 titles", null);
        Team team3 = new Team(null, "Thunder", "⚡", "Dynamic football team known for speed", null);
        Team team4 = new Team(null, "Eagles", "🦅", "Elite football team with fierce defense", null);
        Team team5 = new Team(null, "Strikers", "⚽", "Soccer champions with best offense", null);
        Team team6 = new Team(null, "Titans", "🏈", "Power team dominating the league", null);
        Team team7 = new Team(null, "Phoenix", "🔥", "Rising stars in basketball", null);
        Team team8 = new Team(null, "Dragons", "🐉", "Legendary cricket champions", null);
        Team team9 = new Team(null, "Hurricanes", "🌪️", "Fast-paced volleyball specialists", null);
        Team team10 = new Team(null, "Mavericks", "🤠", "Independent and skilled players", null);

        teamRepository.save(team1);
        teamRepository.save(team2);
        teamRepository.save(team3);
        teamRepository.save(team4);
        teamRepository.save(team5);
        teamRepository.save(team6);
        teamRepository.save(team7);
        teamRepository.save(team8);
        teamRepository.save(team9);
        teamRepository.save(team10);
    }

    private void initializeGames() {
        // Historical Games - Indoor only
        Game game1 = new Game();
        game1.setName("Championship Finals");
        game1.setTeam1(teamRepository.findByName("Warriors").orElse(null));
        game1.setTeam2(teamRepository.findByName("Lakers").orElse(null));
        game1.setTeam1Score(98);
        game1.setTeam2Score(95);
        game1.setStatus(GameStatus.COMPLETED);
        game1.setGameType(GameType.BASKETBALL);
        game1.setScheduledTime(LocalDateTime.now().minusDays(5));
        game1.setStartTime(LocalDateTime.now().minusDays(5));
        game1.setEndTime(LocalDateTime.now().minusDays(5).plusHours(2));
        game1.setVenue("Main Arena");
        game1.setDescription("Epic championship finale");
        gameRepository.save(game1);

        Game histGame4 = new Game();
        histGame4.setName("Volleyball State Championship");
        histGame4.setTeam1(teamRepository.findByName("Hurricanes").orElse(null));
        histGame4.setTeam2(teamRepository.findByName("Titans").orElse(null));
        histGame4.setTeam1Score(3);
        histGame4.setTeam2Score(1);
        histGame4.setStatus(GameStatus.COMPLETED);
        histGame4.setGameType(GameType.VOLLEYBALL);
        histGame4.setScheduledTime(LocalDateTime.now().minusDays(20));
        histGame4.setStartTime(LocalDateTime.now().minusDays(20));
        histGame4.setEndTime(LocalDateTime.now().minusDays(20).plusHours(2));
        histGame4.setVenue("Olympic Sports Complex");
        histGame4.setDescription("Best of 5 sets championship");
        gameRepository.save(histGame4);

        Game histGame5 = new Game();
        histGame5.setName("Basketball Playoff Semifinals");
        histGame5.setTeam1(teamRepository.findByName("Mavericks").orElse(null));
        histGame5.setTeam2(teamRepository.findByName("Lakers").orElse(null));
        histGame5.setTeam1Score(87);
        histGame5.setTeam2Score(92);
        histGame5.setStatus(GameStatus.COMPLETED);
        histGame5.setGameType(GameType.BASKETBALL);
        histGame5.setScheduledTime(LocalDateTime.now().minusDays(25));
        histGame5.setStartTime(LocalDateTime.now().minusDays(25));
        histGame5.setEndTime(LocalDateTime.now().minusDays(25).plusHours(2));
        histGame5.setVenue("Downtown Arena");
        histGame5.setDescription("Overtime thriller decided the winner");
        gameRepository.save(histGame5);

        Game histGame9 = new Game();
        histGame9.setName("Badminton Championship");
        histGame9.setTeam1(teamRepository.findByName("Hurricanes").orElse(null));
        histGame9.setTeam2(teamRepository.findByName("Mavericks").orElse(null));
        histGame9.setTeam1Score(21);
        histGame9.setTeam2Score(19);
        histGame9.setStatus(GameStatus.COMPLETED);
        histGame9.setGameType(GameType.BADMINTON);
        histGame9.setScheduledTime(LocalDateTime.now().minusDays(45));
        histGame9.setStartTime(LocalDateTime.now().minusDays(45));
        histGame9.setEndTime(LocalDateTime.now().minusDays(45).plusHours(1));
        histGame9.setVenue("Indoor Sports Hall");
        histGame9.setDescription("Intense final game rallies");
        gameRepository.save(histGame9);

        Game histGame10 = new Game();
        histGame10.setName("Table Tennis Doubles Final");
        histGame10.setTeam1(teamRepository.findByName("Lakers").orElse(null));
        histGame10.setTeam2(teamRepository.findByName("Titans").orElse(null));
        histGame10.setTeam1Score(3);
        histGame10.setTeam2Score(0);
        histGame10.setStatus(GameStatus.COMPLETED);
        histGame10.setGameType(GameType.TABLE_TENNIS);
        histGame10.setScheduledTime(LocalDateTime.now().minusDays(50));
        histGame10.setStartTime(LocalDateTime.now().minusDays(50));
        histGame10.setEndTime(LocalDateTime.now().minusDays(50).plusHours(1));
        histGame10.setVenue("Recreation Center");
        histGame10.setDescription("Dominant performance in straight sets");
        gameRepository.save(histGame10);

        Game histGame11 = new Game();
        histGame11.setName("Volleyball Spring League");
        histGame11.setTeam1(teamRepository.findByName("Warriors").orElse(null));
        histGame11.setTeam2(teamRepository.findByName("Dragons").orElse(null));
        histGame11.setTeam1Score(3);
        histGame11.setTeam2Score(2);
        histGame11.setStatus(GameStatus.COMPLETED);
        histGame11.setGameType(GameType.VOLLEYBALL);
        histGame11.setScheduledTime(LocalDateTime.now().minusDays(30));
        histGame11.setStartTime(LocalDateTime.now().minusDays(30));
        histGame11.setEndTime(LocalDateTime.now().minusDays(30).plusHours(2));
        histGame11.setVenue("Sports Complex");
        histGame11.setDescription("Five-set thriller with comeback victory");
        gameRepository.save(histGame11);

        Game histGame12 = new Game();
        histGame12.setName("Badminton Masters Cup");
        histGame12.setTeam1(teamRepository.findByName("Eagles").orElse(null));
        histGame12.setTeam2(teamRepository.findByName("Phoenix").orElse(null));
        histGame12.setTeam1Score(21);
        histGame12.setTeam2Score(18);
        histGame12.setStatus(GameStatus.COMPLETED);
        histGame12.setGameType(GameType.BADMINTON);
        histGame12.setScheduledTime(LocalDateTime.now().minusDays(35));
        histGame12.setStartTime(LocalDateTime.now().minusDays(35));
        histGame12.setEndTime(LocalDateTime.now().minusDays(35).plusHours(1));
        histGame12.setVenue("Indoor Stadium");
        histGame12.setDescription("Lightning-fast rallies and precision shots");
        gameRepository.save(histGame12);

        Game histGame13 = new Game();
        histGame13.setName("Table Tennis Championship");
        histGame13.setTeam1(teamRepository.findByName("Strikers").orElse(null));
        histGame13.setTeam2(teamRepository.findByName("Thunder").orElse(null));
        histGame13.setTeam1Score(3);
        histGame13.setTeam2Score(1);
        histGame13.setStatus(GameStatus.COMPLETED);
        histGame13.setGameType(GameType.TABLE_TENNIS);
        histGame13.setScheduledTime(LocalDateTime.now().minusDays(40));
        histGame13.setStartTime(LocalDateTime.now().minusDays(40));
        histGame13.setEndTime(LocalDateTime.now().minusDays(40).plusHours(1));
        histGame13.setVenue("Recreation Hall");
        histGame13.setDescription("Quick reflexes and powerful spins");
        gameRepository.save(histGame13);

        Game histGame14 = new Game();
        histGame14.setName("Basketball Regional Finals");
        histGame14.setTeam1(teamRepository.findByName("Phoenix").orElse(null));
        histGame14.setTeam2(teamRepository.findByName("Hurricanes").orElse(null));
        histGame14.setTeam1Score(105);
        histGame14.setTeam2Score(102);
        histGame14.setStatus(GameStatus.COMPLETED);
        histGame14.setGameType(GameType.BASKETBALL);
        histGame14.setScheduledTime(LocalDateTime.now().minusDays(15));
        histGame14.setStartTime(LocalDateTime.now().minusDays(15));
        histGame14.setEndTime(LocalDateTime.now().minusDays(15).plusHours(2));
        histGame14.setVenue("Central Arena");
        histGame14.setDescription("High-scoring battle with triple overtime");
        gameRepository.save(histGame14);

        // Live Games - Indoor only
        Game game4 = new Game();
        game4.setName("Basketball Showdown");
        game4.setTeam1(teamRepository.findByName("Warriors").orElse(null));
        game4.setTeam2(teamRepository.findByName("Lakers").orElse(null));
        game4.setTeam1Score(45);
        game4.setTeam2Score(42);
        game4.setStatus(GameStatus.LIVE);
        game4.setGameType(GameType.BASKETBALL);
        game4.setScheduledTime(LocalDateTime.now().minusMinutes(30));
        game4.setStartTime(LocalDateTime.now().minusMinutes(30));
        game4.setVenue("Sports Complex");
        game4.setDescription("Halftime excitement");
        gameRepository.save(game4);

        Game liveGame2 = new Game();
        liveGame2.setName("Volleyball Battle");
        liveGame2.setTeam1(teamRepository.findByName("Hurricanes").orElse(null));
        liveGame2.setTeam2(teamRepository.findByName("Titans").orElse(null));
        liveGame2.setTeam1Score(2);
        liveGame2.setTeam2Score(1);
        liveGame2.setStatus(GameStatus.LIVE);
        liveGame2.setGameType(GameType.VOLLEYBALL);
        liveGame2.setScheduledTime(LocalDateTime.now().minusHours(1));
        liveGame2.setStartTime(LocalDateTime.now().minusHours(1));
        liveGame2.setVenue("Olympic Hall");
        liveGame2.setDescription("Sets are heating up!");
        gameRepository.save(liveGame2);

        // Upcoming Games - Indoor only
        Game game8 = new Game();
        game8.setName("Volleyball Finals");
        game8.setTeam1(teamRepository.findByName("Hurricanes").orElse(null));
        game8.setTeam2(teamRepository.findByName("Phoenix").orElse(null));
        game8.setStatus(GameStatus.UPCOMING);
        game8.setGameType(GameType.VOLLEYBALL);
        game8.setScheduledTime(LocalDateTime.now().plusDays(3));
        game8.setVenue("Sports Arena");
        game8.setDescription("High-flying volleyball action");
        gameRepository.save(game8);

        Game game9 = new Game();
        game9.setName("Basketball Derby");
        game9.setTeam1(teamRepository.findByName("Mavericks").orElse(null));
        game9.setTeam2(teamRepository.findByName("Warriors").orElse(null));
        game9.setStatus(GameStatus.UPCOMING);
        game9.setGameType(GameType.BASKETBALL);
        game9.setScheduledTime(LocalDateTime.now().plusDays(4));
        game9.setVenue("Downtown Court");
        game9.setDescription("Battle of the best shooters");
        gameRepository.save(game9);

        Game upGame3 = new Game();
        upGame3.setName("Badminton Tournament");
        upGame3.setTeam1(teamRepository.findByName("Eagles").orElse(null));
        upGame3.setTeam2(teamRepository.findByName("Dragons").orElse(null));
        upGame3.setStatus(GameStatus.UPCOMING);
        upGame3.setGameType(GameType.BADMINTON);
        upGame3.setScheduledTime(LocalDateTime.now().plusDays(2));
        upGame3.setVenue("Indoor Sports Complex");
        upGame3.setDescription("Fast-paced shuttlecock action");
        gameRepository.save(upGame3);

        Game upGame4 = new Game();
        upGame4.setName("Table Tennis Showdown");
        upGame4.setTeam1(teamRepository.findByName("Lakers").orElse(null));
        upGame4.setTeam2(teamRepository.findByName("Mavericks").orElse(null));
        upGame4.setStatus(GameStatus.UPCOMING);
        upGame4.setGameType(GameType.TABLE_TENNIS);
        upGame4.setScheduledTime(LocalDateTime.now().plusDays(5));
        upGame4.setVenue("Recreation Center");
        upGame4.setDescription("Spin masters compete");
        gameRepository.save(upGame4);

        Game upGame5 = new Game();
        upGame5.setName("Basketball Championship");
        upGame5.setTeam1(teamRepository.findByName("Thunder").orElse(null));
        upGame5.setTeam2(teamRepository.findByName("Phoenix").orElse(null));
        upGame5.setStatus(GameStatus.UPCOMING);
        upGame5.setGameType(GameType.BASKETBALL);
        upGame5.setScheduledTime(LocalDateTime.now().plusDays(7));
        upGame5.setVenue("Main Arena");
        upGame5.setDescription("Season finale - don't miss it!");
        gameRepository.save(upGame5);

        Game upGame6 = new Game();
        upGame6.setName("Volleyball League Match");
        upGame6.setTeam1(teamRepository.findByName("Strikers").orElse(null));
        upGame6.setTeam2(teamRepository.findByName("Warriors").orElse(null));
        upGame6.setStatus(GameStatus.UPCOMING);
        upGame6.setGameType(GameType.VOLLEYBALL);
        upGame6.setScheduledTime(LocalDateTime.now().plusDays(6));
        upGame6.setVenue("Sports Complex");
        upGame6.setDescription("Crucial match for playoff positions");
        gameRepository.save(upGame6);
    }

    private void initializeParticipants() {
        // Register employees for upcoming games
        java.util.List<Game> upcomingGames = gameRepository.findByStatus(GameStatus.UPCOMING);
        java.util.List<Employee> allEmployees = employeeRepository.findAll();

        if (!upcomingGames.isEmpty() && !allEmployees.isEmpty()) {
            // Game 5 - Season Opener (3 participants)
            if (upcomingGames.size() > 0) {
                Game game = upcomingGames.get(0);
                registerEmployeeForGame(allEmployees.get(0), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(1), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(2), game, game.getTeam1());
            }

            // Game 6 - Tennis Tournament (2 participants)
            if (upcomingGames.size() > 1) {
                Game game = upcomingGames.get(1);
                registerEmployeeForGame(allEmployees.get(3), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(4), game, game.getTeam2());
            }

            // Game 7 - Cricket Championship (5 participants)
            if (upcomingGames.size() > 2) {
                Game game = upcomingGames.get(2);
                registerEmployeeForGame(allEmployees.get(5), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(6), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(7), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(8), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(9), game, game.getTeam1());
            }

            // Game 8 - Volleyball Finals (4 participants)
            if (upcomingGames.size() > 3) {
                Game game = upcomingGames.get(3);
                registerEmployeeForGame(allEmployees.get(10), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(11), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(12), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(13), game, game.getTeam2());
            }

            // Game 9 - Basketball Derby (3 participants)
            if (upcomingGames.size() > 4) {
                Game game = upcomingGames.get(4);
                registerEmployeeForGame(allEmployees.get(0), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(5), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(10), game, game.getTeam1());
            }

            // Game 10 - Football Premier League (6 participants)
            if (upcomingGames.size() > 5 && allEmployees.size() > 14) {
                Game game = upcomingGames.get(5);
                registerEmployeeForGame(allEmployees.get(1), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(2), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(3), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(4), game, game.getTeam2());
                registerEmployeeForGame(allEmployees.get(14), game, game.getTeam1());
                registerEmployeeForGame(allEmployees.get(12), game, game.getTeam2());
            }
        }

        // Register employees for live games (watching)
        java.util.List<Game> liveGames = gameRepository.findByStatus(GameStatus.LIVE);
        if (!liveGames.isEmpty() && !allEmployees.isEmpty()) {
            // Live Game 1 - Mid-Season Clash (7 watching)
            if (liveGames.size() > 0) {
                Game game = liveGames.get(0);
                for (int i = 0; i < Math.min(7, allEmployees.size()); i++) {
                    registerEmployeeForGame(allEmployees.get(i), game, null);
                }
            }

            // Live Game 2 - Basketball Showdown (5 watching)
            if (liveGames.size() > 1) {
                Game game = liveGames.get(1);
                for (int i = 5; i < Math.min(10, allEmployees.size()); i++) {
                    registerEmployeeForGame(allEmployees.get(i), game, null);
                }
            }
        }
    }

    private void registerEmployeeForGame(Employee employee, Game game, Team team) {
        GameParticipant participant = new GameParticipant();
        participant.setEmployee(employee);
        participant.setGame(game);
        participant.setTeam(team);
        gameParticipantRepository.save(participant);
    }

    private void initializeEmployees() {
        Employee emp1 = new Employee(null, "John Smith", "john.smith@company.com", "Engineering", "555-0101", null);
        Employee emp2 = new Employee(null, "Sarah Johnson", "sarah.j@company.com", "Marketing", "555-0102", null);
        Employee emp3 = new Employee(null, "Mike Williams", "mike.w@company.com", "Sales", "555-0103", null);
        Employee emp4 = new Employee(null, "Emily Davis", "emily.d@company.com", "HR", "555-0104", null);
        Employee emp5 = new Employee(null, "David Brown", "david.b@company.com", "Engineering", "555-0105", null);
        Employee emp6 = new Employee(null, "Lisa Anderson", "lisa.a@company.com", "Finance", "555-0106", null);
        Employee emp7 = new Employee(null, "Robert Taylor", "robert.t@company.com", "Operations", "555-0107", null);
        Employee emp8 = new Employee(null, "Jennifer Martinez", "jennifer.m@company.com", "Marketing", "555-0108", null);
        Employee emp9 = new Employee(null, "James Wilson", "james.w@company.com", "Engineering", "555-0109", null);
        Employee emp10 = new Employee(null, "Maria Garcia", "maria.g@company.com", "HR", "555-0110", null);
        Employee emp11 = new Employee(null, "Christopher Lee", "chris.l@company.com", "Sales", "555-0111", null);
        Employee emp12 = new Employee(null, "Amanda White", "amanda.w@company.com", "Finance", "555-0112", null);
        Employee emp13 = new Employee(null, "Daniel Harris", "daniel.h@company.com", "Engineering", "555-0113", null);
        Employee emp14 = new Employee(null, "Michelle Clark", "michelle.c@company.com", "Operations", "555-0114", null);
        Employee emp15 = new Employee(null, "Kevin Rodriguez", "kevin.r@company.com", "Marketing", "555-0115", null);

        employeeRepository.save(emp1);
        employeeRepository.save(emp2);
        employeeRepository.save(emp3);
        employeeRepository.save(emp4);
        employeeRepository.save(emp5);
        employeeRepository.save(emp6);
        employeeRepository.save(emp7);
        employeeRepository.save(emp8);
        employeeRepository.save(emp9);
        employeeRepository.save(emp10);
        employeeRepository.save(emp11);
        employeeRepository.save(emp12);
        employeeRepository.save(emp13);
        employeeRepository.save(emp14);
        employeeRepository.save(emp15);
    }
}
