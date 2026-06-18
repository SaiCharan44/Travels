package travel;

public class Driver {
     private int id;
     private String name;
     private String category;
     private double distanceTravelled;

    public Driver() {
    }

    public Driver(int id, String name, String category, double distanceTravelled) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.distanceTravelled = distanceTravelled;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getDistanceTravelled() {
        return distanceTravelled;
    }

    public void setDistanceTravelled(double distanceTravelled) {
        this.distanceTravelled = distanceTravelled;
    }

    @Override
    public String toString() {
        return "Driver name is " +
                name + " Belonging to the category "+
                category+ " traveled "+
                distanceTravelled +" KM so far.";
    }
}
