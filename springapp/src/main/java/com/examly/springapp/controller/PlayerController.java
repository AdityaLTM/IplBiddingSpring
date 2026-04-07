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

import com.examly.springapp.entity.Player;
import com.examly.springapp.service.serviceImpl.PlayerServiceImpl;

@RestController
public class PlayerController {
     @Autowired
    PlayerServiceImpl pService;

    @PostMapping("api/player")
    public Player addPlayer(@RequestBody Player player){
    return pService.addPlayer(player);
    }

    @PutMapping("api/player/{playerId}")
    public Player updatdePlayer(@PathVariable long playerId,@RequestBody Player newplayer){
     return pService.updatePlayer(playerId, newplayer);
    }

    @GetMapping("api/player")
    public List`<Player>` getAllPlayers(){
         return pService.getAllPlayers();
    }

    @GetMapping("api/player/{playerId}")
    public Player getPlayerById(@PathVariable Long playerId){
      Optional`<Player>` opt = pService.getPlayerById(playerId);
      return opt.get();
    }

    @DeleteMapping("api/player/{playerId}")
    public boolean deletePlayerById(@PathVariable Long playerId){
       return pService.deletePlayerById(playerId);
    }

}

