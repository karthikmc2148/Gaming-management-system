package com.gaming.dto;

import com.gaming.entity.GameStatus;
import com.gaming.entity.GameType;
import java.time.LocalDateTime;

public class GameDTO {
    private Long id;
    private String name;
    private TeamDTO team1;
    private TeamDTO team2;
    private Integer team1Score;
    private Integer team2Score;
    private GameStatus status;
    private GameType gameType;
    private LocalDateTime scheduledTime;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String venue;
    private String description;
    private Long participantCount;

    public GameDTO() {}

    public GameDTO(Long id, String name, TeamDTO team1, TeamDTO team2, Integer team1Score, Integer team2Score,
                   GameStatus status, GameType gameType, LocalDateTime scheduledTime, LocalDateTime startTime,
                   LocalDateTime endTime, String venue, String description, Long participantCount) {
        this.id = id;
        this.name = name;
        this.team1 = team1;
        this.team2 = team2;
        this.team1Score = team1Score;
        this.team2Score = team2Score;
        this.status = status;
        this.gameType = gameType;
        this.scheduledTime = scheduledTime;
        this.startTime = startTime;
        this.endTime = endTime;
        this.venue = venue;
        this.description = description;
        this.participantCount = participantCount;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public TeamDTO getTeam1() { return team1; }
    public void setTeam1(TeamDTO team1) { this.team1 = team1; }

    public TeamDTO getTeam2() { return team2; }
    public void setTeam2(TeamDTO team2) { this.team2 = team2; }

    public Integer getTeam1Score() { return team1Score; }
    public void setTeam1Score(Integer team1Score) { this.team1Score = team1Score; }

    public Integer getTeam2Score() { return team2Score; }
    public void setTeam2Score(Integer team2Score) { this.team2Score = team2Score; }

    public GameStatus getStatus() { return status; }
    public void setStatus(GameStatus status) { this.status = status; }

    public GameType getGameType() { return gameType; }
    public void setGameType(GameType gameType) { this.gameType = gameType; }

    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }

    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getParticipantCount() { return participantCount; }
    public void setParticipantCount(Long participantCount) { this.participantCount = participantCount; }
}
