import { Vector2 } from "./vector2.js";

const canvas = document.getElementById("game");

export class Bullet {
    constructor(position, direction, speed, playerID) {
        this.position = position;
        this.direction = direction;
        this.speed = speed;
        this.size = 9;
        this.active = true;
        this.owner = playerID;
    }

    isWithinBounds(rect){
        if (this.position.x >= rect.right || this.position.x <= 0
            || this.position.y <= 0 || this.position.y >= rect.bottom){
            return false;
        }
        return true;
    }

    setPosition(position){
        this.position = position;
    }

    setDirection(direction){
        this.direction = direction;
    }

    setOwner(playerID){
        this.owner = playerID;
    }

    toggleActive(state){
        this.active = state;
    }
}