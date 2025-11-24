import lombok.Getter;
import lombok.Setter;

import java.awt.*;

@Setter
@Getter

public abstract class ParkObject {
    private int id;
    private String name;
    private Point location;

    public ParkObject(int id, String name) {
        this.id = id;
        this.name = name;
        this.location = null;
    }

    public abstract void draw(Graphics g);

    public void updateLocation(){
    try{
        Point newLocation = LocationSystem.getCoords(id);
        System.out.println("new location: " + newLocation);
        if(newLocation !=null){
            this.location= newLocation;
        }
    }catch (Exception e){
        System.out.println("Error updating location for " + getName() + ":" + e.getMessage());
    }
    };

}
