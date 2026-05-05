package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.entity.Player;
import com.examly.springapp.service.OrganizerService;

@RestController
@RequestMapping("/api/organizer")
public class OrganizerController {
    @Autowired
    OrganizerService organizerService;

    @PostMapping("/assign-player")
    public Boolean addPlayerToTeam(@RequestParam long playerId, @RequestParam long teamId) {
        return organizerService.assignPlayerToTeam(playerId, teamId);
    }

    @GetMapping("/unsold-players")
    public List<Player> getUnsoldPlayers(){
        return organizerService.getUnsoldPlayers();
    }

    @GetMapping("/sold-players")
    public List<Player> getSoldPlayers(){
        return organizerService.getSoldPlayers();
    }

    @GetMapping("/player-list/{teamId}")
    public List<Player> getPlayerListByTeamId(@PathVariable long teamId){
        return organizerService.getPlayerListByTeamId(teamId);
    }

    @PutMapping("/release-player/{playerId}")
    public boolean releasePlayerFromTeam(@PathVariable long playerId){
        organizerService.releasePlayerFromTeam(playerId);
        return true;
    }

}
