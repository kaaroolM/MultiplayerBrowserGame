import { Player } from "./player.js";
import { Vector2 } from "./vector2.js";

export class Renderer {

    constructor(ctx, canvas, playerID) {
        this.ctx = ctx;
        this.canvas = canvas;
        this.playerID = playerID;

        this.healthBarWidth = 43;
        this.healthBarLength = 6;

        this.colors = {
            background: "#080B1A",
            grid: "#151C35",
            playerOwned: "#00F5FF",
            enemyOwned: "#FF2BD6",
            health: "#39FF88",
            damage: "#ff3939",
            innerGlow: "#FFFFFF",
        };
    }

    draw(gameState, players) {
        this.drawBackground();
        this.drawGrid();

        this.drawAimHelper(players);
        this.drawPlayers(players);

        for (const bullet of gameState.bullets) {
            const color = bullet.owner === this.playerID
                ? this.colors.playerOwned
                : this.colors.enemyOwned;

            this.drawNeonBullet(bullet, color);
        }
    }

    drawBackground() {
        this.ctx.fillStyle = this.colors.background;
        this.ctx.fillRect(
            0, 0,
            this.canvas.width,
            this.canvas.height
        );
    }

    drawGrid() {
        const ctx = this.ctx;
        const spacing = 40;

        this.withContext(() => {
            ctx.strokeStyle = this.colors.grid;
            ctx.lineWidth = 1;
            ctx.beginPath();

            for (let x = 0; x <= this.canvas.width; x += spacing) {
                ctx.moveTo(x, 0);
                ctx.lineTo(x, this.canvas.height);
            }

            for (let y = 0; y <= this.canvas.height; y += spacing) {
                ctx.moveTo(0, y);
                ctx.lineTo(this.canvas.width, y);
            }

            ctx.stroke();
        });
    }

    drawAimHelper(players){
        for (const player of players.values()) {
            if (player.health <= 0) continue;
            if (player.playerID == this.playerID){
                this.drawNeonBarrel(player, "#1E284A", 2400, .6);
            }
        }
    }
    drawPlayers(players) {
        for (const player of players.values()) {
            if (player.health <= 0) continue;
            this.drawNeonBarrel(player, player.getColour(), 25, 10);

            this.drawNeonPlayer(player, player.getColour());
            this.drawHealthBar(player);
        }
    }

    drawNeonBullet(bullet, color) {
        const radius = bullet.size / 2;

        this.drawGlowCircle(
            bullet.position,
            radius,
            color,
            16
        );

        this.drawSolidCircle(
            bullet.position,
            Math.max(1, radius * 0.4),
            this.colors.innerGlow
        );
    }

    drawNeonPlayer(player, color) {
        const size = player.size;
        const x = player.position.x - size / 2;
        const y = player.position.y - size / 2;

        this.drawGlowRectangle(
            x, y, size, size,
            color, 12
        );

        this.drawOutlinedRectangle(
            x, y, size, size,
            color, color, 2, 5
        );
    }

    drawNeonBarrel(player, color, width, height) {
        const angle = Math.atan2(
            player.lookDirection.y,
            player.lookDirection.x
        );

        this.makeRotatedSquare(
            player.position,
            new Vector2(width, height),
            angle,
            color
        );
    }

    drawHealthBar(player) {
        const ctx = this.ctx;

        const ratio = Math.max(
            0,
            Math.min(1, player.health / player.maxHealth)
        );

        const x = player.position.x - this.healthBarWidth / 2;
        const y = player.position.y + player.size / 2 + 20;
        const width = this.healthBarWidth;
        const height = this.healthBarLength;

        ctx.fillStyle = "#20253A";
        ctx.fillRect(x, y, width, height);

        this.drawGlowRectangle(
            x, y, width * ratio, height,
            this.colors.health, 8
        );

        ctx.fillStyle = this.colors.damage;
        ctx.fillRect(
            x + width * ratio,
            y,
            width * (1 - ratio),
            height
        );
    }

    // Reusable neon drawing helpers

    drawGlowCircle(position, radius, color, blur) {
        this.withContext(() => {
            this.ctx.globalCompositeOperation = "lighter";
            this.ctx.shadowColor = color;
            this.ctx.shadowBlur = blur;
            this.ctx.fillStyle = color;

            this.ctx.beginPath();
            this.ctx.arc(
                position.x,
                position.y,
                radius,
                0,
                Math.PI * 2
            );
            this.ctx.fill();
        });
    }

    drawSolidCircle(position, radius, color) {
        this.withContext(() => {
            this.ctx.fillStyle = color;
            this.ctx.beginPath();
            this.ctx.arc(
                position.x,
                position.y,
                radius,
                0,
                Math.PI * 2
            );
            this.ctx.fill();
        });
    }

    drawGlowRectangle(x, y, width, height, color, blur) {
        this.withContext(() => {
            this.ctx.globalCompositeOperation = "lighter";
            this.ctx.shadowColor = color;
            this.ctx.shadowBlur = blur;
            this.ctx.fillStyle = color;
            this.ctx.fillRect(x, y, width, height);
        });
    }

    drawOutlinedRectangle(
        x, y, width, height,
        fillColor, outlineColor, lineWidth, blur
    ) {
        this.withContext(() => {
            this.ctx.fillStyle = fillColor;
            this.ctx.fillRect(x, y, width, height);

            this.ctx.strokeStyle = outlineColor;
            this.ctx.lineWidth = lineWidth;
            this.ctx.shadowColor = outlineColor;
            this.ctx.shadowBlur = blur;
            this.ctx.strokeRect(x, y, width, height);
        });
    }

    makeRotatedSquare(position, dimension, bearing, color) {
        this.withContext(() => {
            this.ctx.translate(position.x, position.y);
            this.ctx.rotate(bearing);

            this.ctx.shadowColor = color;
            this.ctx.shadowBlur = 14;
            this.ctx.fillStyle = color;

            this.ctx.fillRect(
                0,
                -dimension.y / 2,
                dimension.x,
                dimension.y
            );

            this.ctx.shadowBlur = 0;
            this.ctx.fillStyle = color

            this.ctx.fillRect(
                2,
                -dimension.y / 2 + 2,
                dimension.x - 4,
                dimension.y - 4
            );
        });
    }

    withContext(drawFunction) {
        this.ctx.save();
        drawFunction();
        this.ctx.restore();
    }
}
