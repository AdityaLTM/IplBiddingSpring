package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.entity.Team;
import com.examly.springapp.service.serviceImpl.TeamServiceImpl;

@RestController
public class TeamController {

    @Autowired
    TeamServiceImpl tService;

    @PostMapping("api/team")
    public Team addTeam(@RequestBody Team team){
    return tService.addTeam(team);
    }

    @PutMapping("api/team/{teamId}")
    public Team updatdeTeam(@PathVariable long teamId,@RequestBody Team newteam){
     return tService.updateTeam(teamId, newteam);
    }

    @GetMapping("api/team")
    public List`<Team>` getAllTeam(){
         return tService.getAllTeams();
    }

    @GetMapping("api/team/{teamId}")
    public Team getTeamById(@PathVariable Long teamId){
      Optional`<Team>` opt = tService.getTeamById(teamId);
      return opt.get();
    }

    @DeleteMapping("api/team/{teamId}")
    public boolean deleteTeamById(@PathVariable Long teamId){
       return tService.deleteTeamById(teamId);
    }

}