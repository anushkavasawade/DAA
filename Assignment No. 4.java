import java.util.*;

class Edge {
    int destination;
    int weight;

    Edge(int destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}

class Graph {
    int vertices;
    List<List<Edge>> adjList;

    Graph(int vertices) {
        this.vertices = vertices;
        adjList = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    void addEdge(int source, int destination, int weight) {
        adjList.get(source).add(new Edge(destination, weight));
        adjList.get(destination).add(new Edge(source, weight));
    }

    void updateEdge(int source, int destination, int newWeight) {
        for (Edge edge : adjList.get(source)) {
            if (edge.destination == destination) {
                edge.weight = newWeight;
            }
        }
        for (Edge edge : adjList.get(destination)) {
            if (edge.destination == source) {
                edge.weight = newWeight;
            }
        }
    }

    void dijkstra(int start) {
        int[] dist = new int[vertices];
        int[] prev = new int[vertices];
        boolean[] visited = new boolean[vertices];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        dist[start] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{start, 0});

        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int u = current[0];
            if (visited[u]) continue;
            visited[u] = true;

            for (Edge edge : adjList.get(u)) {
                int v = edge.destination;
                int weight = edge.weight;

                if (!visited[v] && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    prev[v] = u;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        System.out.println("Shortest travel time from source " + start + ":");
        for (int i = 0; i < vertices; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("Node " + i + " is unreachable");
            } else {
                System.out.print("To Node " + i + " -> Time: " + dist[i] + " min, Path: ");
                printPath(prev, i);
                System.out.println();
            }
        }
    }

    void printPath(int[] prev, int target) {
        if (target == -1) return;
        List<Integer> path = new ArrayList<>();
        for (int at = target; at != -1; at = prev[at]) {
            path.add(at);
        }
        Collections.reverse(path);
        System.out.print(path);
    }
}

public class SmartTrafficManagement {
    public static void main(String[] args) {
        int intersections = 6; 
        Graph graph = new Graph(intersections);

        graph.addEdge(0, 1, 5);
        graph.addEdge(0, 2, 10);
        graph.addEdge(1, 2, 3);
        graph.addEdge(1, 3, 2);
        graph.addEdge(2, 3, 1);
        graph.addEdge(3, 4, 7);
        graph.addEdge(4, 5, 1);

        graph.updateEdge(1, 3, 1); 

        graph.dijkstra(0);
    }
}
