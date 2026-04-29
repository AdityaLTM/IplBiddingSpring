import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Team } from 'src/models/team.model';
import { Player } from 'src/models/player.model';

@Injectable({ providedIn: 'root' })
export class AdminService {
  public baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getTeams(): Observable<Team[]> {
    return this.http.get<Team[]>(`${this.baseUrl}/team`);
  }

  createTeam(team: Team): Observable<Team> {
    return this.http.post<Team>(`${this.baseUrl}/team`, team);
  }

  updateTeam(teamId: number, team: Team): Observable<Team> {
    return this.http.put<Team>(`${this.baseUrl}/team/${teamId}`, team);
  }

  deleteTeam(teamId: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/team/${teamId}`);
  }

  getPlayers(): Observable<Player[]> {
    return this.http.get<Player[]>(`${this.baseUrl}/player`);
  }

  createPlayer(player: Player): Observable<Player> {
    return this.http.post<Player>(`${this.baseUrl}/player`, player);
  }

  updatePlayer(playerId: number, player: Player): Observable<Player> {
    return this.http.put<Player>(`${this.baseUrl}/player/${playerId}`, player);
  }

  deletePlayer(playerId: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/player/${playerId}`);
  }
}

