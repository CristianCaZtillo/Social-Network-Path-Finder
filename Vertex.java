/**
 * Represents a vertex in a graph, holding a Person and a list of edges.
 *
 * @param <T> the type of elements stored
 */
public class Vertex<T> {

    /**
     * declaring a data.
     */
    private Scan<T> data;

    /**
     * declaring a edges.
     */
    private DynamicArray<Edge<T>> edges;

    /**
     * declaring a edgeCount.
     */
    private int edgeCount;

    /**
     * Creates a vertex with the given Person as its data.
     *
     * @param data the Person this vertex represents
     */
    public Vertex(Scan<T> data){
        this.data = data;
        this.edges = new DynamicArray<>(4);
        this.edgeCount = 0;
    }

    /**
     * Returns the Person stored in the vertex.
     *
     * @return the vertex data
     */
    public Scan<T> getData(){
        return data;
    }

    /**
     * Returns the full array of edges from the vertex.
     *
     * @return the edge array
     */
    public DynamicArray<Edge<T>> getEdges(){
        return edges;
    }

    /**
     * Returns the edge at the given index.
     *
     * @param index the index to look for
     * @return the edge at the index
     */
    public Edge<T> getEdge(int index){
        return edges.get(index);
    }

    /**
     * Returns the number of edges coming out of the vertex.
     *
     * @return the number of edges
     */
    public int getEdgeCount(){
        return edgeCount;
    }

    /**
     * Adds an edge from a vertex to another with a given weight and Resizes the internal array if needed.
     *
     * @param neighbor the destination vertex
     * @param weight the cost of the edge
     */
    public void addEdge(Vertex<T> neighbor, int weight){
        if (edgeCount == edges.size()){
            resize();
        }
        edges.set(edgeCount, new Edge<>(this, neighbor, weight));
        edgeCount++;
    }

    /**
     * Doubles the capacity of the internal edge array.
     */
    private void resize(){
        DynamicArray<Edge<T>> tmp = new DynamicArray<>(edges.size() * 2);
        for (int i = 0; i < edges.size(); i++){
            tmp.set(i, edges.get(i));
        }
        edges = tmp;
    }

    /**
     * Removes the edge going a given vertex if it exists and does nothing if the edge is not found.
     *
     * @param neighbor the destination vertex to disconnect
     */
    public void removeEdge(Vertex neighbor){
        int index = search(neighbor);

        if (index == -1){
            return;
        }

        for (int i = index; i < edgeCount -1; i++){
            edges.set(i, edges.get(i + 1));
        }

        edges.set(edgeCount - 1, null);
        edgeCount--;
    }

    /**
     * Returns the index of an edge going to the given vertex.
     *
     * @param neighbor the destination vertex to search for
     * @return the index or -1 if not found
     */
    public int search(Vertex neighbor){
        for (int i = 0; i < edgeCount; i++){
            if (edges.get(i).getEnd() == neighbor){
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns the name of the Person stored in the vertex.
     *
     * @return the vertex name
     */
    public String toString(){
        return data.getName();
    }
}