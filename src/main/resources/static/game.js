

const lobbyCode = new URLSearchParams(window.location.search).get("code");
const playerID = new URLSearchParams(window.location.search).get("playerID");

const socket = new WebSocket(
    "ws://localhost:8080/game?code=" + lobbyCode +"&playerID=" + playerID
);

socket.addEventListener("open", () => {
    onServerConnect();
});

socket.addEventListener("message", (event) => {
    //messages come in form of MessageData and MessageType
    const message = JSON.parse(event.data);

    processServerMessage(message);

});

let players = new Map();
let gameState = " ";

function processServerMessage(message){
    const data = message.messageData;
    const type = message.messageType;
    if (type === "CONNECTED"){
        console.log(type + ": " + data);
    }
    else if (type === "GAMESTATE"){
        gameState = data;
        connected = true; // for now
        console.log("Players: " + gameState.players.length);
        for (const p of gameState.players){
            if (!players.has(p.playerID)){
                    //If its a new player, make a new player instance

                    //BUG: PAST SYSTEM USES SESSION ID MAP TO PLAYER, BUT NOW ITS PLAYERID TO PLAYER
                    const player = new Player(p.playerID, new Vector2(p.position.x, p.position.y));
                    players.set(player.getPlayerID(), player);
                    player.setHealth(p.health);
                    console.log("comparing ids: " + p.playerID + " ||||||||||||||||||| " + playerID);
                    continue;
            }
            const player = players.get(p.playerID);

            player.setPosition(p.position.x, p.position.y);
            player.setHealth(p.health);
            player.setLookDirection(new Vector2(p.lookDirection.x, p.lookDirection.y));
        }
    }
}

function onServerConnect(){
    connected = true;
    console.log("Connected to server!");
}


import { Bullet } from "./bullet.js";
import { Vector2 } from "./vector2.js";
import { Player } from "./player.js";
import { Message } from "./message.js";

const canvas = document.getElementById("game");
const ctx = canvas.getContext("2d");

let mouseX = 0;
let mouseY = 0;

canvas.addEventListener("mousemove", (event) => {coordinate(event)});

let keys = {};
keys["w"] = false;
keys["a"] = false;
keys["s"] = false;
keys["d"] = false;
keys[" "] = false;

const wasdKeys = [false, false, false, false, false];
let direction = new Vector2(1,3);

document.addEventListener("keydown", function(event) {
    keys[event.key.toLowerCase()] = true;
});

document.addEventListener("keyup", function(event) {
    keys[event.key.toLowerCase()] = false;
});


let connected = false;
function update(deltaTime) {
    if(!connected || gameState === " ") return;

    wasdKeys[0] = keys["w"];
    wasdKeys[1] = keys["a"];
    wasdKeys[2] = keys["s"];
    wasdKeys[3] = keys["d"];
    wasdKeys[4] = keys[" "];

    let player = players.get(playerID);

    if (player == null) return;

    let position = player.position;

    socket.send(JSON.stringify(
        new Message(
            "INPUT",
            {
                wasdKeys,
                mouseDirection: new Vector2(mouseX - position.x, mouseY - position.y).normalise()
            }
        )
    ));

}

function coordinate(event) {
    const rect = canvas.getBoundingClientRect();

    mouseX = (event.clientX - rect.left) * (canvas.width / rect.width);
    mouseY = (event.clientY - rect.top) * (canvas.height / rect.height);
}

const healthBarWidth = 43;
const healthBarLength = 6;
let healthRatio = 1;

function draw() {

    ctx.clearRect(0, 0, canvas.width, canvas.height);

    if (gameState === " ") return;
    if (!connected) return;

    ctx.fillStyle = "red";

    for (const b of gameState.bullets) {
        ctx.beginPath();
        ctx.arc(
            b.position.x + b.size / 2,
            b.position.y + b.size / 2,
            b.size / 2,
            0,
            Math.PI * 2
        );
        ctx.fill();
    }
    drawPlayers();

}

function drawPlayers(){
  for (const p of players.values()) {

        if (p.health <= 0) continue;

        const center = p.position;

        ctx.fillStyle = "black";
        ctx.fillRect(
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
        makeRotatedSquare(
            center,
            barrelDimension,
            angle
        );

        ctx.fillRect(
            p.position.x - (healthBarWidth / 2),
            p.position.y + p.size + 20,
            healthBarWidth * healthRatio,
            healthBarLength
        );

        ctx.fillStyle = "green";

        if (p.health <= 0) continue;
        healthRatio = p.health / 100;
        ctx.fillRect(
            p.position.x - (healthBarWidth / 2),
            p.position.y + p.size + 20,
            healthBarWidth * healthRatio,
            healthBarLength
        );
        ctx.fillStyle = "red";
        ctx.fillRect(
                    p.position.x - (healthBarWidth / 2) + healthBarWidth * healthRatio,
                    p.position.y + p.size + 20,
                    healthBarWidth * (1 - healthRatio),
                    healthBarLength
                );
    }
}

function makeRotatedSquare(position, dimension, bearing) {
    ctx.save();

    ctx.translate(position.x, position.y);
    ctx.rotate(bearing);

    ctx.fillStyle = "black";

    // start slightly inside player
    ctx.fillRect(
        0,
        -dimension.y / 2,
        dimension.x,
        dimension.y
    );

    ctx.restore();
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