import { Component, OnInit } from '@angular/core';
import { Team } from 'src/models/team.model';
import { Player } from 'src/models/player.model';
import { OrganizerService, AssignPlayer } from '../services/organizer.service';

@Component({
  selector: 'app-organizer',
  templateUrl: './organizer.component.html',
  styleUrls: ['./organizer.component.css']
})
export class OrganizerComponent implements OnInit {
  teams: Team[] = [];
  unsoldPlayers: Player[] = [];
  players: Player[] = [];
  categories: string[] = ['Batsman', 'Bowler', 'WK', 'Allrounder'];
  selectedCategory = '';
  selectedTeamId: { [key: number]: any } = {};
  showList: { [key: number]: boolean } = {};
  teamPlayers: { [key: number]: Player[] } = {};
  assign: AssignPlayer = { playerId: 0, teamId: 0 };

  constructor(private organizerService: OrganizerService) {}

  ngOnInit(): void {
    this.getUnsoldPlayers();
    this.getTeams();
  }

  getUnsoldPlayers(): void {
    this.organizerService.getUnsoldPlayers().subscribe(data => this.unsoldPlayers = data);
  }

  getTeams(): void {
    this.organizerService.getTeams().subscribe(data => this.teams = data);
  }

  getPlayerListInTeam(teamId: number): void {
    this.organizerService.getPlayerListInTeam(teamId).subscribe(data => {
      this.teamPlayers[teamId] = data;
    });
  }

  togglePlayerList(teamId: number): void {
    this.showList[teamId] = !this.showList[teamId];
    if (this.showList[teamId]) {
      this.getPlayerListInTeam(teamId);
    }
  }

  filteredPlayers(): Player[] {
    if (!this.selectedCategory) return this.unsoldPlayers;
    return this.unsoldPlayers.filter(p => p.category === this.selectedCategory);
  }

  assignPlayerToTeam(playerId: any): void {
    const teamId = this.selectedTeamId[playerId];
    if (!teamId) return;
    this.organizerService.assignPlayerToTeam({ playerId, teamId }).subscribe({
      next: () => {
        this.getUnsoldPlayers();
        this.teams.forEach(t => { if (t.id && this.showList[t.id]) this.getPlayerListInTeam(t.id); });
      },
      error: (err) => alert(err.error || 'Exceeds team budget')
    });
  }

  releasePlayerFromTeam(playerId: any): void {
    if (confirm('Are you sure you want to release this player?')) {
      this.organizerService.releasePlayerFromTeam(playerId).subscribe(() => {
        this.getUnsoldPlayers();
        this.teams.forEach(t => { if (t.id && this.showList[t.id]) this.getPlayerListInTeam(t.id); });
      });
    }
  }
}
