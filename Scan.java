import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Represents a person with a name and optional associated data.
 *
 * @param <T> the type of elements stored
 */
public class Scan<T> {

    /**
     * declaring a name.
     */
    private String name;

    /**
     * declaring a data.
     */
    private T data;

    /**
     * Creates a Person with the given name and data.
     *
     * @param name the person's name
     * @param data any extra data to associate with this person
     */
    public Scan(String name, T data){
        this.name = name;
        this.data = data;
    }

    /**
     * Returns this person's name.
     *
     * @return the name
     */
    public String getName(){
        return name;
    }

    /**
     * Returns the extra data associated with this person.
     *
     * @return the data
     */
    public T getData(){
        return data;
    }

    /**
     * Returns the person's name as a string.
     *
     * @return the name
     */
    public String toString(){
        return name;
    }

    /**
     * Reads a CSV file and builds a Graph from it.
     *
     * @param filepath the path to the CSV file
     * @return a Graph built from the file's info
     */
    public static Graph<String> loadCSV(String filepath){
        Graph<String> graph = new Graph<>();
        try (Scanner scanner = new Scanner(new File(filepath))){
            while (scanner.hasNextLine()){
                String line = scanner.nextLine().trim();
                if (line.isEmpty()){
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 3){
                    continue;
                }
                String from = parts[0].trim();
                String to = parts[1].trim();
                int weight = Integer.parseInt(parts[2].trim());

                graph.addEdges(from, to, weight);
            }
        } catch (FileNotFoundException e){
            System.err.println("Error reading file: " + filepath);
        }
        return graph;
    }    
}