package Classes;

/**
 *
 * @author ruben
 */
/**
 * AdjacencyNode represents an edge in an adjacency list of a weighted graph: it
 * stores the index of neighboring vertex and the weight of the edge up to that
 * neighbor.
 */
public class AdjacencyNode {

    private int index;
    private double weight;

    public AdjacencyNode(int index, double weight) {
        this.index = index;
        this.weight = weight;
    }

    public int getIndex() {
        return index;
    }

    public double getWeight() {
        return weight;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return "(" + index + ", " + weight + ")";
    }
}
