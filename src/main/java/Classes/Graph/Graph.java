package Classes.Graph;

import Classes.ArrayUnorderedList;

import Linked.LinkedQueue;
import Linked.LinkedStack;

import Interfaces.GraphADT;
import Exceptions.ElementNotFoundException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
/**
 * Graph represents an adjacency matrix implementation of a graph.
 *
 */
public class Graph<T> implements GraphADT<T> {

    private static final int FACTOR = 2;
    private final int DEFAULT_CAPACITY = 10;
    protected int numVertices; // number of vertices in the graph
    protected boolean[][] adjMatrix; // adjacency matrix
    protected T[] vertices; // values of vertices

    /**
     * Creates an empty graph.
     */
    public Graph() {
        numVertices = 0;
        this.adjMatrix = new boolean[DEFAULT_CAPACITY][DEFAULT_CAPACITY];
        this.vertices = (T[]) (new Object[DEFAULT_CAPACITY]);
    }

    private void expandCapacity() {
        T[] largerVerts = (T[]) new Object[vertices.length * FACTOR];
        boolean[][] largerMatrix = new boolean[vertices.length * 2][vertices.length * 2];

        for (int i = 0; i < numVertices; i++) {
            largerVerts[i] = vertices[i];
            for (int j = 0; j < numVertices; j++) {
                largerMatrix[i][j] = adjMatrix[i][j];
            }
        }

        vertices = largerVerts;
        adjMatrix = largerMatrix;
    }

    @Override
    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;

        //initialize line and column
        for (int i = 0; i <= numVertices; i++) {
            adjMatrix[numVertices][i] = false;
            adjMatrix[i][numVertices] = false;
        }

        numVertices++;
    }

    @Override
    public void removeVertex(T vertex) {
        int index = getIndex(vertex);

        //pushing the vertices one back position
        for (int i = index; i < numVertices - 1; i++) {
            vertices[i] = vertices[i + 1];
        }

        // line's shift
        for (int i = index; i < numVertices - 1; i++) {
            for (int j = 0; j < numVertices; j++) {
                adjMatrix[i][j] = adjMatrix[i + 1][j];
            }
        }

        // column's shift
        for (int j = index; j < numVertices - 1; j++) {
            for (int i = 0; i < numVertices; i++) {
                adjMatrix[i][j] = adjMatrix[i][j + 1];
            }
        }

        numVertices--;
    }

    @Override
    public void addEdge(T vertex1, T vertex2) {
        addEdge(getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Inserts an edge between two vertices of the graph.
     *
     * @param index1 the 1st index
     * @param index2 the 2nd index
     */
    public void addEdge(int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = true;
            adjMatrix[index2][index1] = true; // non diretional graph
        }
    }

    @Override
    public void removeEdge(T vertex1, T vertex2) {
        removeEdge(getIndex(vertex1), getIndex(vertex2));
    }

    /**
     * Removes an edge between two vertices of the graph.
     *
     * @param index1 the 1st index
     * @param index2 the 2nd index
     */
    public void removeEdge(int index1, int index2) {
        if (indexIsValid(index1) && indexIsValid(index2)) {
            adjMatrix[index1][index2] = false;
            adjMatrix[index2][index1] = false;
        }
    }

    /**
     * Returns true if the given index corresponds to a valid vertex.
     *
     * @param index Index to check it is valid
     * @return true if the given index corresponds to a valid vertex
     */
    private boolean indexIsValid(int index) {
        return index >= 0 && index < numVertices;
    }

    private int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }
        throw new ElementNotFoundException("Vertex not found in the graph!");
    }

    @Override
    public Iterator iteratorBFS(T startVertex) {
        int start = getIndex(startVertex);

        boolean[] visited = new boolean[numVertices];
        LinkedQueue<Integer> queue = new LinkedQueue<Integer>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<T>();

        queue.enqueue(start);
        visited[start] = true;

        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            result.addToRear(vertices[current]);

            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[current][i] && !visited[i]) {
                    queue.enqueue(i);
                    visited[i] = true;
                }
            }
        }

        return result.iterator();
    }

    @Override
    public Iterator iteratorDFS(T startVertex) {
        int start = getIndex(startVertex);

        boolean[] visited = new boolean[numVertices];
        LinkedStack<Integer> stack = new LinkedStack<Integer>();
        ArrayUnorderedList<T> result = new ArrayUnorderedList<T>();

        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            result.addToRear(vertices[current]);

            //we move from abck to fron to maintain the natural order
            for (int i = numVertices - 1; i >= 0; i--) {
                if (adjMatrix[current][i] && !visited[i]) {
                    stack.push(i);
                    visited[i] = true;
                }
            }
        }

        return result.iterator();
    }

    @Override
    public Iterator iteratorShortestPath(T startVertex, T targetVertex) {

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

            for (int i = 0; i < numVertices; i++) {
                if (adjMatrix[current][i] && !visited[i]) {
                    visited[i] = true;
                    predecessor[i] = current;
                    queue.enqueue(i);
                }
            }
        }

        ArrayUnorderedList<T> path = new ArrayUnorderedList<T>();

        // se o target nunca foi visitado, não há caminho
        if (!visited[target]) {
            return path.iterator();  // iterador vazio
        }

        // reconstruir o caminho a partir do *target*
        int step = target;
        while (step != -1) {
            path.addToFront(vertices[step]);
            step = predecessor[step];
        }

        return path.iterator();
    }

    @Override
    public boolean isEmpty() {
        return numVertices == 0;
    }

    @Override
    public boolean isConnected() {
        if (isEmpty()) {
            return false;
        }

        Iterator it = iteratorBFS(vertices[0]);

        int countVisited = 0;
        while (it.hasNext()) {
            it.next();
            countVisited++;
        }

        return countVisited == numVertices;
    }

    @Override
    public int size() {
        return numVertices;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Adjacency Matrix:\n   ");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(" ");
        }
        sb.append("\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": ");
            for (int j = 0; j < numVertices; j++) {
                sb.append(adjMatrix[i][j] ? "1 " : "0 ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

}
