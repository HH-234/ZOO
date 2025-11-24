import java.awt.*;

public class Lion extends ParkObject {
    private int age;

    public Lion(int id, String name, int age) {
        super(id, name);
        this.age = age;
    }

    @Override
    public void draw(Graphics g) {
        Point p = getLocation();

        if (p == null) {
            return;
        }

        int r = 3;
        int x = p.x - r;
        int y = p.y - r;

        g.setColor(Color.RED);
        g.fillOval(x, y, r*2, r*2);

        String text = getName() + '(' + age + ')';
        g.drawString(text, x+5, y+5);
    }

}
