package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import com.examly.springapp.entity.Team;

public interface TeamService {
public abstract Team addTeam(Team team);
public abstract Team updateTeam(Long teamId, Team team);
public abstract List <Team> getAllTeams();
public abstract Optional <Team> getTeamById(long teamId);
public abstract boolean deleteTeamById(long teamId);
}
