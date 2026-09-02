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

    collisionCheck(x,y,size){
        return (
                x < this.position.x + this.size &&
                x + size > this.position.x &&
                y < this.position.y + this.size &&
                y + size > this.position.y
        );
    }

    getColour(){
        return this.colour;
    }

    setColour(colour){
        this.colour = colour;
        this.colourDefault = colour;
    }

    damage(dmg,deltaTime){
        if (!this.#canDamage){
            this.#dmgTimer -= deltaTime;
            if (this.#dmgTimer <= 0){
                this.#canDamage = true;
                this.#dmgTimer = this.#dmgCooldown;
            }
            return;
        }
        this.health -= dmg;
        if (this.health <= 0) this.size = 1;
        this.#damageFlash();
        console.log("player " + this.playerID + " health: " + this.health);
        this.#canDamage = false;
    }

    #damageFlash(){
        this.colour = "red";
        setTimeout(() => {this.colour = this.colourDefault}, 60);
    }

}