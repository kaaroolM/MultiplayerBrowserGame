
import { Vector2 } from "./vector2.js";
import { Player } from "./player.js";
import { Message } from "./message.js";
import { Renderer } from "./renderer.js";
import { UpgradeInfo } from "./upgradeInfo.js";
import { showUpgradeCards, closeUpgradeCards } from "./upgradeCards.js";

const lobbyCode = new URLSearchParams(window.location.search).get("code");
const playerID = new URLSearchParams(window.location.search).get("playerID");

const socket = new WebSocket(
    `ws://${window.location.host}/game?code=${lobbyCode}&playerID=${playerID}`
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

                    const player = new Player(p.playerID, new Vector2(p.position.x, p.position.y));
                    players.set(player.getPlayerID(), player);
                    player.setHealth(p.health);
                    player.setMaxHealth(p.maxHealth);
                    player.setSize(p.size);
                    console.log("comparing ids: " + p.playerID + " ||||||||||||||||||| " + playerID);
                    continue;
            }
            const player = players.get(p.playerID);

            player.setPosition(p.position.x, p.position.y);
            player.setHealth(p.health);
            player.setMaxHealth(p.maxHealth);
            player.setSize(p.size);
            player.setLookDirection(new Vector2(p.lookDirection.x, p.lookDirection.y));
        }
    }
    else if (type === "UPGRADE_SELECTION"){
        let upgrades = [];
        for (const u of data){
            let upgrade = new UpgradeInfo(
                u.name,
                u.icon,
                u.description
            );
            console.log(u.name + ", " + u.description);
            upgrades.push(upgrade);
        }
        showUpgradeCards(upgrades, socket);
    }
    else if (type === "DISCONNECT"){
        let playerID = data;
        players.delete(playerID);
    }
}


let connected = false;
function onServerConnect(){
    connected = true;
    console.log("Connected to server!");
}


const canvas = document.getElementById("game");
const ctx = canvas.getContext("2d");
const renderer = new Renderer(ctx, canvas, playerID);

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
const inputBufferMs = 120;
const pressedUntil = {};

document.addEventListener("keydown", function(event) {
    const key = event.key.toLowerCase();
    keys[key] = true;
    pressedUntil[key] = performance.now() + inputBufferMs;
});

document.addEventListener("keyup", function(event) {
    keys[event.key.toLowerCase()] = false;
});

function update(deltaTime) {
    const now = performance.now();

    //True if currently held, or buffer not expired yet
    wasdKeys[0] = keys["w"] || now < (pressedUntil["w"] || 0);
    wasdKeys[1] = keys["a"] || now < (pressedUntil["a"] || 0);
    wasdKeys[2] = keys["s"] || now < (pressedUntil["s"] || 0);
    wasdKeys[3] = keys["d"] || now < (pressedUntil["d"] || 0);
    wasdKeys[4] = keys[" "] || now < (pressedUntil[" "] || 0);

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

let lastTime = 0;
function gameLoop(currentTime) {
    const deltaTime = (currentTime - lastTime) / 1000;
    lastTime = currentTime;

    if (gameState !== " " && connected) {
        update(deltaTime);
        renderer.draw(gameState, players);
    }

    requestAnimationFrame(gameLoop);
}

requestAnimationFrame(gameLoop);
