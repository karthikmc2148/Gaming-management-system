package com.gaming.service;

import com.gaming.dto.GameParticipantDTO;
import com.gaming.entity.Employee;
import com.gaming.entity.Game;
import com.gaming.entity.GameParticipant;
import com.gaming.entity.Team;
import com.gaming.repository.EmployeeRepository;
import com.gaming.repository.GameParticipantRepository;
import com.gaming.repository.GameRepository;
import com.gaming.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GameParticipantService {
    private final GameParticipantRepository participantRepository;
    private final GameRepository gameRepository;
    private final EmployeeRepository employeeRepository;
    private final TeamRepository teamRepository;

    public GameParticipantService(GameParticipantRepository participantRepository, GameRepository gameRepository, EmployeeRepository employeeRepository, TeamRepository teamRepository) {
        this.participantRepository = participantRepository;
        this.gameRepository = gameRepository;
        this.employeeRepository = employeeRepository;
        this.teamRepository = teamRepository;
    }

    @Transactional
    public GameParticipantDTO registerParticipant(Long gameId, Long employeeId, Long teamId) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Check if already registered
        if (participantRepository.findByGameAndEmployee(game, employee).isPresent()) {
            throw new RuntimeException("Employee already registered for this game");
        }

        GameParticipant participant = new GameParticipant();
        participant.setGame(game);
        participant.setEmployee(employee);

        if (teamId != null) {
            Team team = teamRepository.findById(teamId)
                    .orElseThrow(() -> new RuntimeException("Team not found"));
            participant.setTeam(team);
        }

        GameParticipant savedParticipant = participantRepository.save(participant);
        return convertToDTO(savedParticipant);
    }

    @Transactional(readOnly = true)
    public List<GameParticipantDTO> getParticipantsByGame(Long gameId) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));
        return participantRepository.findByGame(game).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<GameParticipantDTO> getParticipantsByEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        return participantRepository.findByEmployee(employee).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public void unregisterParticipant(Long participantId) {
        participantRepository.deleteById(participantId);
    }

    private GameParticipantDTO convertToDTO(GameParticipant participant) {
        GameParticipantDTO dto = new GameParticipantDTO();
        dto.setId(participant.getId());
        dto.setGameId(participant.getGame().getId());
        dto.setEmployeeId(participant.getEmployee().getId());
        dto.setEmployeeName(participant.getEmployee().getName());
        
        if (participant.getTeam() != null) {
            dto.setTeamId(participant.getTeam().getId());
            dto.setTeamName(participant.getTeam().getName());
        }
        
        return dto;
    }
}
