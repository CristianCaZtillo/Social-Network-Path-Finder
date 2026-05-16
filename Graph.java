/**
 * Represents an undirected weighted graph using an adjacency list from a HashTable.
 *
 * @param <T> the type of elements stored
 */
public class Graph<T> {

    /**
     * declaring a table.
     */
    private HashTable<String, Vertex<T>> table;
    
    /**
     * Creates an empty graph.
     */
    public Graph(){
        table = new HashTable<>(10);
    }

    /**
     * Adds an undirected edge between two vertices with a given weight.
     *
     * @param startName the name of the first person
     * @param endName the name of the second person
     * @param weight the connection weight between vertexs
     */
    public void addEdges(String startName, String endName, int weight){
        if (table.get(startName) == null){
            table.put(startName, new Vertex<>(new Scan<>(startName, null)));
        }
        if (table.get(endName) == null){
            table.put(endName, new Vertex<>(new Scan<>(endName, null)));
        }

        Vertex<T> fromVertex = table.get(startName);
        Vertex<T> toVertex = table.get(endName);

        fromVertex.addEdge(toVertex, weight);
        toVertex.addEdge(fromVertex, weight);
    }

    /**
     * Returns true if the graph contains a vertex with the given name.
     *
     * @param name the name to look up
     * @return true if found and false if not
     */
    public boolean containsVertex(String name){
        return table.get(name) != null;
    }

    /**
     * Returns an array of all vertex names currently in the graph.
     *
     * @return an array of names, or an empty array if the graph is empty
     */
    public String[] getVertex(){
        String tblToString = table.toString();
        if (tblToString.isEmpty()){
            return new String[0];
        }

        String[] line = tblToString.split("\n");
        String[] name = new String[line.length];

        for (int i = 0; i < line.length; i++) {
            int colon = line[i].indexOf(':');
            name[i] = line[i].substring(0, colon);
        }
        return name;
    }

    /**
     * Runs Dijkstra's algorithm from the given start vertex.
     *
     * @param startName the name of the starting vertex
     * @return an Object array with distances, previous indices, and names or null if not found
     */
    private Object[] dijkstra(String startName){
        String[] names = getVertex();
        int n = names.length;
 
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];
 
        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
 
        int startIndex = indexOf(names, startName);
        if (startIndex == -1) {
            return null;
        }
        dist[startIndex] = 0;
 
        for (int iter = 0; iter < n; iter++) {

            int u = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && (u == -1 || dist[i] < dist[u])){
                    u = i;
                }
            }
            if (u == -1 || dist[u] == Integer.MAX_VALUE){
                break;
            }
            visited[u] = true;
 
            Vertex<T> uvertex = table.get(names[u]);
            for (int i = 0; i < uvertex.getEdgeCount(); i++){
                Edge<T> edge = uvertex.getEdge(i);
                String neighborName = edge.getEnd().getData().getName();
                int v = indexOf(names, neighborName);
                if (v != -1 && !visited[v]){
                    int newDist = dist[u] + edge.getWeight();
                    if (newDist < dist[v]){
                        dist[v]  = newDist;
                        prev[v]  = u;
                    }
                }
            }
        }
        return new Object[]{dist, prev, names};
    }

    /**
     * Returns the index of the target string in an array or -1 if not found.
     *
     * @param arr the array to search
     * @param name the string to find
     * @return the index or -1 if not found
     */
    private int indexOf(String[] arr, String name){
        for (int i = 0; i < arr.length; i++){
            if (arr[i].equals(name)){
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns the shortest distance between two people or -1 if no path exists.
     *
     * @param startName the starting person's name
     * @param endName the destination person's name
     * @return the shortest distance, or -1 if unreachable
     */
    public int getDistance(String startName, String endName){
        if (!containsVertex(startName) || !containsVertex(endName)){
            return -1;
        }
        if (startName.equals(endName)){
            return 0;
        }
 
        Object[] result = dijkstra(startName);
        if (result == null) return -1;
 
        int[] dist = (int[]) result[0];
        String[] names = (String[]) result[2];
 
        int endIndex = indexOf(names, endName);
        if (endIndex == -1 || dist[endIndex] == Integer.MAX_VALUE){
            return -1;
        }
        return dist[endIndex];
    }

    /**
     * Returns the shortest path between two people as an array of names.
     *
     * @param startName the starting person's name
     * @param endName the destination person's name
     * @return an array of names from start to end or null if a path doesnt exist
     */
    public String[] getPath(String startName, String endName){
        if (!containsVertex(startName) || !containsVertex(endName)){
            return null;
        }
        if (startName.equals(endName)){
            return new String[]{startName};
        }
        
        Object[] result = dijkstra(startName);
        if (result == null){
            return null;
        }
 
        int[] dist = (int[]) result[0];
        int[] prev = (int[]) result[1];
        String[] names = (String[]) result[2];
 
        int endIndex = indexOf(names, endName);
        if (endIndex == -1 || dist[endIndex] == Integer.MAX_VALUE){
            return null;
        }
 
        int length = 0;
        for (int i = endIndex; i != -1; i = prev[i]){
            length++;
        }
 
        String[] path = new String[length];
        int pos = length - 1;

        for (int i = endIndex; i != -1; i = prev[i]){
            path[pos--] = names[i];
        }
        return path;
    }

    /**
     * Returns a string listing each vertex and its neighbors with weights.
     *
     * @return a multiple line string of the graph's adjacency list
     */
    public String toString(){
        StringBuilder sb = new StringBuilder();
        String[] names = getVertex();

        for (String name : names){
            Vertex<T> v = table.get(name);
            sb.append(name).append(": ");

            for (int i = 0; i < v.getEdgeCount(); i++){
                Edge<T> e = v.getEdge(i);
                sb.append(e.getEnd().getData().getName()).append("(").append(e.getWeight()).append(")");
                if (i < v.getEdgeCount() - 1){
                    sb.append(", ");
                }
            }
            sb.append("\n");
        }
        return sb.toString().trim();
    }
}