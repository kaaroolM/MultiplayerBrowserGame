export class Player {
    #dmgCooldown = 0.05;
    #dmgTimer = 0.05;
    #canDamage = true;
    #colour = "green";
    #colourDefault = "green";

    constructor(playerID, position) {
        this.playerID = playerID;
        this.position = position;
        this.speed = 450;
        this.size = 25;
        this.health = 100;

    }

    getColour(){
        return this.colour;
    }

    setColour(colour){
        this.colour = colour;
        this.colourDefault = colour;
    }


    #damageFlash(){
        this.colour = "orange";
        setTimeout(() => {this.colour = this.colourDefault}, 60);
    }

}