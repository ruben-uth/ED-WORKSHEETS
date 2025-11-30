package Tests.FichaOito;

import Classes.FichaOito.*;

/**
 *
 * @author ruben
 */
public class SearchTest {

    public static void main(String[] args) {
        Carro[] cars = new Carro[5];

        cars[0] = new Carro("11-AA-11", "BMW", "M3");
        cars[1] = new Carro("55-EE-55", "Honda", "Civic");
        cars[2] = new Carro("22-BB-22", "AUDI", "A4");
        cars[3] = new Carro("44-DD-44", "VW", "Polo");
        cars[4] = new Carro("33-CC-33", "Mercedes", "C63");

        System.out.println("Original array: ");
        for (Carro c : cars) {
            System.out.println(c);
        }

        //------------- SORT BY PLATE
        SortingAndSearching.selectionSort(cars);

        System.out.println("Sorted Array (by plate): ");
        for (Carro c : cars) {
            System.out.println(c);
        }

        Carro target = new Carro("33-CC-33", "Mercerdes", "C63");

        int min = 0;
        int max = cars.length - 1;

        System.out.println("Linear Search: ");
        boolean foundLinear = SortingAndSearching.linearSearch(cars, min, max, target);
        System.out.println("Was it found (LINEAR)? " + foundLinear);

        System.out.println("Binary Search: ");
        boolean foundBinary = SortingAndSearching.binarySearch(cars, min, max, target);
        System.out.println("Was it found (BINARY)? " + foundBinary);

        // TRYING TO SEARCH A NON EXISTENT CAR
        Carro nonExitent = new Carro("99-ZZ-99", "Fake", "Car");

        System.out.println("Searching the non existent car");
        System.out.println("Linear Search -> "
                + SortingAndSearching.linearSearch(cars, min, max, nonExitent));

        System.out.println("Binary Search -> "
                + SortingAndSearching.binarySearch(cars, min, max, nonExitent));

    }

}
