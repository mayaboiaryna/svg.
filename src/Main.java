//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(3.0f, 9.0f);
        Point p2 = new Point(10.0f, 12.0f);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p1.toSvg());

        Point p3 = p2.translated(8.0f, 9.0f);
        System.out.println(p3);

        Segment s1 = new Segment(new Point(2.0f, 3.5f), new Point(11.0f, 40.0f));
        Segment s2 = new Segment(new Point(20.f, 25.0f), new Point(29.0f, 50.9f));
        Segment s3 = new Segment(new Point(16.f, 25.0f), new Point(49.0f, 37.0f));

        System.out.println(s1.length());

        Segment[] segment = {s1, s2, s3};

        Segment longest = Segment.longestSegment(segment);
        System.out.println(longest);
        System.out.println(longest.length());

        Style style1 = new Style("none", "black", 1.0);
        Style style2 = new Style("yellow", "blue", 2.0);

        Polygon polygon = new Polygon(new Point[]{
                new Point(10, 10),
                new Point(100, 10),
                new Point(100, 100),
                new Point(10, 100)
        }, style1);

        Ellipse ellipse = new Ellipse(new Point(200, 200), 50, 30, style2);

        SvgScene scene = new SvgScene();
        scene.addShape(polygon);
        scene.addShape(ellipse);
        scene.addShape(Polygon.square(s1, new Style("green", "red", 2.0)));

        System.out.println(polygon.toSvg());
        System.out.println(ellipse.toSvg());
        System.out.println(scene.toSvg());

        scene.save("scene.svg");
    }
}