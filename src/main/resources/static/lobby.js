const code = new URLSearchParams(window.location.search).get("code");

const socket = new WebSocket(
    "ws://localhost:8080/lobby?code=" + code
);

socket.addEventListener("open", () => {
    onServerConnect();
});

socket.addEventListener("message", (event) => {
    //messages come in form of MessageData and MessageType
    const message = JSON.parse(event.data);

    processServerMessage(message);

});

let playerID = "";
let playerCount = 1;
let isOwner = false;
function processServerMessage(message){
    const data = message.messageData;
    const type = message.messageType;
    console.log("GOT MESSAGE :D ");
    if (type === "CONNECTED"){
        console.log(type + ": " + data.playerCount + " , isOwner? " + data.owner + "  |||  PlayerID: " + playerID);
        document.getElementById("playerCount").textContent = data.playerCount;  //this wont work for disconnects
        document.getElementById("playerID").textContent = data.playerID;  //this wont work for disconnects
        isOwner = data.owner;
        playerCount = data.playerCount;
        playerID = data.playerID;
        if (isOwner){
            document.querySelectorAll(".ownerOnly").forEach(e => e.style.display = "block");
            document.querySelectorAll(".playerOnly").forEach(e => e.style.display = "none");
        }
        else{
            document.querySelectorAll(".ownerOnly").forEach(e => e.style.display = "none");
            document.querySelectorAll(".playerOnly").forEach(e => e.style.display = "block");
        }


    }
    else if (type === "GAMESTATE"){
        gameState = data;
        console.log("Players: " + gameState.players.length);
        for (const p of gameState.players){
            if (!players.has(p.playerID)){

                    const player = new Player(p.playerID, new Vector2(p.position.x, p.position.y));
                    players.set(player.getPlayerID(), player);
                    player.setHealth(p.health);
                    console.log("comparing ids: " + p.playerID + " ||||||||||||||||||| " + player.getPlayerID());
                    continue;
            }
            const player = players.get(p.playerID);
            player.setPosition(p.position.x, p.position.y);
            player.setHealth(p.health);
        }
    }
    else if (type == "GAMESTART"){
        startGame();
    }
}

document.getElementById("start").addEventListener("click", () => {
        requestStartGame();
});

async function requestStartGame(){

    console.log("Starting lobby:", code);

    //NOT DONE YET brotato chip

    const response = await fetch('/start/' + code, {
        method: 'POST'
    });

    const returnedCode = await response.text();

    //window.location.href = "/game.html?code=" + returnedCode;
}

function startGame(){
    window.location.href = "/game.html?code=" + code +"&playerID=" + playerID;

}
function onServerConnect(){
    document.getElementById("lobbyCode").textContent = code;

    console.log("Connected to server lobby!");
    //socket.send("MOVE");
}
