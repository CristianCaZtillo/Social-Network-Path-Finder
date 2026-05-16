/**
 * Represents a directed edge between two vertices in a graph.
 *
 * @param <T> the type of elements stored
 */
public class Edge<T> {

    /**
     * declaring a start.
     */
    private Vertex<T> start;

    /**
     * declaring a end.
     */
    private Vertex<T> end;

    /**
     * declaring a weight.
     */
    private int weight;

    /**
     * Creates an edge from start to end with the given weight.
     *
     * @param start the starting vertex
     * @param end the ending vertex
     * @param weight the weight of this edge
     */
    public Edge(Vertex<T> start, Vertex<T> end, int weight){
        this.start = start;
        this.end = end;
        this.weight = weight;
    }

    /**
     * Returns the starting vertex of this edge.
     *
     * @return the start vertex
     */
    public Vertex<T> getStart(){
        return start;
    }

    /**
     * Returns the ending vertex of this edge.
     *
     * @return the end vertex
     */
    public Vertex<T> getEnd(){
        return end;
    }

    /**
     * Returns the weight of this edge.
     *
     * @return the weight
     */
    public int getWeight(){
        return weight;
    }

    /**
     * Returns a string in the format "start -> end (weight)".
     *
     * @return a string of this edge
     */
    public String toString(){
        return start + " -> " + end + " (" + weight + ")";
    }
}