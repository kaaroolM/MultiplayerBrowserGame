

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
        //nServerConnect();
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
                    console.log("ID:", player.getPlayerID());
                    console.log("Has ID:", players.has(player.getPlayerID()));
                    console.log("Map size:", players.size);
                    console.log("Map entries:", [...players.entries()]);
                    continue;
            }
            const player = players.get(p.playerID);
            player.setPosition(p.position.x, p.position.y);
            player.setHealth(p.health);
        }
    }
}

function onServerConnect(){
    connected = true;
    console.log("Connected to server!");
    //socket.send("MOVE");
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

    //console.log("active bullets: " + bulletPool.activeBullets.length + ",  deactivated Bullets: " + bulletPool.availableBullets.length );

    wasdKeys[0] = keys["w"];
    wasdKeys[1] = keys["a"];
    wasdKeys[2] = keys["s"];
    wasdKeys[3] = keys["d"];
    wasdKeys[4] = keys[" "];

    //console.log("--------------------------------");
    //console.log(gameState);

    //gameState.players.find(p => p.playerID === playerID);
    let player = players.get(playerID);
    //console.log(JSON.stringify(players) + " player map. ");
    //console.log("ID:", player.getPlayerID());
    //console.log("Has ID:", players.has(player.getPlayerID()));
    console.log("Map size:", players.size);
    console.log("Map entries:", [...players.entries()]);
    if (player == null) {
           // console.log("Player is null??? wtf");
        }


    if (player == null) return;

    let position = player.position;

    console.log("Sending JSON message ")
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

   for (const p of players.values()) {
        if (p.health <= 0) continue;
        ctx.fillStyle = "black";
        ctx.fillRect(
            p.position.x,
            p.position.y,
            p.size,
            p.size
        );

        ctx.fillStyle = "green";

        if (p.health <= 0) continue;
        healthRatio = p.health / 100;
        ctx.fillRect(
            p.position.x + (p.size / 2) - (healthBarWidth / 2),
            p.position.y + p.size + 20,
            healthBarWidth * healthRatio,
            healthBarLength
        );
        ctx.fillStyle = "red";
        ctx.fillRect(
                    p.position.x + (p.size / 2) - (healthBarWidth / 2) + healthBarWidth * healthRatio,
                    p.position.y + p.size + 20,
                    healthBarWidth * (1 - healthRatio),
                    healthBarLength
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