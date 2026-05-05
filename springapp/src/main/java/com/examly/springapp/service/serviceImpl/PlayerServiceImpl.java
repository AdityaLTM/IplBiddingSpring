package com.examly.springapp.service.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.entity.Player;
import com.examly.springapp.repository.PlayerRepo;
import com.examly.springapp.service.PlayerService;

@Service
public class PlayerServiceImpl implements PlayerService {

    @Autowired
     PlayerRepo pRepo;

    @Override
    public Player addPlayer(Player player) {
        return pRepo.save(player);
    }

    @Override
    public List<Player> getAllPlayers() {
        return pRepo.findAll();
    }

    @Override
    public Optional<Player> getPlayerById(long playerId) {
        return pRepo.findById(playerId);
    }

    @Override
    public boolean deletePlayerById(long playerId) {
        if(pRepo.existsById(playerId)){
            pRepo.deleteById(playerId);
            return true;
           }else{
            return false;
           }
    }

    @Override
    public Player updatePlayer(Long playerId, Player player) {
        Player existing = pRepo.findById(playerId).orElseThrow(() -> new RuntimeException("Player not found"));
        existing.setName(player.getName());
        existing.setAge(player.getAge());
        existing.setCategory(player.getCategory());
        existing.setBiddingPrice(player.getBiddingPrice());
        existing.setSold(player.isSold());
        return pRepo.save(existing);
    }

}
