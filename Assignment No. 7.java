import java.util.*;

public class ExamSchedulerUserInput {

    static void addEdge(List<List<Integer>> adj, int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    static void greedyColoring(List<List<Integer>> adj, int V) {
        int[] result = new int[V];
        Arrays.fill(result, -1);

        result[0] = 0;

        boolean[] available = new boolean[V];

        for (int u = 1; u < V; u++) {
            Arrays.fill(available, true);

            for (int neighbor : adj.get(u)) {
                if (result[neighbor] != -1)
                    available[result[neighbor]] = false;
            }

            int color;
            for (color = 0; color < V; color++) {
                if (available[color])
                    break;
            }

            result[u] = color;
        }

        System.out.println("\nCourse\tExam Slot");
        for (int u = 0; u < V; u++) {
            System.out.println("Course " + u + "\tSlot " + result[u]);
        }

        int totalSlots = Arrays.stream(result).max().getAsInt() + 1;
        System.out.println("\nTotal exam slots needed: " + totalSlots);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Exam Scheduler ===");
        System.out.print("Enter number of courses: ");
        int V = sc.nextInt();

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());

        System.out.print("Enter number of conflicts (edges): ");
        int E = sc.nextInt();

        System.out.println("\nEnter each conflict as two course numbers (e.g., 0 1 means course 0 and 1 share a student):");
        for (int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            addEdge(adj, u, v);
        }

        greedyColoring(adj, V);

        sc.close();
    }
}
