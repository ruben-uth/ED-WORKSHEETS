package Tests.Graph;

import Classes.Graph.AdjListGraph;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class AdjListGraphTest {

    public static void main(String[] args) {
        AdjListGraph<String> g = new AdjListGraph<String>();

        //vertices
        g.addVertex("A");
        g.addVertex("B");
        g.addVertex("C");
        g.addVertex("D");
        g.addVertex("E");

        //edges (non diretional)
        g.addEdge("A", "B");
        g.addEdge("A", "C");
        g.addEdge("B", "D");
        g.addEdge("C", "D");
        g.addEdge("D", "E");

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

        System.out.println("SHORTEST PATH A -> E: ");
        Iterator<String> sp = g.iteratorShortestPath("A", "E");
        while (sp.hasNext()) {
            System.out.print(sp.next() + " ");
        }

        System.out.println();
        
    }

}
