https://sonar.server.examly.io/dashboard?id=iamneo-production-2_dfeefadfdcbfffa346133715cedcbfacdbcone&codeScope=overall

Controller---------------------FOLDER

PlayerController.java--------------------------------------------------------


TeamController.java----------------------------------------------------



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
        List `<Team>`teamList = new ArrayList<>();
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



service--------------------------------------FOLDER---------------

PlayerService.java------------------------------------------



TeamService.java-------------------------------------------------------



-----------------------------------serviceImpl-----------------------SUB - FOLDER-------------------INSIDE SERVICE FOLDER--------------

PlayerServiceImpl.java--------------------------------------------------------



TeamServiceImpl.java----------------------------------------------------------------------





