import { Vector2 } from "./vector2.js";
export class Player {
    #dmgCooldown = 0.05;
    #dmgTimer = 0.05;
    #canDamage = true;
    #colour = "green";
    #colourDefault = "green";

    constructor(playerID, position) {
        this.playerID = playerID;
        this.position = position;
        this.size = 25;
        this.health = 100;
        this.lookDirection = new Vector2(1,1);
    }

    getColour(){
        return this.colour;
    }

    setColour(colour){
        this.colour = colour;
        this.colourDefault = colour;
    }

    getPlayerID(){
        return this.playerID;
    }

    setPosition(x, y){
        this.position.x = x;
        this.position.y = y;
    }

    setHealth(health){
        this.health = health;
    }

    setSize(size){
        this.size = size;
    }

    setLookDirection(lookDirection){
        this.lookDirection = lookDirection;
    }

    #damageFlash(){
        this.colour = "red";
        setTimeout(() => {this.colour = this.colourDefault}, 60);
    }

}
