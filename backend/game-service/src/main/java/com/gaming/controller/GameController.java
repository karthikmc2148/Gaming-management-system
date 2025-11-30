package com.gaming.controller;

import com.gaming.dto.GameDTO;
import com.gaming.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("API is working! Authentication successful!");
    }

    @GetMapping
    public ResponseEntity<List<GameDTO>> getAllGames() {
        List<GameDTO> games = gameService.getAllGames();
        System.out.println("Fetching all games. Count: " + games.size());
        return ResponseEntity.ok(games);
    }

    @GetMapping("/status/COMPLETED")
    public ResponseEntity<List<GameDTO>> getCompletedGames() {
        return ResponseEntity.ok(gameService.getCompletedGames());
    }

    @GetMapping("/status/LIVE")
    public ResponseEntity<List<GameDTO>> getLiveGames() {
        List<GameDTO> games = gameService.getLiveGames();
        System.out.println("Fetching live games. Count: " + games.size());
        return ResponseEntity.ok(games);
    }

    @GetMapping("/status/UPCOMING")
    public ResponseEntity<List<GameDTO>> getUpcomingGames() {
        return ResponseEntity.ok(gameService.getUpcomingGames());
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<GameDTO>> getGamesByType(@PathVariable String type) {
        return ResponseEntity.ok(gameService.getGamesByType(type));
    }

    @GetMapping("/random")
    public ResponseEntity<GameDTO> getRandomGame() {
        try {
            return ResponseEntity.ok(gameService.getRandomGame());
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDTO> getGameById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(gameService.getGameById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PostMapping
    public ResponseEntity<GameDTO> createGame(@RequestBody GameDTO gameDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gameService.createGame(gameDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GameDTO> updateGame(@PathVariable Long id, @RequestBody GameDTO gameDTO) {
        try {
            return ResponseEntity.ok(gameService.updateGame(id, gameDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteGame(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from GameController!";
    }
}
