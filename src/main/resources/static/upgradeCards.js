
import { Message } from "./message.js";

const overlay = document.getElementById("upgrade-overlay");


export function showUpgradeCards(upgrades, socket) {
    overlay.replaceChildren();
    overlay.style.display = "flex";
    upgrades.forEach((upgrade, index) => {
        const card = document.createElement("div");
        card.className = "upgrade-card";

        card.style.setProperty("--delay", `${index * 120}ms`);

        const icon = document.createElement("img");
        icon.className = "upgrade-icon";
        icon.src = upgrade.icon;
        icon.alt = "Upgrade icon";

        const title = document.createElement("h2");
        title.textContent = upgrade.name;

        const description = document.createElement("p");
        description.innerHTML = highlightNumbers(upgrade.description);

        card.append(icon, title, description);

        card.addEventListener("click", () => {
            console.log("Selected upgrade:", upgrade.name);

            //Send selected upgrade index to server

           let message = new Message(
               "UPGRADE_SELECTION",
               index
           );

            socket.send(JSON.stringify(message));

            closeUpgradeCards();
        });

        overlay.appendChild(card);
    });
}

export function closeUpgradeCards() {
    overlay.replaceChildren();
    overlay.style.display = "none";
}
function highlightNumbers(text) {
  // Matches integers, decimals, and optional % sign
  return text.replace(/(\d+\.?\d*%?)/g, '<span style="color: red;">$1</span>');
}