public class Ellipse extends Shape {
    private Point center;
    private float bx;
    private float by;

    public Ellipse(Point center, float bx, float by, Style style){
        super(style);
        this.center = new Point(center);
        this.bx = bx;
        this.by = by;
    }
    @Override
    public String toSvg(){
        return "<ellipse cx=\"" + center.getX() + "\" cy=\"" + center.getY() +
                "\" bx=\"" + bx + "\" by\"" + by +
                "\"" + style.toSvg() + " />";
    }
    @Override
    public BoundingBox boundingBox(){
        return new BoundingBox(
                center.getX() - bx,
                center.getY() - by,
                2 * bx,
                2 * by
        );
    }
}
