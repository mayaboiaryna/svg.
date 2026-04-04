import java.io.FileWriter;
import java.io.IOException;

public class SvgScene {
    private Shape[] shapes = new Shape[3];
    private int index = 0;

    public void addShape(Shape shape) {
        shapes[index] = shape;
        index = (index + 1) % 3;
    }
    public String toSvg() {
        String result = "";
        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i] != null) {
                result += shapes[i].toSvg();
            }
        }
        return result;
    }
    public void save(String path) {
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = Float.MIN_VALUE;
        float maxY = Float.MIN_VALUE;

        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i] != null) {
                BoundingBox b = shapes[i].boundingBox();

                if (b.x() < minX) minX = b.x();
                if (b.y() < minY) minY = b.y();
                if (b.x() + b.width() > maxX) maxX = b.x() + b.width();
                if (b.y() + b.height() > maxY) maxY = b.y() + b.height();
            }
        }

        float width = maxX - minX;
        float height = maxY - minY;

        try {
            FileWriter writer = new FileWriter(path);

            writer.write("<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"" + width +
                    "\" height=\"" + height + "\" viewBox=\"" + minX + " " + minY + " " +
                    width + " " + height + "\">\n");

            writer.write(toSvg());
            writer.write("</svg>");

            writer.close();
        } catch (IOException e) {
            System.out.println("Blad zapisu");
        }
    }
}
