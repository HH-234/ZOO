import lombok.Getter;
import lombok.Setter;

import java.awt.*;
@Setter
@Getter

public class Drone extends ParkObject {
    private int radioFreq;

    public Drone(int id, String name, int radioFreq) {
        super(id, name);
        this.radioFreq = radioFreq;
    }

    @Override
    public void draw(Graphics g) {
        Point p = getLocation();
        if(p == null){
            return;
        }
        int s = 3;
        int x = p.x-s/2;
        int y = p.y-s/2;


        g.setColor(Color.BLACK);
        g.fillRect(x, y, s, s);

        String text = getName() + '(' + radioFreq + ')';
        g.drawString(text, x+3, y+3);
    }
    }


