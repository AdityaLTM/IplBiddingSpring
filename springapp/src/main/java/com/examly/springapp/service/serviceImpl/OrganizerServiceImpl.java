package com.examly.springapp.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.entity.Player;
import com.examly.springapp.entity.Team;
import com.examly.springapp.exception.PlayerAlreadyAssignedException;
import com.examly.springapp.repository.PlayerRepo;
import com.examly.springapp.repository.TeamRepo;
import com.examly.springapp.service.OrganizerService;

@Service
public class OrganizerServiceImpl implements OrganizerService {

    @Autowired
    PlayerRepo playerRepo;

    @Autowired
    TeamRepo teamRepo;

    @Override
    public boolean assignPlayerToTeam(Long playerId, Long teamId) {
        Player p = playerRepo.findById(playerId).orElse(null);
        Team t = teamRepo.findById(teamId).orElse(null);
        if(p!=null && t!=null){
            if(p.isSold()){
                throw new PlayerAlreadyAssignedException("Player already Assigned");
            }
            p.setTeam(t);
            playerRepo.save(p);
            return true;
        }
        return false;
    }

    @Override
    public List<Player> getPlayerListByTeamId(Long teamId) {
        return playerRepo.findByTeamId(teamId);
    }

    @Override
    public List<Player> getSoldPlayers() {
        return playerRepo.findBySoldTrue();
    }

    @Override
    public List<Player> getUnsoldPlayers() {
        return playerRepo.findBySoldFalse();  
    }

    @Override
    public void releasePlayerFromTeam(Long playerId) {
        Player p = playerRepo.findById(playerId).orElseThrow(()-> new RuntimeException("Player does not exists"));
        if(p!=null){
            p.setTeam(null);
            p.setSold(false);
            playerRepo.save(p);
        }
        
    }
    
    
}
