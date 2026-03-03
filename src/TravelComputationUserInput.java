import java.util.Scanner;

public class TravelComputationUserInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;

        System.out.print("Enter traveller name: ");
        name = input.nextLine();
        System.out.print("Enter fromCity: ");
        fromCity = input.nextLine();
        System.out.print("Enter viaCity: ");
        viaCity = input.nextLine();
        System.out.print("Enter toCity: ");
        toCity = input.nextLine();

        double distanceFromToVia, distanceViaToFinalCity;
        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " (in miles): ");
        distanceFromToVia = input.nextDouble();
        System.out.print("Enter distance from " + viaCity + " to " + toCity + " (in miles): ");
        distanceViaToFinalCity = input.nextDouble();

        int timeFromHours, timeFromMins, timeViaHours, timeViaMins;

        System.out.print("Enter time from " + fromCity + " to " + viaCity + " (hours): ");
        timeFromHours = input.nextInt();
        System.out.print("Enter time from " + fromCity + " to " + viaCity + " (minutes): ");
        timeFromMins = input.nextInt();

        System.out.print("Enter time from " + viaCity + " to " + toCity + " (hours): ");
        timeViaHours = input.nextInt();
        System.out.print("Enter time from " + viaCity + " to " + toCity + " (minutes): ");
        timeViaMins = input.nextInt();

        int timeFromToVia = timeFromHours * 60 + timeFromMins;
        int timeViaToFinalCity = timeViaHours * 60 + timeViaMins;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println(
                "The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity + " via " + viaCity +
                        " is " + totalDistance + " miles and the Total Time taken is " + totalTime + " minutes"
        );

        input.close();
    }
}