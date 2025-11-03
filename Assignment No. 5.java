import java.util.*;

public class Main {
    static final double INF = Double.POSITIVE_INFINITY;

    // Edge class
    static class Edge {
        int id;
        int from;
        int to;
        double weight;

        Edge(int id, int from, int to, double weight) {
            this.id = id;
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    // Node class
    static class Node {
        int id;
        String name;
        int stage;

        Node(int id, String name, int stage) {
            this.id = id;
            this.name = name;
            this.stage = stage;
        }
    }

    // Graph class
    static class Graph {
        List<Node> nodes = new ArrayList<>();
        List<List<Integer>> stageNodes = new ArrayList<>();
        Map<Integer, List<Edge>> adj = new HashMap<>();
        Map<Integer, Edge> edgesById = new HashMap<>();

        int numStages = 0;
        int nextNodeId = 0;
        int nextEdgeId = 0;

        Graph(int numStages) {
            this.numStages = numStages;
            for (int i = 0; i < numStages; i++)
                stageNodes.add(new ArrayList<>());
        }

        Node addNode(String name, int stage) {
            if (stage < 0 || stage >= numStages)
                throw new IllegalArgumentException("Invalid stage: " + stage);

            Node node = new Node(nextNodeId++, name, stage);
            nodes.add(node);
            stageNodes.get(stage).add(node.id);
            adj.put(node.id, new ArrayList<>());
            return node;
        }

        Edge addEdge(int fromId, int toId, double weight) {
            if (nodes.get(fromId).stage + 1 != nodes.get(toId).stage)
                throw new IllegalArgumentException("Edge must connect consecutive stages (from stage "
                        + nodes.get(fromId).stage + " to " + nodes.get(toId).stage + ")");
            Edge e = new Edge(nextEdgeId++, fromId, toId, weight);
            adj.get(fromId).add(e);
            edgesById.put(e.id, e);
            return e;
        }

        // Update an edge weight
        void updateEdgeWeight(int edgeId, double newWeight) {
            Edge e = edgesById.get(edgeId);
            if (e == null)
                throw new IllegalArgumentException("No edge with id " + edgeId);
            e.weight = newWeight;
        }

        // Apply traffic factor
        void applyTrafficFactorToEdge(int edgeId, double factor) {
            Edge e = edgesById.get(edgeId);
            if (e == null)
                throw new IllegalArgumentException("No edge with id " + edgeId);
            e.weight *= factor;
        }
    }

    static class PathResult {
        double cost;
        List<Integer> path;

        PathResult(double cost, List<Integer> path) {
            this.cost = cost;
            this.path = path;
        }
    }

    static PathResult shortestPathMultistage(Graph g, int sourceNodeId, int destNodeId) {
        int totalNodes = g.nodes.size();
        double[] dist = new double[totalNodes];
        int[] parent = new int[totalNodes];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);

        if (g.nodes.get(sourceNodeId).stage != 0 || g.nodes.get(destNodeId).stage != g.numStages - 1) {
            throw new IllegalArgumentException("Source must be in stage 0 and dest in last stage");
        }

        dist[sourceNodeId] = 0.0;

        // Process stage by stage
        for (int stage = 0; stage < g.numStages - 1; stage++) {
            for (int uId : g.stageNodes.get(stage)) {
                if (dist[uId] == INF)
                    continue;
                for (Edge e : g.adj.get(uId)) {
                    int v = e.to;
                    double newCost = dist[uId] + e.weight;
                    if (newCost < dist[v]) {
                        dist[v] = newCost;
                        parent[v] = uId;
                    }
                }
            }
        }

        if (dist[destNodeId] == INF)
            return null;

        LinkedList<Integer> path = new LinkedList<>();
        int cur = destNodeId;
        while (cur != -1) {
            path.addFirst(cur);
            cur = parent[cur];
        }
        return new PathResult(dist[destNodeId], path);
    }

    static List<PathResult> batchProcessRequests(Graph g, List<int[]> requests) {
        List<PathResult> results = new ArrayList<>();
        for (int[] req : requests) {
            int s = req[0], t = req[1];
            PathResult res = shortestPathMultistage(g, s, t);
            results.add(res);
        }
        return results;
    }

    static void printPathResult(Graph g, PathResult pr) {
        if (pr == null) {
            System.out.println("No feasible path found.");
            return;
        }
        System.out.printf("Total cost: %.2f\n", pr.cost);
        System.out.print("Path (stage by stage): ");
        for (int i = 0; i < pr.path.size(); i++) {
            Node n = g.nodes.get(pr.path.get(i));
            System.out.print(n.name + (i + 1 < pr.path.size() ? " -> " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Graph g = new Graph(4);

        Node w1 = g.addNode("Mumbai_WH_A", 0);
        Node w2 = g.addNode("Pune_WH_B", 0);

        Node h1 = g.addNode("Nashik_HUB", 1);
        Node h2 = g.addNode("Nagpur_HUB", 1);
        Node h3 = g.addNode("Aurangabad_HUB", 1);

        Node h4 = g.addNode("Bhopal_HUB", 2);
        Node h5 = g.addNode("Indore_HUB", 2);

        Node d1 = g.addNode("Bengaluru_FINAL", 3);
        Node d2 = g.addNode("Hyderabad_FINAL", 3);

        // Stage 0 -> Stage 1
        g.addEdge(w1.id, h1.id, 4.5);
        g.addEdge(w1.id, h2.id, 6.0);
        g.addEdge(w2.id, h1.id, 5.0);
        g.addEdge(w2.id, h3.id, 4.0);

        // Stage 1 -> Stage 2
        g.addEdge(h1.id, h4.id, 6.5);
        g.addEdge(h1.id, h5.id, 7.0);
        g.addEdge(h2.id, h4.id, 3.5);
        g.addEdge(h3.id, h5.id, 5.5);

        // Stage 2 -> Stage 3
        g.addEdge(h4.id, d1.id, 8.0);
        g.addEdge(h4.id, d2.id, 6.5);
        g.addEdge(h5.id, d1.id, 7.5);
        g.addEdge(h5.id, d2.id, 8.5);

        // Batch of requests
        List<int[]> requests = new ArrayList<>();
        requests.add(new int[] { w1.id, d2.id });
        requests.add(new int[] { w2.id, d1.id });

        System.out.println("=== Initial batch results ===");
        List<PathResult> initialResults = batchProcessRequests(g, requests);
        for (PathResult pr : initialResults) {
            printPathResult(g, pr);
            System.out.println("---");
        }

        System.out.println("\nApplying traffic factor: increase travel time by 1.5x on one edge...");

        int targetEdgeId = -1;
        for (Edge e : g.adj.get(h1.id)) {
            if (e.to == h4.id)
                targetEdgeId = e.id;
        }
        if (targetEdgeId != -1) {
            g.applyTrafficFactorToEdge(targetEdgeId, 1.5);
        }

        System.out.println("\n=== Batch results after traffic update ===");
        List<PathResult> updatedResults = batchProcessRequests(g, requests);
        for (PathResult pr : updatedResults) {
            printPathResult(g, pr);
            System.out.println("---");
        }
    }
}
