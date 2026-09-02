import { Vector2 } from "./vector2.js";
import { Bullet } from "./bullet.js";

const canvas = document.getElementById("game");

export class BulletPool {
    constructor() {
        this.activeBullets = [];
        this.availableBullets = [];
    }

    requestBullet(position, direction, playerID){
       if (this.availableBullets.length > 0) {
           const bullet = this.availableBullets.pop();
           bullet.toggleActive(true);
           this.activeBullets.push(bullet);

           bullet.setPosition(position);
           bullet.setDirection(direction);

           return bullet;
       }

       const bullet = new Bullet(position, direction, 550, playerID);
       this.activeBullets.push(bullet);
       return bullet;
    }

    deactivateBullet(bullet){
        bullet.toggleActive(false);
        this.activeBullets.splice(this.activeBullets.indexOf(bullet),1);
        this.availableBullets.push(bullet);
    }

}