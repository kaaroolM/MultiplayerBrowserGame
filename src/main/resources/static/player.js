import { Vector2 } from "./vector2.js";
export class Player {
    #colour = "#FFFFFF"
    #colourDefault = "#FFFFFF";

    constructor(playerID, position) {
        this.playerID = playerID;
        this.position = position;
        this.size = 25;
        this.health = 100;
        this.maxHealth = 100;
        this.lookDirection = new Vector2(1,1);
    }

    getColour(){
        return this.#colour;
    }

    getPlayerID(){
        return this.playerID;
    }

    setPosition(x, y){
        this.position.x = x;
        this.position.y = y;
    }

    setHealth(health){
        if (this.health > health) this.#damageFlash();
        this.health = health;
    }

    setMaxHealth(maxHealth){
        this.maxHealth = maxHealth;
    }

    setSize(size){
        this.size = size;
    }

    setLookDirection(lookDirection){
        this.lookDirection = lookDirection;
    }

    #damageFlash(){
        this.#colour = "#ff0000";
        setTimeout(() => {this.#colour = this.#colourDefault}, 60);
    }

}
