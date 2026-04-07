package com.examly.springapp.service.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.entity.Team;
import com.examly.springapp.repository.TeamRepo;
import com.examly.springapp.service.TeamService;
@Service
public class TeamServiceImpl implements TeamService{

    @Autowired
    TeamRepo tRepo;

    @Override
    public Team addTeam(Team team) {

    return tRepo.save(team);
    }

    @Override
    public boolean deleteTeamById(long teamId) {
       if(tRepo.existsById(teamId)){
        tRepo.deleteById(teamId);
        return true;
       }else{
        return false;
       }
    }

    @Override
    public List<Team> getAllTeams() {

    return tRepo.findAll();
    }

    @Override
    public Optional<Team> getTeamById(long teamId) {

    return tRepo.findById(teamId);
    }

    @Override
    public Team updateTeam(Long teamId, Team team) {

    return null;
    }

}
