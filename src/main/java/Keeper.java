import lombok.Getter;
import lombok.Setter;

import java.awt.*;
@Setter
@Getter

public class Keeper extends ParkObject {
    private String phoneNum;

    public Keeper(int id, String name,String phoneNum) {
        super(id,name);
        this.phoneNum = phoneNum;
    }

    @Override
    public void draw(Graphics g) {
        Point p = getLocation();
        if(p == null){
            return;
        }
        int r = 2;
        int x = p.x-r;
        int y = p.y-r;


        g.setColor(Color.BLUE);
        g.fillOval(x, y, r*2, r*2);

        String text = getName() + '(' + phoneNum + ')';
        g.drawString(text, x+3, y+3);
    }

}
