//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(5.0f, 8.0f);
        Point p2 = new Point(9.0f, 12.0f);
        System.out.println(p1);
        System.out.println(p2);

        System.out.println(p1.toSvg());

        Point p3 = p2.translated(6.0f, 9.0f);
        System.out.println(p3);

        Segment s1 = new Segment(new Point(2.0f, 3.5f), new Point(11.0f, 20.0f));
        System.out.println(s1.length());

        Segment s2 = new Segment(new Point(20.f, 25.0f), new Point(55.0f, 27.9f));
        Segment s3 = new Segment(new Point(16.f, 25.0f), new Point(51.0f, 37.9f));

        Segment[] segment = {s1, s2, s3};

        Segment longest = Segment.longestSegment(segment);
        System.out.println(longest);
        System.out.println(longest.length());
    }
}