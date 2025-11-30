package com.gaming.service;

import com.gaming.dto.GameDTO;
import com.gaming.dto.TeamDTO;
import com.gaming.entity.Game;
import com.gaming.entity.GameStatus;
import com.gaming.entity.GameType;
import com.gaming.entity.Team;
import com.gaming.repository.GameRepository;
import com.gaming.repository.GameParticipantRepository;
import java.util.ArrayList;
import com.gaming.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class GameService {
    private final GameRepository gameRepository;
    private final TeamRepository teamRepository;
    private final GameParticipantRepository gameParticipantRepository;
    private final Random random = new Random();

    public GameService(GameRepository gameRepository, TeamRepository teamRepository, GameParticipantRepository gameParticipantRepository) {
        this.gameRepository = gameRepository;
        this.teamRepository = teamRepository;
        this.gameParticipantRepository = gameParticipantRepository;
    }

    @Transactional(readOnly = true)
    public List<GameDTO> getAllGames() {
        return gameRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GameDTO> getCompletedGames() {
        return gameRepository.findByStatusOrderByScheduledTimeDesc(GameStatus.COMPLETED).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GameDTO> getGamesByType(String type) {
        try {
            GameType gameType = GameType.valueOf(type.toUpperCase());
            return gameRepository.findByGameType(gameType).stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            return new ArrayList<>();
        }
    }

    @Transactional(readOnly = true)
    public List<GameDTO> getLiveGames() {
        return gameRepository.findByStatus(GameStatus.LIVE).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GameDTO> getUpcomingGames() {
        return gameRepository.findByStatusOrderByScheduledTimeAsc(GameStatus.UPCOMING).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public GameDTO getGameById(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));
        return convertToDTO(game);
    }

    @Transactional
    public GameDTO createGame(GameDTO gameDTO) {
        Game game = new Game();
        game.setName(gameDTO.getName());
        game.setGameType(gameDTO.getGameType());
        game.setStatus(gameDTO.getStatus() != null ? gameDTO.getStatus() : GameStatus.UPCOMING);
        game.setScheduledTime(gameDTO.getScheduledTime());
        game.setVenue(gameDTO.getVenue());
        game.setDescription(gameDTO.getDescription());
        game.setTeam1Score(gameDTO.getTeam1Score());
        game.setTeam2Score(gameDTO.getTeam2Score());

        if (gameDTO.getTeam1() != null && gameDTO.getTeam1().getId() != null) {
            Team team1 = teamRepository.findById(gameDTO.getTeam1().getId())
                    .orElseThrow(() -> new RuntimeException("Team1 not found"));
            game.setTeam1(team1);
        }

        if (gameDTO.getTeam2() != null && gameDTO.getTeam2().getId() != null) {
            Team team2 = teamRepository.findById(gameDTO.getTeam2().getId())
                    .orElseThrow(() -> new RuntimeException("Team2 not found"));
            game.setTeam2(team2);
        }

        Game savedGame = gameRepository.save(game);
        return convertToDTO(savedGame);
    }

    @Transactional
    public GameDTO updateGame(Long id, GameDTO gameDTO) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with id: " + id));

        game.setName(gameDTO.getName());
        game.setGameType(gameDTO.getGameType());
        game.setStatus(gameDTO.getStatus());
        game.setScheduledTime(gameDTO.getScheduledTime());
        game.setStartTime(gameDTO.getStartTime());
        game.setEndTime(gameDTO.getEndTime());
        game.setVenue(gameDTO.getVenue());
        game.setDescription(gameDTO.getDescription());
        game.setTeam1Score(gameDTO.getTeam1Score());
        game.setTeam2Score(gameDTO.getTeam2Score());

        Game updatedGame = gameRepository.save(game);
        return convertToDTO(updatedGame);
    }

    @Transactional
    public void deleteGame(Long id) {
        gameRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public GameDTO getRandomGame() {
        List<Game> upcomingGames = gameRepository.findByStatus(GameStatus.UPCOMING);
        if (upcomingGames.isEmpty()) {
            throw new RuntimeException("No upcoming games available");
        }
        Game randomGame = upcomingGames.get(random.nextInt(upcomingGames.size()));
        return convertToDTO(randomGame);
    }

    private GameDTO convertToDTO(Game game) {
        GameDTO dto = new GameDTO();
        dto.setId(game.getId());
        dto.setName(game.getName());
        dto.setGameType(game.getGameType());
        dto.setStatus(game.getStatus());
        dto.setScheduledTime(game.getScheduledTime());
        dto.setStartTime(game.getStartTime());
        dto.setEndTime(game.getEndTime());
        dto.setVenue(game.getVenue());
        dto.setDescription(game.getDescription());
        dto.setTeam1Score(game.getTeam1Score());
        dto.setTeam2Score(game.getTeam2Score());

        if (game.getTeam1() != null) {
            dto.setTeam1(convertTeamToDTO(game.getTeam1()));
        }
        if (game.getTeam2() != null) {
            dto.setTeam2(convertTeamToDTO(game.getTeam2()));
        }

        Long participantCount = gameParticipantRepository.countByGame(game);
        dto.setParticipantCount(participantCount);

        return dto;
    }

    private TeamDTO convertTeamToDTO(Team team) {
        TeamDTO dto = new TeamDTO();
        dto.setId(team.getId());
        dto.setName(team.getName());
        dto.setLogo(team.getLogo());
        dto.setDescription(team.getDescription());
        return dto;
    }
}
