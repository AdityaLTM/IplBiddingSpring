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
    public List<Team> getList(){
        List <Team>teamList = new ArrayList<>();
        Team obj = new Team(1234L,"CSK",500000000,null);
        teamList.add(obj);
        return teamList;

    }

}
