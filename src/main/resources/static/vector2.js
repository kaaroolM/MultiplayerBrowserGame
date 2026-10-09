
export class Vector2 {
    constructor(x,y) {
        this.x = x;
        this.y = y;
    }

    normalise() {
        if (this.x == 0){
                return new Vector2(0,1)
            }
        else if (this.y == 0) return new Vector2(1,0);

        const length = Math.sqrt(this.x ** 2 + this.y ** 2);

        return new Vector2(this.x/length,this.y/length);
    }

}