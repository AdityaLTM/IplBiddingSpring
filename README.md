https://sonar.server.examly.io/dashboard?id=iamneo-production-2_dfeefadfdcbfffa346133715cedcbfacdbcone&codeScope=overall

Controller---------------------FOLDER

PlayerController.java--------------------------------------------------------


TeamController.java----------------------------------------------------



TestController.java-------------------------------------------------------------------



entity------------------------------------------------FOLDER

Player.java---------------------------------------------------------

Team.java------------------------------------------------------------------

repository--------------------------------------------------------FOLDER

PlayerRepo.java-----------------------------------------------------------------------------

package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.entity.Player;

@Repository
public interface PlayerRepo extends JpaRepository<Player,Long> {

}

TeamRepo.java-------------------------------------------------------------------------



service--------------------------------------FOLDER---------------

PlayerService.java------------------------------------------



TeamService.java-------------------------------------------------------



-----------------------------------serviceImpl-----------------------SUB - FOLDER-------------------INSIDE SERVICE FOLDER--------------

PlayerServiceImpl.java--------------------------------------------------------



TeamServiceImpl.java----------------------------------------------------------------------





