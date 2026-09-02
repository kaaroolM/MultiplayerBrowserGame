const canvas = document.getElementById("game");

export class Goal {
    constructor() {
        this.x = 100;
        this.y = 100;
        this.size = 20
    }

    relocate(canvas) {
        this.x = Math.floor(Math.random() * (canvas.width - this.size));
        this.y = Math.floor(Math.random() * (canvas.height - this.size));
    }
}