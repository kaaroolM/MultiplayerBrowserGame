const socket = new WebSocket("ws://localhost:8080/game");

socket.addEventListener("open", () => {
    onServerConnect();
});

socket.addEventListener("message", (event) => {
    //messages come in form of MessageData and MessageType
    const message = JSON.parse(event.data);

    processServerMessage(message);

});



let gameState = " ";
let playerID = " ";

function processServerMessage(message){
    const data = message.messageData;
    const type = message.messageType;
    if (type === "CONNECTED"){
        console.log(type + ": " + data);
        playerID = data;
    }
    else if (type === "GAMESTATE"){

        /*
        for (const player of data.players){

            console.log(player.playerID + ": (" + player.position.x + ", " + player.position.y + ") speed: " +
            player.speed);
        }
        */
        gameState = data;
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
    console.log(gameState);

    let player = gameState.players.find(p => p.playerID === playerID);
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

function draw() {
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    if (gameState === " ") return;
    if (!connected) return;

    ctx.fillStyle = "red";

    for (const b of gameState.bullets){
        ctx.fillRect(
             b.position.x,
             b.position.y,
             b.size,
             b.size
             );
    }

   ctx.fillStyle = "green";
   for (const p of gameState.players){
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