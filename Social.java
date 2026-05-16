/**
 * Entry point for the social network tool.
 */
public class Social{

    /**
     * Runs the program.
     *
     * @param args command line arguments: flag, CSV file, and two person names
     */
    public static void main(String[] args){
        if (args.length != 4){
            System.out.println("Usage: java Social -path|-distance <file> <person1> <person2>");
            return;
        }
 
        String flag = args[0];
        String csvFile = args[1];
        String person1 = args[2];
        String person2 = args[3];
 
        Graph<String> graph = Scan.loadCSV(csvFile);
 
        if (!graph.containsVertex(person1)){
            System.out.println("SOURCE NOT FOUND");
            return;
        }

        if (!graph.containsVertex(person2)){
            System.out.println("DESTINATION NOT FOUND");
            return;
        }
 
        if (flag.equals("-distance")){
            int dist = graph.getDistance(person1, person2);
            if (dist == -1) {
                System.out.println("NO PATH");
            } 
            else {
                System.out.println(dist);
            }
 
        } else if (flag.equals("-path")){
            String[] path = graph.getPath(person1, person2);
            if (path == null){
                System.out.println("NO PATH");
            } 
            else {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < path.length; i++){
                    sb.append(path[i]);
                    if (i < path.length - 1) {
                        sb.append(",");
                    }
                }
                System.out.println(sb.toString());
            }
 
        } else {
            System.out.println("Unknown flag: " + flag + ". Use -path or -distance.");
        }
    }
}