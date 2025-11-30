package Classes.Graph;

import Classes.ArrayUnorderedList;

import Exceptions.ElementNotFoundException;

import Linked.LinkedQueue;
import Linked.LinkedStack;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class AdjListGraph<T> {

    private final int DEFAULT_CAPACITY = 10;
    private static final int FACTOR = 2;

    private int numVertices;
    private T[] vertices;
    private ArrayUnorderedList<Integer>[] adjLists;

    public AdjListGraph() {
        numVertices = 0;
        vertices = (T[]) new Object[DEFAULT_CAPACITY];
        adjLists = (ArrayUnorderedList<Integer>[]) new ArrayUnorderedList[DEFAULT_CAPACITY];
    }

    private void expandCapacity() {
        T[] largerVerts = (T[]) new Object[vertices.length * FACTOR];
        ArrayUnorderedList<Integer>[] largerAdj = (ArrayUnorderedList<Integer>[]) new ArrayUnorderedList[adjLists.length * FACTOR];

        for (int i = 0; i < numVertices; i++) {
            largerVerts[i] = vertices[i];
            largerAdj[i] = adjLists[i];
        }

        vertices = largerVerts;
        adjLists = largerAdj;
    }

    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;
        adjLists[numVertices] = new ArrayUnorderedList<Integer>();
        numVertices++;
    }

    private int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }

        throw new ElementNotFoundException("Vertex not found in AdjListGraph");
    }

    public void addEdge(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);

        //as it's not diretional, it adds in both lists
        adjLists[i].addToRear(j);
        adjLists[j].addToRear(i);
    }

    public Iterator<T> iteratorBFS(T startVertex) {
        int start = getIndex(startVertex);

        boolean[] visited = new boolean[numVertices];
        LinkedQueue<Integer> queue = new LinkedQueue<Integer>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<T>();

        queue.enqueue(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            result.addToRear(vertices[current]);

            Iterator<Integer> it = adjLists[current].iterator();
            while (it.hasNext()) {
                int neighbor = it.next();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.enqueue(neighbor);
                }
            }
        }

        return result.iterator();
    }

    public Iterator<T> iteratorDFS(T startVertex) {
        int start = getIndex(startVertex);

        boolean[] visited = new boolean[numVertices];
        LinkedStack<Integer> stack = new LinkedStack<Integer>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<T>();

        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            result.addToRear(vertices[current]);
            // To maintain an order similar to the matrix,
            // we traverse the adjacency list "in reverse".
            // But since ArrayUnorderedList doesn't have index access,
            // we do a simple trick: copy it to a temporary list
            ArrayUnorderedList<Integer> temp = new ArrayUnorderedList<Integer>();
            Iterator<Integer> it = adjLists[current].iterator();
            while (it.hasNext()) {
                temp.addToFront(it.next());
            }

            Iterator<Integer> itRev = temp.iterator();
            while (itRev.hasNext()) {
                int neighbor = itRev.next();
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    stack.push(neighbor);
                }
            }
        }

        return result.iterator();
    }
    
    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {

        int start = getIndex(startVertex);
        int target = getIndex(targetVertex);

        boolean[] visited = new boolean[numVertices];
        int[] predecessor = new int[numVertices];

        for (int i = 0; i < numVertices; i++) {
            predecessor[i] = -1;
        }

        LinkedQueue<Integer> queue = new LinkedQueue<Integer>();
        queue.enqueue(start);
        visited[start] = true;

        // BFS para encontrar o caminho mais curto em nº de arestas
        while (!queue.isEmpty()) {
            int current = queue.dequeue();

            if (current == target) {
                break;
            }

            Iterator<Integer> it = adjLists[current].iterator();
            while(it.hasNext()){
                int neighbor = it.next();
                if(!visited[neighbor]){
                    visited[neighbor] = true;
                    predecessor[neighbor] = current;
                    queue.enqueue(neighbor);
                }
            }
        }

        ArrayUnorderedList<T> path = new ArrayUnorderedList<T>();

        // if the target has never been visited, there is no path
        if (!visited[target]) {
            return path.iterator();  // empty iterator
        }

        // reconstruct the path from the target using predecessor[]
        int step = target;
        while (step != -1) {
            path.addToFront(vertices[step]);
            step = predecessor[step];
        }

        return path.iterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Adjacency List:\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": ");
            Iterator<Integer> it = adjLists[i].iterator();
            while (it.hasNext()) {
                int neighbor = it.next();
                sb.append(vertices[neighbor]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
