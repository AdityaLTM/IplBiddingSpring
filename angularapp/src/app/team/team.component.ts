import { Component } from '@angular/core';
import { Team } from 'src/models/team.model';

@Component({
  selector: 'app-team',
  templateUrl: './team.component.html',
  styleUrls: ['./team.component.css']
})
export class TeamComponent {
  teams:Team[]=[];
  newTeam:Team;
  name:String;
  maximumBudget:number;

  onEditTeam(team:Team){

  }
  onSaveEditedTeam(){

  }
  onCancelEditTeam(){

  }
  onDeleteTeam(teamId:number){

  }
  createTeam(){

  }
  maxBidStatus(){
    
  }
}
