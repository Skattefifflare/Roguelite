package utils;


public record Vector2D(double x, double y) {
    public Vector2D(double x, double y){
        this.x = x;
        this.y = y;
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(x + other.x, y + other.y);
    }
    public Vector2D subtract(Vector2D other) {
        return new Vector2D(x - other.x, y - other.y);
    }
    public Vector2D multiplied(double scalar) {
        return new Vector2D(x * scalar, y * scalar);
    }
    public Vector2D multiplied(Vector2D other) {
        return new Vector2D(x * other.x, y * other.y);
    }
    public Vector2D normalized(){
        double length = Math.sqrt(x * x + y * y);

        if (length != 0) {
            return new Vector2D(x/length, y/length);
        }
        return this; // will be 0,0 if length is 0
    }
    
    public double getLength(){
        return Math.sqrt(x * x + y * y);
    }

    public static Vector2D zero() {return new Vector2D(0,0);}
    public static Vector2D one() {return new Vector2D(1,1);}
}
