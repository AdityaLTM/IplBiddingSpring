import { Component } from '@angular/core';
import { Player } from 'src/models/player.model';
import { Team } from 'src/models/team.model';

@Component({
  selector: 'app-organizer',
  templateUrl: './organizer.component.html',
  styleUrls: ['./organizer.component.css']
})
export class OrganizerComponent {
  teams:Team[]=[]
  players:Player[]=[];
}
