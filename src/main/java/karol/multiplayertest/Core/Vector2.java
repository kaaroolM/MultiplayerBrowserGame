package karol.multiplayertest.Core;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Vector2 {

    //Currently inconsistent functions that are either mutable or immutable and return new instance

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
    public Vector2 translated(Vector2 toAdd){
        return new Vector2(
                x + toAdd.x,
                y + toAdd.y
        );
    }

    public Vector2 multiplyInPlace(double multiplier){
        x *= multiplier;
        y *= multiplier;
        return this;
    }

    /**
     * Returns a new Vector2 rotated by the given angle (in radians).
     * Positive angle = counter-clockwise.
     */
    public Vector2 rotated(double angle) {
        float cos = (float) Math.cos(angle);
        float sin = (float) Math.sin(angle);

        return new Vector2(
                x * cos - y * sin,
                x * sin + y * cos
        );
    }

    /**
     * Returns a new Vector2 = this - other
     */
    public Vector2 subtract(Vector2 other) {
        return new Vector2(this.x - other.x, this.y - other.y);
    }

    @JsonIgnore
    public double getXAngle(){
        return Math.atan(y/x);
    }

    public Vector2 rotatedClockwise90(){
        return new Vector2(y,-x);
    }
    public Vector2 rotatedAntiClockwise90(){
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

    public void clampMagnitudeInPlace(double maxMagnitude) {
        double currentMagnitude = getLength();

        if (currentMagnitude > maxMagnitude) {
            multiplyInPlace(maxMagnitude / currentMagnitude);
        }
    }

    public void setMagnitudeInPlace(double magnitude){
        if (getLength() == 0) return;

        multiplyInPlace(magnitude / getLength());
    }

}
