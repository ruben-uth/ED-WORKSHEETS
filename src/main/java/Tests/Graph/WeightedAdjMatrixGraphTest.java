package Tests.Graph;

import Classes.Graph.WeightedAdjMatrixGraph;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class WeightedAdjMatrixGraphTest {

    public static void main(String[] args) {
        WeightedAdjMatrixGraph<String> g = new WeightedAdjMatrixGraph<String>();

        //vertices
        g.addVertex("A");
        g.addVertex("B");
        g.addVertex("C");
        g.addVertex("D");
        g.addVertex("E");

        //edges with weights (non diretional)
        g.addEdge("A", "B", 10);
        g.addEdge("A", "C", 5);
        g.addEdge("B", "D", 3);
        g.addEdge("C", "D", 2);
        g.addEdge("D", "E", 1);

        System.out.println(g);

        System.out.println("BFS from A: ");
        Iterator<String> bfs = g.iteratorBFS("A");
        while (bfs.hasNext()) {
            System.out.print(bfs.next() + " ");
        }

        System.out.println();

        System.out.println("DFS from A: ");
        Iterator<String> dfs = g.iteratorDFS("A");
        while (dfs.hasNext()) {
            System.out.print(dfs.next() + " ");
        }
        
        System.out.println();
        
        System.out.println("SHORTEST PATH (weights) A -> E:");
        Iterator<String> sp = g.iteratorShortestPath("A", "E");
        while(sp.hasNext()){
            System.out.print(sp.next() + " ");
        }
        
        System.out.println();

        System.out.println("\n------------TEST REMOVE EDGE---------");

        // Removing one existent
        System.out.println("Removing edge A-B...");
        g.removeEdge("A", "B");
        System.out.println(g);

        // Removing another one existent
        System.out.println("removing edge C-D...");
        g.removeEdge("C", "D");
        System.out.println(g);

        // Trying to remove one that was already removed (getting the exception)
        try {
            System.out.println("Trying to remove A-B again...");
            g.removeEdge("A", "B");
        } catch (Exception e) {
            System.out.println("Excepected: " + e.getMessage());
        }

        // Trying to remove one that never existed
        try {
            System.out.println("Trying to remove A-E (doesn't exist)...");
            g.removeEdge("A", "E");
        } catch (Exception e) {
            System.out.println("Excepected: " + e.getMessage());
        }

    }

}
