public class Point {
    private float x;
    private float y;

    public Point(){
        this.x = 0;
        this.y = 0;
    }
    public Point(float x, float y){
        this.x = x;
        this.y = y;
    }
    public Point(Point other) {
        this.x = other.x;
        this.y = other.y;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public String toString(){
        return "(" + x + ", " + y + ")";
    }
    public String toSvg(){
        return "<circle r=\"5\" cx=\""+ x +"\" cy=\""+ y +"\" fill=\"red\" />";
    }
    public void translate(float dx, float dy){
        this.x = this.x + dx;
        this.y = this.y + dy;
    }
    public Point translated(float dx, float dy){
        return new Point(this.x + dx, this.y + dy);
    }
}