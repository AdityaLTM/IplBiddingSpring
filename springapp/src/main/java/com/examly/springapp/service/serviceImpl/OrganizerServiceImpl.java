package com.examly.springapp.service.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.entity.Player;
import com.examly.springapp.repository.PlayerRepo;
import com.examly.springapp.service.OrganizerService;

@Service
public class OrganizerServiceImpl implements OrganizerService {

    @Autowired
    PlayerRepo PlayerRep

    @Override
    public boolean assignPlayerToTeam(Long playerId, Long teamId) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public List<Player> getPlayerListByTeamId(Long team) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Player> getSoldPlayers() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Player> getUnsoldPlayers() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void releasePlayerFromTeam(Long team) {
        // TODO Auto-generated method stub
        
    }
    
    
}
