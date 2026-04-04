public class Segment {
    private Point p1;
    private Point p2;

    public Segment(Point p1, Point p2){
        this.p1 = new Point(p1);
        this.p2 = new Point(p2);
    }

    public Point getP1() {
        return new Point(p1);
    }

    public void setP1(Point p1) {
        this.p1 = new Point(p1);
    }

    public Point getP2() {
        return new Point(p2);
    }

    public void setP2(Point p2) {
        this.p2 = new Point(p2);
    }

    public double length(){
        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
    public String toString() {
        return "Segment[" + p1 + ", " + p2 + "]";
    }

    public static Segment longestSegment(Segment[] segments){
        if(segments == null || segments.length == 0){
            return null;
        }
        Segment longest = segments[0];
        for(int i = 1; i < segments.length; i++){
            if(segments[i].length() > longest.length()){
                longest = segments[i];
            }
        }
        return longest;
    }
    public Segment perpendicular(){
        double ax = (p1.getX() + p2.getX()) / 2;
        double ay = (p1.getY() + p2.getY()) / 2;

        double dx = p2.getX() - p1.getX();
        double dy = p2.getY() - p1.getY();
        Point a = new Point((float)(ax - dy / 2), (float)(ay + dx / 2));
        Point b = new Point((float)(ax + dy / 2), (float)(ay - dx / 2));

        return new Segment(a, b);
    }
}
