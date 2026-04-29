import { Component, Input, Output, EventEmitter } from '@angular/core';
import { Team } from 'src/models/team.model';

@Component({
  selector: 'app-team',
  templateUrl: './team.component.html',
  styleUrls: ['./team.component.css']
})
export class TeamComponent {
  @Input() teams: Team[] = [];
  @Input() editedTeam: Team | null = null;

  @Output() editTeamEvent = new EventEmitter<Team>();
  @Output() saveEditedTeamEvent = new EventEmitter<Team>();
  @Output() cancelEditTeamEvent = new EventEmitter<void>();
  @Output() deleteTeamEvent = new EventEmitter<number>();
  @Output() createTeamEvent = new EventEmitter<Team>();

  newTeam: Team = { name: '', maximumBudget: 0 };

  onEditTeam(team: Team): void {
    this.editTeamEvent.emit(team);
  }

  onSaveEditedTeam(): void {
    this.saveEditedTeamEvent.emit(this.editedTeam!);
  }

  onCancelEditTeam(): void {
    this.cancelEditTeamEvent.emit();
  }

  onDeleteTeam(teamId: number): void {
    this.deleteTeamEvent.emit(teamId);
  }

  createTeam(): void {
    this.createTeamEvent.emit({ ...this.newTeam });
    this.newTeam = { name: '', maximumBudget: 0 };
  }

  maxBidStatus(): string {
    const budget = this.newTeam.maximumBudget || 0;
    if (budget <= 0) return 'Invalid';
    if (budget < 500000) return 'Low';
    if (budget < 5000000) return 'Medium';
    return 'High';
  }
}
