package com.gaming.dto;

public class GameParticipantDTO {
    private Long id;
    private Long gameId;
    private Long employeeId;
    private Long teamId;
    private String employeeName;
    private String teamName;

    public GameParticipantDTO() {}

    public GameParticipantDTO(Long id, Long gameId, Long employeeId, Long teamId, String employeeName, String teamName) {
        this.id = id;
        this.gameId = gameId;
        this.employeeId = employeeId;
        this.teamId = teamId;
        this.employeeName = employeeName;
        this.teamName = teamName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getGameId() { return gameId; }
    public void setGameId(Long gameId) { this.gameId = gameId; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public String getTeamName() { return teamName; }
    public void setTeamName(String teamName) { this.teamName = teamName; }
}
