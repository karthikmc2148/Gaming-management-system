package com.gaming.repository;

import com.gaming.entity.Game;
import com.gaming.entity.GameStatus;
import com.gaming.entity.GameType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    List<Game> findByStatus(GameStatus status);
    List<Game> findByGameType(GameType gameType);
    List<Game> findByStatusOrderByScheduledTimeDesc(GameStatus status);
    List<Game> findByStatusOrderByScheduledTimeAsc(GameStatus status);
}
