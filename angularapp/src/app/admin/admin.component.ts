import { Component, OnInit } from '@angular/core';
import { Team } from 'src/models/team.model';
import { Player } from 'src/models/player.model';
import { AdminService } from '../services/admin.service';

@Component({
  selector: 'app-admin',
  templateUrl: './admin.component.html',
  styleUrls: ['./admin.component.css']
})
export class AdminComponent implements OnInit {
  teams: Team[] = [];
  players: Player[] = [];
  editingTeam: Team | null = null;
  editingPlayer: Player | null = null;

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.getTeams();
    this.getPlayers();
  }

  getTeams(): void {
    this.adminService.getTeams().subscribe(data => this.teams = data);
  }

  getPlayers(): void {
    this.adminService.getPlayers().subscribe(data => this.players = data);
  }

  createTeam(team: Team): void {
    this.adminService.createTeam(team).subscribe(() => this.getTeams());
  }

  editTeam(team: Team): void {
    this.editingTeam = { ...team };
  }

  saveEditedTeam(team: Team): void {
    this.adminService.updateTeam(team.id!, team).subscribe(() => {
      this.getTeams();
      this.editingTeam = null;
    });
  }

  cancelEditTeam(): void {
    this.editingTeam = null;
  }

  deleteTeam(teamId: number): void {
    this.adminService.deleteTeam(teamId).subscribe(() => this.getTeams());
  }

  createPlayer(player: Player): void {
    this.adminService.createPlayer(player).subscribe(() => this.getPlayers());
  }

  editPlayer(player: Player): void {
    this.editingPlayer = { ...player };
  }

  saveEditedPlayer(player: Player): void {
    this.adminService.updatePlayer(player.id, player).subscribe(() => {
      this.getPlayers();
      this.editingPlayer = null;
    });
  }

  cancelEditPlayer(): void {
    this.editingPlayer = null;
  }

  deletePlayer(playerId: number): void {
    this.adminService.deletePlayer(playerId).subscribe(() => this.getPlayers());
  }
}
