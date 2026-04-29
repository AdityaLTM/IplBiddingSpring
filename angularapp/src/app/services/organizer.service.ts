import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Player } from 'src/models/player.model';
import { Team } from 'src/models/team.model';

export interface AssignPlayer {
  playerId: number;
  teamId: number;
}

@Injectable({ providedIn: 'root' })
export class OrganizerService {
  public baseUrl = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getUnsoldPlayers(): Observable<Player[]> {
    return this.http.get<Player[]>(`${this.baseUrl}/organizer/unsold-players`);
  }

  getTeams(): Observable<Team[]> {
    return this.http.get<Team[]>(`${this.baseUrl}/team`);
  }

  assignPlayerToTeam(assign: AssignPlayer): Observable<any> {
    return this.http.post(`${this.baseUrl}/organizer/assign-player?playerId=${assign.playerId}&teamId=${assign.teamId}`, {});
  }

  releasePlayerFromTeam(playerId: number): Observable<any> {
    return this.http.put(`${this.baseUrl}/organizer/release-player/${playerId}`, {});
  }

  getPlayerListInTeam(teamId: number): Observable<Player[]> {
    return this.http.get<Player[]>(`${this.baseUrl}/organizer/player-list/${teamId}`);
  }
}

