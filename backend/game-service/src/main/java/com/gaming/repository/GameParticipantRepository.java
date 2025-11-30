package com.gaming.repository;

import com.gaming.entity.GameParticipant;
import com.gaming.entity.Game;
import com.gaming.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface GameParticipantRepository extends JpaRepository<GameParticipant, Long> {
    List<GameParticipant> findByGame(Game game);
    List<GameParticipant> findByEmployee(Employee employee);
    Optional<GameParticipant> findByGameAndEmployee(Game game, Employee employee);
    Long countByGame(Game game);
}
