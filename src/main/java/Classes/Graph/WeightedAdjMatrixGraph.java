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
public class WeightedAdjMatrixGraph<T> {

    private final int DEFAULT_CAPACITY = 10;
    private final double INF = Double.POSITIVE_INFINITY;
    private final static int FACTOR = 2;

    private int numVertices;
    private T[] vertices;
    private double[][] adjMatrix;

    public WeightedAdjMatrixGraph() {
        numVertices = 0;
        vertices = (T[]) new Object[DEFAULT_CAPACITY];
        adjMatrix = new double[DEFAULT_CAPACITY][DEFAULT_CAPACITY];

        //INITIALIZE EVERYTHING AS INF AND DIAGNONAL AS 0
        for (int i = 0; i < DEFAULT_CAPACITY; i++) {
            for (int j = 0; j < DEFAULT_CAPACITY; j++) {
                if (i == j) {
                    adjMatrix[i][j] = 0;
                } else {
                    adjMatrix[i][j] = INF;
                }
            }
        }
    }

    private void expandCapacity() {
        T[] largerVerts = (T[]) new Object[vertices.length * FACTOR];
        double[][] largerMatrix = new double[vertices.length * FACTOR][vertices.length * FACTOR];

        for (int i = 0; i < numVertices; i++) {
            largerVerts[i] = vertices[i];
            for (int j = 0; j < vertices.length; j++) {
                if (i == j) {
                    largerMatrix[i][j] = 0;
                } else {
                    largerMatrix[i][j] = INF;
                }
            }
        }

        vertices = largerVerts;
        adjMatrix = largerMatrix;
    }

    public void addVertex(T vertex) {
        if (numVertices == vertices.length) {
            expandCapacity();
        }

        vertices[numVertices] = vertex;

        //guarantee that the new line/column is initialized
        for (int i = 0; i <= numVertices; i++) {
            if (i == numVertices) {
                adjMatrix[numVertices][i] = 0; //diagonal
                adjMatrix[i][numVertices] = 0;
            } else {
                if (adjMatrix[numVertices][i] == 0) {
                    adjMatrix[numVertices][i] = INF;
                }
                if (adjMatrix[i][numVertices] == 0) {
                    adjMatrix[i][numVertices] = INF;
                }
            }
        }

        numVertices++;
    }

    private int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }

        throw new ElementNotFoundException("Vertex not found in weighted graph");
    }

    public void addEdge(T vertex1, T vertex2, double weight) {

        if (Double.isInfinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Invalid weight: must be a positive finite number");
        }

        int i = getIndex(vertex1);
        int j = getIndex(vertex2);

        adjMatrix[i][j] = weight;
        adjMatrix[j][i] = weight; //non diretional graph
    }

    public void removeEdge(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);

        if (adjMatrix[i][j] == INF) {
            //Does not exist
            throw new ElementNotFoundException("Edge does not exist between the given vertices");
        }

        adjMatrix[i][j] = INF;
        adjMatrix[j][i] = INF;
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

            for (int i = 0; i < numVertices; i++) {
                if (i != current && adjMatrix[current][i] != INF && !visited[i]) {
                    visited[i] = true;
                    queue.enqueue(i);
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

            for (int i = numVertices - 1; i >= 0; i--) {
                if (i != current && adjMatrix[current][i] != INF && !visited[i]) {
                    visited[i] = true;
                    stack.push(i);
                }
            }
        }

        return result.iterator();
    }

    public Iterator<T> iteratorShortestPath(T startVertex, T targetVertex) {
        int start = getIndex(startVertex);
        int target = getIndex(targetVertex);

        double[] dist = new double[numVertices];
        int[] predecessor = new int[numVertices];
        boolean[] visited = new boolean[numVertices];

        //initializing
        for (int i = 0; i < numVertices; i++) {
            dist[i] = INF;
            predecessor[i] = -1;
            visited[i] = false;
        }

        dist[start] = 0;

        for (int count = 0; count < numVertices - 1; count++) {
            int u = -1;
            double minDist = INF;

            //choosing the non-visited vertex with shorter distance
            for (int i = 0; i < numVertices; i++) {
                if (!visited[i] && dist[i] < minDist) {
                    minDist = dist[i];
                    u = i;
                }
            }

            if (u == -1) {
                break; // there is no more achievable vertices
            }

            visited[u] = true;

            for (int v = 0; v < numVertices; v++) {
                if (!visited[v] && adjMatrix[u][v] != INF) {
                    double newDist = dist[u] + adjMatrix[u][v];
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        predecessor[v] = u;
                    }
                }
            }
        }

        ArrayUnorderedList<T> path = new ArrayUnorderedList<T>();

        // if there isn't any path
        if (dist[target] == INF) {
            return path.iterator();
        }

        // Reconstruct the target's path backward using predecessor[]
        int step = target;
        while (step != -1) {
            path.addToFront(vertices[step]);
            step = predecessor[step];
        }

        return path.iterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Weighted Adjacency Matrix:\n  ");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(" ");
        }

        sb.append("\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": ");
            for (int j = 0; j < numVertices; j++) {
                if (i == j) {
                    sb.append("0 ");
                } else if (adjMatrix[i][j] == INF) {
                    sb.append("inf ");
                } else {
                    sb.append(adjMatrix[i][j]).append(" ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

}
