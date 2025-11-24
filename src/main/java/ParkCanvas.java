import java.awt.*;
import java.util.List;

public class ParkCanvas extends Canvas {
    private List<ParkObject> parkObjects;

    public ParkCanvas(List<ParkObject> parkObjects) {
        this.parkObjects = parkObjects;
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        if (parkObjects.isEmpty()) {
            return;
        }

        for (ParkObject parkObject : parkObjects) {
            if (parkObject != null) {
                parkObject.draw(g);
            }

        }
    }
}
