import { Bullet } from "./bullet.js";
import { Vector2 } from "./vector2.js";
import { Player } from "./player.js";
import { Message } from "./message.js";
import { Renderer } from "./renderer.js";
import { showUpgradeCards, closeUpgradeCards } from "./upgradeCards.js";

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
const upgrades = [
    {
        id: "chaotic-bullets",
        name: "Chaotic Bullets",
        description: "Bullets gain unpredictable movement.",
        icon: "☄️"
    },
    {
        id: "fire-power",
        name: "Fire Power",
        description: "Increase your bullet damage by 50%.",
        icon: "🔥"
    },
    {
        id: "rapid-fire",
        name: "Rapid Fire",
        description: "Increase your firing speed.",
        icon: "⚡"
    },
    {
            id: "rapid-fire",
            name: "Rapid Fire",
            description: "Increase your firing speed.",
            icon: "⚡"
    }

];

showUpgradeCards(upgrades, socket);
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
let direction = new Vector2(1,3);

document.addEventListener("keydown", function(event) {
    keys[event.key.toLowerCase()] = true;
});

document.addEventListener("keyup", function(event) {
    keys[event.key.toLowerCase()] = false;
});

function update(deltaTime) {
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