package practiceequals;

public class ColorPoint extends Point {

    private final String color;

    public ColorPoint(int x, int y,String color) {
        super(x, y);
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Point))
            return false;

        if(!(o instanceof ColorPoint))
            return o.equals(this);
        return super.equals(o) && ((ColorPoint)o).color == color;
    }

    public static void main(String[] args) {
        ColorPoint p1 = new ColorPoint(1,2,"Red");
        Point p2 = new Point(1,2);
        ColorPoint p3 = new ColorPoint(1,2,"Blue");

        System.out.println(p1.equals(p2));
        System.out.println(p2.equals(p3));
        System.out.println(p3.equals(p1));
    }
}
