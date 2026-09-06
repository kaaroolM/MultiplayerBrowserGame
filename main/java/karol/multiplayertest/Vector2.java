package karol.multiplayertest;

public class Vector2 {

    public double x;
    public double y;

    //Jackson needs a default constructor when adding multiple constructors
    public Vector2() {
    }

    public Vector2(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Vector2(Vector2 vector2){
        this.x = vector2.x;
        this.y = vector2.y;
    }

    public Vector2 normalise(){
        if (this.x == 0) return new Vector2(0,1);
        if (this.y == 0) return new Vector2(1,0);

        double length = Math.sqrt(Math.pow(x,2) + Math.pow(y,2));

        return new Vector2(x/length, y/length);

    }

}
