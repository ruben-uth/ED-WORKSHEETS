package Tests.FichaOito;

import Classes.FichaOito.*;
import Linked.Linked;

/**
 *
 * @author ruben
 */
public class LinkedSearchTest {

    public static void main(String[] args) {
        Carro[] cars = new Carro[5];

        cars[0] = new Carro("11-AA-11", "BMW", "M3");
        cars[1] = new Carro("55-EE-55", "Honda", "Civic");
        cars[2] = new Carro("22-BB-22", "AUDI", "A4");
        cars[3] = new Carro("44-DD-44", "VW", "Polo");
        cars[4] = new Carro("33-CC-33", "Mercedes", "C63");

        SortingAndSearching.selectionSort(cars);

        // -- PASSING THE CARS ARRAY TO A LINKED LIST
        Linked<Carro> list = new Linked<>();

        for (int i = cars.length - 1; i >= 0; i--) {
            list.add(cars[i]);
        }

        System.out.println("Linked list - sorted by plate:");
        list.printList();

        //-- creating the target
        Carro target = new Carro("33-CC-33", "Merceddes", "C63");

        int min = 0;
        int max = list.size() - 1;

        // Linear search in linked list
        System.out.println("Linear search in linked list:");
        boolean foundLinear = SortingAndSearching.linearSearch(list, min, max, target);
        System.out.println("Was it found (LINEAR) -> " + foundLinear);

        // Binary search in linked list
        System.out.println("Binary search in linked list:");
        boolean foundBinary = SortingAndSearching.binarySearch(list, min, max, target);
        System.out.println("Was it found (LINEAR) -> " + foundLinear);

        // -- Checking one that does't exit
        Carro nonExistent = new Carro("99-ZZ-99", "Fake", "Car");

        System.out.println("Linear search: " + SortingAndSearching.linearSearch(list, min, max, nonExistent));

        System.out.println("Binary search: " + SortingAndSearching.binarySearch(list, min, max, nonExistent));
    }
}
