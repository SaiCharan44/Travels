package travel;

import java.util.ArrayList;

public class Travel {

    public boolean isCarDriver(Driver driver)
    {
        return driver.getCategory().equalsIgnoreCase("Car");
    }

    public Driver retrivebyDriverId( ArrayList<Driver> drivers,int id)
    {
        for(Driver d : drivers)
        {
            if(d.getId()==id)
            {
                return d;
            }
        }
        return new Driver();
    }

    public int retriveCountOfDriver( ArrayList<Driver> drivers,String category)
    {
        int count=0;
        for(Driver d:drivers)
        {
            if(d.getCategory().equalsIgnoreCase(category))
            {
                count++;
            }
        }
        return count;
    }

    public ArrayList<Driver> retriveDriver( ArrayList<Driver> drivers,String category)
    {
        ArrayList<Driver> driverArrayList=new ArrayList<>();
        for(Driver d:drivers)
        {
            if(d.getCategory().equalsIgnoreCase(category))
            {
                driverArrayList.add(d);
            }
        }
        return driverArrayList;
    }

    public Driver retriveMaximumDistanceTravelledDriver( ArrayList<Driver> drivers)
    {
        double max=0;
        Driver driverWithMaxDistance=new Driver();
        for(Driver d:drivers)
        {
            if(max<d.getDistanceTravelled())
            {
                driverWithMaxDistance=d;
                max=d.getDistanceTravelled();
            }
        }
        return driverWithMaxDistance;
    }

}
