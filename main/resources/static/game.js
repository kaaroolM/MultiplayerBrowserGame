const socket = new WebSocket("ws://localhost:8080/game");

socket.addEventListener("open", () => {
    onServerConnect();
});

socket.addEventListener("message", (event) => {
    //messages come in form of MessageData and MessageType
    const message = JSON.parse(event.data);

    processServerMessage(message);
    console.log(message.messageType + ": " + message.messageData);
});

let ownPlayer = null;

function processServerMessage(message){
    const data = message.messageData;
    const type = message.messageType;
    if (type === "CONNECTED"){
        const player = new Player(data, new Vector2(777,777));
        player.setColour("purple");
        players.push(player)
        ownPlayer = player;
    }
}

function onServerConnect(){
    console.log("Connected to server!");
    //socket.send("MOVE");
}


import { Bullet } from "./bullet.js";
import { Vector2 } from "./vector2.js";
import { BulletPool } from "./bulletPool.js";
import { Player } from "./player.js";

const canvas = document.getElementById("game");
const ctx = canvas.getContext("2d");

let mouseX = 0;
let mouseY = 0;

canvas.addEventListener("mousemove", (event) => {coordinate(event)});

let player1 = new Player(1, new Vector2(500,250));
player1.setColour("green");
let player2 = new Player(2, new Vector2(400,250));
player2.setColour("blue");

const players = [];
players.push(player2);
players.push(player1);
let keys = {};
const bulletPool = new BulletPool();

document.addEventListener("keydown", function(event) {
    keys[event.key.toLowerCase()] = true;
});

document.addEventListener("keyup", function(event) {
    keys[event.key.toLowerCase()] = false;
});

let cooldown = 0.15;
let canShoot = true;
function update(deltaTime) {
    if (ownPlayer == null) return;
    cooldown -= deltaTime;
    if (cooldown <= 0){
        canShoot = true;
        cooldown = 0.15;
    }
    //console.log("active bullets: " + bulletPool.activeBullets.length + ",  deactivated Bullets: " + bulletPool.availableBullets.length );
    for (let i = 0; i < bulletPool.activeBullets.length; i++){
        const b = bulletPool.activeBullets[i];

        b.move(deltaTime)
        if (!b.isWithinBounds(canvas.getBoundingClientRect())) {
            bulletPool.deactivateBullet(b);
            continue;
        }

        for (let j = 0; j < players.length; j++){

            const p = players[j];
            if ( b.owner != p.playerID && p.collisionCheck(b.position.x, b.position.y, b.size) ) p.damage(10,deltaTime);
        }
    }

    if (keys["w"]) {
        ownPlayer.position.y -= ownPlayer.speed * deltaTime;
    }
    if (keys["s"]) {
        ownPlayer.position.y += ownPlayer.speed * deltaTime;
    }
    if (keys["a"]) {
        ownPlayer.position.x -= ownPlayer.speed * deltaTime;
    }
    if (keys["d"]) {
        ownPlayer.position.x += ownPlayer.speed * deltaTime;
    }

    if (keys["i"]) {
        player2.position.y -= player2.speed * deltaTime;
    }
    if (keys["k"]) {
        player2.position.y += player2.speed * deltaTime;
    }
    if (keys["j"]) {
         player2.position.x -= player2.speed * deltaTime;
    }
    if (keys["l"]) {
        player2.position.x += player2.speed * deltaTime;
    }

    if (canShoot && keys[" "]){
        canShoot = false;
        bulletPool.requestBullet(new Vector2(ownPlayer.position.x ,ownPlayer.position.y ), new Vector2(mouseX - ownPlayer.position.x,mouseY - ownPlayer.position.y),
                                    ownPlayer.playerID );

    }
    ownPlayer.x = Math.max(0, Math.min(canvas.width - ownPlayer.size, ownPlayer.x));
    ownPlayer.y = Math.max(0, Math.min(canvas.height - ownPlayer.size, ownPlayer.y));

}

function coordinate(event) {
    const rect = canvas.getBoundingClientRect();

    mouseX = (event.clientX - rect.left) * (canvas.width / rect.width);
    mouseY = (event.clientY - rect.top) * (canvas.height / rect.height);
}

function draw() {
    ctx.clearRect(0, 0, canvas.width, canvas.height);

    ctx.fillStyle = "red";
    for (let i = 0; i < bulletPool.activeBullets.length; i++){
        const b = bulletPool.activeBullets[i];
        ctx.fillRect(
             b.position.x,
             b.position.y,
             b.size,
             b.size
             );
    }

    for (let i = 0; i < players.length; i++){
        const p = players[i];
        ctx.fillStyle = p.getColour();
        ctx.fillRect(
            p.position.x,
            p.position.y,
            p.size,
            p.size
        );
    }


}

let lastTime = 0;
function gameLoop(currentTime) {
    const deltaTime = (currentTime - lastTime) / 1000;
    lastTime = currentTime;
    update(deltaTime);
    draw();

    requestAnimationFrame(gameLoop);
}


requestAnimationFrame(gameLoop);