package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.entity.Player;

public interface PlayerService {

public abstract Player addPlayer(Player player);
public abstract Player updatePlayer(Long playerId, Player player);
public abstract List <Player> getAllPlayers();
public abstract Optional <Player> getPlayerById(long playerId);
public abstract boolean deletePlayerById(long playerId);
}