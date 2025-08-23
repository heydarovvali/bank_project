package equals_hashCode_example;

import java.awt.*;

public class ColorPointInherit extends Point {

    private final Color color;

    public ColorPointInherit(int x, int y, Color color) {
        super(x, y);
        this.color = color;
    }
}

