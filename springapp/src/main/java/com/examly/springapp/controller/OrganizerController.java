package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.service.OrganizerService;

@RestController
@RequestMapping("api/organizer")
public class OrganizerController {
    @Autowired
    OrganizerService organizerService;

    @PostMapping("/assign-player")
    public Boolean addPlayerToTeam(@RequestParam long playerid,@RequestParam long teamId){
        
    }

}
