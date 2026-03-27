import java.util.*;
import java.io.*;

public class Segui_m_Dijkstras_Algo_B25HW5 {
    public static int[][] makeMatrix(String fileName){
        int[][] matrix = new int[10][10];
        try(BufferedReader file = new BufferedReader(new FileReader(fileName))){
            String line;
            int j = 0;
            while((line = file.readLine()) != null){
                // split numbers by spaces
                String[] numbers = line.split(" ");
                for(int i = 0; i < matrix.length; i++){
                    int value = Integer.parseInt(numbers[i]);
                    matrix[j][i] = value;
                }
                j++;
            }
            return matrix;
        } catch(IOException e){
            System.err.println(e);
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter name of file: ");
        String fileName = scan.nextLine();

        // read file into a matrix
        int[][] matrix = makeMatrix(fileName);
        if(matrix == null){
            System.err.println("Error: no matrix exists");
            return;
        }

        // ask for input from console for start and destination nodes
        int n = matrix.length;
        System.out.print("Enter the start node (must be between 0 to " + (n-1) + "): ");
        int start = scan.nextInt();
        scan.nextLine();
        System.out.print("Enter the destination node (must be between 0 to " + (n-1) + "): ");
        int destination = scan.nextInt();
        scan.nextLine();

        int[] distance = new int[n]; // dist from start nodes
        int[] prevNode = new int[n]; // prev node from shortest path
        boolean[] visited = new boolean[n];

        // initialize
        Arrays.fill(prevNode, -1);
        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[start] = 0;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.comparingInt(v -> distance[v]));
        pq.add(start);

        // Dijkastra's Algo
        while(!pq.isEmpty()){
            int node = pq.poll();
            visited[node] = true;

            for(int i = 0; i < n; i++){
                int edge = matrix[node][i];
                if(edge > 0 && !visited[i]){
                    int newDistance = distance[node] + edge;
                    if(newDistance < distance[i]){
                        distance[i] = newDistance;
                        prevNode[i] = node;
                        pq.add(i);
                    }
                }
            }
        }
        if(distance[destination] == Integer.MAX_VALUE){
            System.out.println("No path exists");
        } else{
            System.out.println("Shortest path \"length\" is " + distance[destination]);
        }

        // path
        ArrayList<Integer> path = new ArrayList<>();
        int i = destination;
        while(i != -1){
            path.add(i);
            i = prevNode[i];
        }
        Collections.reverse(path);
        System.out.println("The shortest path is: " + path);
    }
}
