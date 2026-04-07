https://sonar.server.examly.io/dashboard?id=iamneo-production-2_dfeefadfdcbfffa346133715cedcbfacdbcone&codeScope=overall


Controller---------------------FOLDER

PlayerController.java--------------------------------------------------------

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

TeamController.java----------------------------------------------------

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

TestController.java-------------------------------------------------------------------

package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.entity.Team;
@RestController
public class TestController {

    @GetMapping("api/test/welcome")
    public String returnWelcome(){
       return "Welcome to Spring Boot Project";

    }

    @GetMapping("api/test/team")
    public List`<Team>` getList(){
        List`<Team>`teamList = new ArrayList<>();
        Team obj = new Team(1234L,"CSK",500000000);
        teamList.add(obj);
        return teamList;

    }

}

entity------------------------------------------------FOLDER

Player.java---------------------------------------------------------


Team.java------------------------------------------------------------------


repository--------------------------------------------------------FOLDER

PlayerRepo.java-----------------------------------------------------------------------------

package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.entity.Player;

@Repository
public interface PlayerRepo extends JpaRepository<Player,Long> {

}

TeamRepo.java-------------------------------------------------------------------------

package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.entity.Team;

@Repository
public interface TeamRepo extends JpaRepository<Team,Long>{

}

service--------------------------------------FOLDER---------------

PlayerService.java------------------------------------------

package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.entity.Player;

public interface PlayerService {

public abstract Player addPlayer(Player player);
public abstract Player updatePlayer(Long playerId, Player player);
public abstract List`<Player>` getAllPlayers();
public abstract Optional`<Player>` getPlayerById(long playerId);
public abstract boolean deletePlayerById(long playerId);
}

TeamService.java-------------------------------------------------------

package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.entity.Team;

public interface TeamService {
public abstract Team addTeam(Team team);
public abstract Team updateTeam(Long teamId, Team team);
public abstract List`<Team>` getAllTeams();
public abstract Optional`<Team>` getTeamById(long teamId);
public abstract boolean deleteTeamById(long teamId);
}

-----------------------------------serviceImpl-----------------------SUB - FOLDER-------------------INSIDE SERVICE FOLDER--------------

PlayerServiceImpl.java--------------------------------------------------------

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
    public List`<Player>` getAllPlayers() {
        return pRepo.findAll();
    }

    @Override
    public Optional`<Player>` getPlayerById(long playerId) {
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
        return null;
    }

}

TeamServiceImpl.java----------------------------------------------------------------------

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
    public List`<Team>` getAllTeams() {

    return tRepo.findAll();
    }

    @Override
    public Optional`<Team>` getTeamById(long teamId) {

    return tRepo.findById(teamId);
    }

    @Override
    public Team updateTeam(Long teamId, Team team) {

    return null;
    }

}
