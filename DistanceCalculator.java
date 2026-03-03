/**
 * DistanceCalculator
 * This program calculates total travel distance
 */

import java.util.Scanner;

public class DistanceCalculator {

    public static void main(String[] args) {

        // Creating Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Variables
        double distanceFromToVia;
        double distanceViaToFinalCity;
        double totalDistance;

        // Taking user input
        System.out.println("Enter distance from City A to City B:");
        distanceFromToVia = input.nextDouble();

        System.out.println("Enter distance from City B to City C:");
        distanceViaToFinalCity = input.nextDouble();

        // Arithmetic calculation
        totalDistance = distanceFromToVia + distanceViaToFinalCity;

        // Display result
        System.out.println("Total Distance Travelled = " + totalDistance);

    }
}