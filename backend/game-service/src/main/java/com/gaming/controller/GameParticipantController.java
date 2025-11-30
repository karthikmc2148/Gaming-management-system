package com.gaming.controller;

import com.gaming.dto.GameParticipantDTO;
import com.gaming.service.GameParticipantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/participants")
@CrossOrigin(origins = "*")
public class GameParticipantController {
    private final GameParticipantService participantService;

    public GameParticipantController(GameParticipantService participantService) {
        this.participantService = participantService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerParticipant(@RequestBody Map<String, Long> request) {
        try {
            Long gameId = request.get("gameId");
            Long employeeId = request.get("employeeId");
            Long teamId = request.get("teamId");
            
            GameParticipantDTO participant = participantService.registerParticipant(gameId, employeeId, teamId);
            return ResponseEntity.status(HttpStatus.CREATED).body(participant);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/game/{gameId}")
    public ResponseEntity<List<GameParticipantDTO>> getParticipantsByGame(@PathVariable Long gameId) {
        return ResponseEntity.ok(participantService.getParticipantsByGame(gameId));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<GameParticipantDTO>> getParticipantsByEmployee(@PathVariable Long employeeId) {
        return ResponseEntity.ok(participantService.getParticipantsByEmployee(employeeId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> unregisterParticipant(@PathVariable Long id) {
        participantService.unregisterParticipant(id);
        return ResponseEntity.noContent().build();
    }
}
