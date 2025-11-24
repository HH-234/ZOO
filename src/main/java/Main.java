import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Keeper geoff = new Keeper(80,"Geoff", "4392");
        Lion simba = new Lion(30,"Simba", 7);
        Drone monitor1 = new Drone(124,"Monitor1",128);

        List<ParkObject> objects= new ArrayList<>();
        objects.add(simba);
        objects.add(geoff);
        objects.add(monitor1);

        Frame frame = new Frame("Lion tracking");
        frame.setSize(600,600);

        ParkCanvas canvas = new ParkCanvas(objects);

        frame.add(canvas);
        frame.setVisible(true);

        Thread loop = new Thread(() -> {
            while (true) {
                for (ParkObject obj : objects){
                    obj.updateLocation();
                }

                CheckAlert(objects);
                canvas.repaint();

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });

        loop.start();

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
                System.exit(0);
            }
        });
    }

    private static String formatPoint(Point p) {
        if(p == null){
            return "Location unknown";
        }
        return "(" + p.x + "," + p.y + ")";
    }

    private static void CheckAlert(List<ParkObject> objects){
        List<Lion> lions = new ArrayList<>();
        List<Drone> drones = new ArrayList<>();
        List<Keeper> keepers = new ArrayList<>();

        for (ParkObject obj: objects){
            if (obj instanceof Lion){
                lions.add((Lion) obj);
            }if (obj instanceof Drone){
                drones.add((Drone) obj);
            }if (obj instanceof Keeper){
                keepers.add((Keeper) obj);
            }
        };
        for (Lion lion : lions) {
            Point lionLoc = lion.getLocation();
            if (lionLoc == null) continue;     // 位置未知就先跳过

            for (Keeper keeper : keepers) {
                Point keeperLoc = keeper.getLocation();
                if (keeperLoc == null) continue;

                double dx = lionLoc.x - keeperLoc.x;
                double dy = lionLoc.y - keeperLoc.y;
                double distance = Math.hypot(dx, dy);  // 勾股定理

                if (distance < 60) {
                    // ====== 这里调用 AlertSystem ======
                    // 打电话给看守
                    AlertSystem.alertAKeeper(keeper.getPhoneNum());

                    // 通知所有无人机（例子：一并通知）
                    for (Drone d : drones) {
                        AlertSystem.alertADrone(d.getRadioFreq());
                    }
                }
            }
        }
    }
}
