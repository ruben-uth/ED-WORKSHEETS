package Classes.Graph;

import Classes.ArrayUnorderedList;
import Classes.AdjacencyNode;

import Exceptions.ElementNotFoundException;

import Linked.LinkedQueue;
import Linked.LinkedStack;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
/**
 * Weighted Graph (with weights on the edges) using an adjacency list.
 *
 */
public class WeightedAdjListGraph<T> {

    private static final int FACTOR = 2;
    private final int DEFAULT_CAPACITY = 10;

    private int numVertices;
    private T[] vertices;
    private ArrayUnorderedList<AdjacencyNode>[] adjLists;

    public WeightedAdjListGraph() {
        numVertices = 0;
        vertices = (T[]) new Object[DEFAULT_CAPACITY];
        adjLists = (ArrayUnorderedList<AdjacencyNode>[]) new ArrayUnorderedList[DEFAULT_CAPACITY];
    }

    private void expandCapacity() {
        T[] largerVerts = (T[]) new Object[vertices.length * FACTOR];
        ArrayUnorderedList<AdjacencyNode>[] largerAdj = (ArrayUnorderedList<AdjacencyNode>[]) new ArrayUnorderedList[adjLists.length * FACTOR];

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
        adjLists[numVertices] = new ArrayUnorderedList<AdjacencyNode>();
        numVertices++;
    }

    private int getIndex(T vertex) {
        for (int i = 0; i < numVertices; i++) {
            if (vertices[i].equals(vertex)) {
                return i;
            }
        }

        throw new ElementNotFoundException("Vertex not found in WeightAdjListGraph");
    }

    public void addEdge(T vertex1, T vertex2, double weight) {
        if (Double.isInfinite(weight) || weight <= 0) {
            throw new IllegalArgumentException("Invalid weight: must be a positive number");
        }

        int i = getIndex(vertex1);
        int j = getIndex(vertex2);

        addOrUpdate(i, j, weight);
        addOrUpdate(j, i, weight);
    }

    private void addOrUpdate(int from, int to, double weight) {
        ArrayUnorderedList<AdjacencyNode> list = adjLists[from];

        if (list == null) {
            list = new ArrayUnorderedList<AdjacencyNode>();
            adjLists[from] = list;
        }

        //checking if edge already exists... if it does, then updates the weight
        Iterator<AdjacencyNode> it = list.iterator();
        ArrayUnorderedList<AdjacencyNode> temp = new ArrayUnorderedList<AdjacencyNode>();
        boolean updated = false;

        while (it.hasNext()) {
            AdjacencyNode node = it.next();
            if (node.getIndex() == to) {
                temp.addToRear(new AdjacencyNode(to, weight));
                updated = true;
            } else {
                temp.addToRear(node);
            }
        }

        if (!updated) {
            temp.addToRear(new AdjacencyNode(to, weight));
        }

        adjLists[from] = temp;
    }

    public void removeEdge(T vertex1, T vertex2) {
        int i = getIndex(vertex1);
        int j = getIndex(vertex2);

        boolean removed1 = removeAdjacency(i, j);
        boolean removed2 = removeAdjacency(j, i);

        if (!removed1 || !removed2) {
            throw new ElementNotFoundException("Edge does not exists between the given vertices");
        }
    }

    private boolean removeAdjacency(int from, int to) {
        ArrayUnorderedList<AdjacencyNode> list = adjLists[from];
        if (list == null) {
            return false;
        }

        ArrayUnorderedList<AdjacencyNode> temp = new ArrayUnorderedList<AdjacencyNode>();
        boolean removed = false;

        Iterator<AdjacencyNode> it = list.iterator();
        while (it.hasNext()) {
            AdjacencyNode node = it.next();
            if (node.getIndex() == to) {
                removed = true;
            } else {
                temp.addToRear(node);
            }
        }

        adjLists[from] = temp;
        return removed;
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

            ArrayUnorderedList<AdjacencyNode> neighbors = adjLists[current];
            if (neighbors == null) {
                continue;
            }

            Iterator<AdjacencyNode> it = neighbors.iterator();
            while (it.hasNext()) {
                AdjacencyNode node = it.next();
                int neighbor = node.getIndex();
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

            ArrayUnorderedList<AdjacencyNode> neighbors = adjLists[current];
            if (neighbors == null) {
                continue;
            }

            ArrayUnorderedList<Integer> temp = new ArrayUnorderedList<Integer>();
            Iterator<AdjacencyNode> it = neighbors.iterator();
            while (it.hasNext()) {
                AdjacencyNode node = it.next();
                temp.addToFront(node.getIndex());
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

        double[] dist = new double[numVertices];
        int[] predecessor = new int[numVertices];
        boolean[] visited = new boolean[numVertices];

        double INF_LOCAL = Double.POSITIVE_INFINITY;

        //initialize
        for (int i = 0; i < numVertices; i++) {
            dist[i] = INF_LOCAL;
            predecessor[i] = -1;
            visited[i] = false;
        }

        dist[start] = 0;

        for (int count = 0; count < numVertices - 1; count++) {
            int u = -1;
            double minDist = INF_LOCAL;

            //choosing the vertex with shorter dist
            for (int i = 0; i < numVertices; i++) {
                if (!visited[i] && dist[i] < minDist) {
                    minDist = dist[i];
                    u = i;
                }
            }

            if (u == -1 || dist[u] == INF_LOCAL) {
                break; // there is no more achievable vertices
            }

            visited[u] = true;

            ArrayUnorderedList<AdjacencyNode> neighbors = adjLists[u];
            if (neighbors == null) {
                continue;
            }

            Iterator<AdjacencyNode> it = neighbors.iterator();
            while (it.hasNext()) {
                AdjacencyNode node = it.next();
                int v = node.getIndex();
                double w = node.getWeight();

                if (!visited[v]) {
                    double newDist = dist[u] + w;
                    if (newDist < dist[v]) {
                        dist[v] = newDist;
                        predecessor[v] = u;
                    }
                }
            }
        }

        ArrayUnorderedList<T> path = new ArrayUnorderedList<T>();

        if (dist[target] == INF_LOCAL) {
            return path.iterator();
        }

        int step = target;
        while (step != -1) {
            path.addToFront(vertices[step]);
            step = predecessor[step];
        }

        return path.iterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Weighted Adjacency List:\n");

        for (int i = 0; i < numVertices; i++) {
            sb.append(vertices[i]).append(": ");

            ArrayUnorderedList<AdjacencyNode> neighbors = adjLists[i];
            if (neighbors != null) {
                Iterator<AdjacencyNode> it = neighbors.iterator();
                while (it.hasNext()) {
                    AdjacencyNode node = it.next();
                    sb.append("(").append(vertices[node.getIndex()]).append(", ")
                            .append(node.getWeight()).append(")");
                }
            }

            sb.append("\n");
        }

        return sb.toString();
    }
}
