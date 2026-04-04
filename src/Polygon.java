public class Polygon extends Shape {
    private Point[] points;

    public Polygon(Point[] points, Style style){
        super(style);
        this.points = new Point[points.length];
        for(int i = 0; i < points.length; i++){
            this.points[i] = new Point(points[i]);
        }
    }
    public Polygon(Point[] points){
        this(points, new Style("none", "black", 1.0));
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < points.length; i++) {
            result += points[i];
            if (i < points.length - 1) {
                result += " ";
            }
        }
        return result;
    }
    public String toSvg() {
        String result = "<polygon points=\"";

        for (int i = 0; i < points.length; i++) {
            result += points[i].getX() + "," + points[i].getY();
            if (i < points.length - 1) {
                result += " ";
            }
        }

        result += "\" " + style.toSvg() + " />";
        return result;
    }
    public static Polygon square(Segment segment, Style style){
        Segment s = segment.perpendicular();

        Point a = segment.getP1();
        Point b = s.getP1();
        Point c = segment.getP2();
        Point d = s.getP2();

        return new Polygon(new Point[]{a, b, c, d}, style);
    }
    public BoundingBox boundingBox() {
        float minX = points[0].getX();
        float minY = points[0].getY();
        float maxX = points[0].getX();
        float maxY = points[0].getY();

        for (int i = 1; i < points.length; i++) {
            if (points[i].getX() < minX) minX = points[i].getX();
            if (points[i].getY() < minY) minY = points[i].getY();
            if (points[i].getX() > maxX) maxX = points[i].getX();
            if (points[i].getY() > maxY) maxY = points[i].getY();
        }

        return new BoundingBox(minX, minY, maxX - minX, maxY - minY);
    }
}
