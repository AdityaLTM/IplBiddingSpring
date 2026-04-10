package com.examly.springapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.entity.Player;

@Repository
public interface PlayerRepo extends JpaRepository<Player,Long> {
    List<Player> findByTeamTeamId(Long team);

    List<Player> findByTeamSoldTrue();

    List<Player> findByTeamSoldFalse();

    List<Player> findBySoldTrue();

    List<Player> findBySoldFalse();

}
