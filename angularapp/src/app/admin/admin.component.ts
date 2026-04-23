import { Component } from '@angular/core';      
import { Player } from 'src/models/player.model';
import { Team } from 'src/models/team.model';

@Component({
  selector: 'app-admin',
  templateUrl: './admin.component.html',
  styleUrls: ['./admin.component.css']
})
export class AdminComponent {
teams:Team[]=[];
players:Player[]=[];

getTeams(){

}
createTeam(team:Team){

}
editTeam(team:Team){

}
saveEditedTeam(team:Team){

}
cancelEditTeam(){

}
deleteTeam(teamId:number){

}
getPlayers(){

}
createPlayer(player:Player){

}
editPlayer(player:Player){

}
saveEditedPlayer(player:Player){

}
cancelEditPlayer(){

}
deletePlayer(playerId:number){
  
}
}
