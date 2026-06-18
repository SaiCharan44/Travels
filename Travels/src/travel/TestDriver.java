package travel;

import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestDriver {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        ArrayList<Driver> drivers=new ArrayList<>();
        int numberOfDrivers= scanner.nextInt();
        for(int i=0;i<numberOfDrivers;i++)
        {
            drivers.add(new Driver(scanner.nextInt(),scanner.next(),scanner.next(),scanner.nextDouble()));
        }
        Travel travel=new Travel();

        System.out.println("Enter the ID to check whether car or not and to get Details ");
        int carIdOrNot= scanner.nextInt();

        if(carIdOrNot>=numberOfDrivers)
        {
            System.out.println("ID doesn't Exists");
        }
        System.out.println(travel.isCarDriver(travel.retrivebyDriverId(drivers,carIdOrNot)));

        System.out.println(travel.retrivebyDriverId(drivers,carIdOrNot));

        System.out.println("Enter Category to get count and list of drivers of that category ");
        String driverCategory= scanner.next();

        System.out.println("Count : "+travel.retriveCountOfDriver(drivers,driverCategory));

        System.out.println(travel.retriveDriver(drivers,driverCategory));

        System.out.println("Maximum Distance travelled :"+travel.retriveMaximumDistanceTravelledDriver(drivers));

    }
}