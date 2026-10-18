import { Vector2 } from "./vector2.js";

export class Renderer{

    constructor(ctx, canvas, playerID) {
            this.ctx = ctx;
            this.canvas = canvas;
            this.playerID = playerID;

            this.healthBarWidth = 43;
            this.healthBarLength = 6;
            this.healthRatio = 1;
    }

    draw(gameState, players) {

        this.ctx.clearRect(0, 0, this.canvas.width, this.canvas.height);

        for (const b of gameState.bullets) {
            if (b.owner === this.playerID){
                this.ctx.fillStyle = "blue";
            }
            else{
                this.ctx.fillStyle = "red";
            }
            this.ctx.beginPath();
            this.ctx.arc(
                b.position.x + b.size / 2,
                b.position.y + b.size / 2,
                b.size / 2,
                0,
                Math.PI * 2
            );
            this.ctx.fill();
        }
        this.drawPlayers(players);

    }

    drawPlayers(players){
      for (const p of players.values()) {

            if (p.health <= 0) continue;

            const center = p.position;

            this.ctx.fillStyle = "black";
            this.ctx.fillRect(
                p.position.x - p.size / 2,
                p.position.y - p.size / 2,
                p.size,
                p.size
            );

            const angle = Math.atan2(
                p.lookDirection.y,
                p.lookDirection.x
            );
             /*
             mouseY - center.y,
             mouseX - center.x
             */
            const barrelDimension = new Vector2(25, 10);
            this.makeRotatedSquare(
                center,
                barrelDimension,
                angle
            );

            this.ctx.fillRect(
                p.position.x - (this.healthBarWidth / 2),
                p.position.y + p.size + 20,
                this.healthBarWidth * this.healthRatio,
                this.healthBarLength
            );

            this.ctx.fillStyle = "green";

            if (p.health <= 0) continue;
            this.healthRatio = p.health / 100;
            this.ctx.fillRect(
                p.position.x - (this.healthBarWidth / 2),
                p.position.y + p.size + 20,
                this.healthBarWidth * this.healthRatio,
                this.healthBarLength
            );
            this.ctx.fillStyle = "red";
            this.ctx.fillRect(
                        p.position.x - (this.healthBarWidth / 2) + this.healthBarWidth * this.healthRatio,
                        p.position.y + p.size + 20,
                        this.healthBarWidth * (1 - this.healthRatio),
                        this.healthBarLength
                    );
        }
    }

    drawUpgrades(upgrades){


    }
    makeRotatedSquare(position, dimension, bearing) {
        this.ctx.save();

        this.ctx.translate(position.x, position.y);
        this.ctx.rotate(bearing);

        this.ctx.fillStyle = "black";

        // start slightly inside player
        this.ctx.fillRect(
            0,
            -dimension.y / 2,
            dimension.x,
            dimension.y
        );

        this.ctx.restore();
    }

}

