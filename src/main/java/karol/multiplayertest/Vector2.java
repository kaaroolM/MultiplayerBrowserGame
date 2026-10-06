package karol.multiplayertest;

import com.fasterxml.jackson.annotation.JsonIgnore;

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

    public Vector2 subtract(Vector2 toSubtract){
        return new Vector2(
                    x- toSubtract.x,
                    y- toSubtract.y
        );
    }

    public Vector2 add(Vector2 toAdd){
        return new Vector2(
                x + toAdd.x,
                y + toAdd.y
        );
    }

    public void multiply(double multiplier){
        x *= multiplier;
        y *= multiplier;
    }
    @JsonIgnore
    public double getXAngle(){
        return Math.atan(y/x);
    }

    public Vector2 rotateClockwise90(){
        return new Vector2(y,-x);
    }
    public Vector2 rotateAntiClockwise90(){
        return new Vector2(-y,x);
    }

    @JsonIgnore
    public double getLength(){
        if (this.x == 0 || this.y == 0) return 0;

        return Math.sqrt(Math.pow( Math.abs(x),2) + Math.pow( Math.abs(y),2));
    }

    public Vector2 copy(){
        return new Vector2(this);
    }

    public void clampMagnitude(double maxMagnitude) {
        double currentMagnitude = getLength();

        if (currentMagnitude > maxMagnitude) {
            multiply(maxMagnitude / currentMagnitude);
        }
    }

    public void setMagnitude(double magnitude){
        if (getLength() == 0) return;

        multiply(magnitude / getLength());
    }

}
