import java.util.*;

public class TSP_BranchAndBound {
    private static final int INF = Integer.MAX_VALUE / 4;

    static class Node {
        int[][] reducedMatrix;
        List<Integer> path;
        int cost;
        int vertex;
        int level;

        Node(int[][] reducedMatrix, List<Integer> path, int cost, int vertex, int level) {
            this.reducedMatrix = reducedMatrix;
            this.path = path;
            this.cost = cost;
            this.vertex = vertex;
            this.level = level;
        }
    }

    private static int reduceMatrix(int[][] matrix) {
        int n = matrix.length;
        int reductionCost = 0;

        // Row reduction
        for (int i = 0; i < n; i++) {
            int rowMin = INF;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] < rowMin) rowMin = matrix[i][j];
            }
            if (rowMin != 0 && rowMin != INF) {
                reductionCost += rowMin;
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] != INF) matrix[i][j] -= rowMin;
                }
            }
        }

        // Column reduction
        for (int j = 0; j < n; j++) {
            int colMin = INF;
            for (int i = 0; i < n; i++) {
                if (matrix[i][j] < colMin) colMin = matrix[i][j];
            }
            if (colMin != 0 && colMin != INF) {
                reductionCost += colMin;
                for (int i = 0; i < n; i++) {
                    if (matrix[i][j] != INF) matrix[i][j] -= colMin;
                }
            }
        }

        return reductionCost;
    }

    private static int[][] copyMatrix(int[][] src) {
        int n = src.length;
        int[][] dest = new int[n][n];
        for (int i = 0; i < n; i++) dest[i] = src[i].clone();
        return dest;
    }

    private static Node createNode(int[][] parentMatrix, List<Integer> path, int level, int i, int j) {
        int n = parentMatrix.length;
        int[][] childMatrix = copyMatrix(parentMatrix);

        for (int k = 0; k < n; k++) {
            childMatrix[i][k] = INF;
            childMatrix[k][j] = INF;
        }

        // Prevent returning to the starting node too early
        childMatrix[j][0] = INF;

        List<Integer> newPath = new ArrayList<>(path);
        newPath.add(j);

        return new Node(childMatrix, newPath, 0, j, level);
    }

    public static void solve(int[][] costMatrix) {
        int n = costMatrix.length;
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.cost));

        List<Integer> initialPath = new ArrayList<>();
        initialPath.add(0);

        int[][] reducedMatrix = copyMatrix(costMatrix);
        int initialCost = reduceMatrix(reducedMatrix);

        pq.add(new Node(reducedMatrix, initialPath, initialCost, 0, 0));

        int minCost = INF;
        List<Integer> bestPath = null;

        while (!pq.isEmpty()) {
            Node curr = pq.poll();

            if (curr.cost >= minCost) continue;

            if (curr.level == n - 1) {
                int last = curr.vertex;
                int returnCost = costMatrix[last][0];
                if (returnCost != INF) {
                    int totalCost = curr.cost + returnCost;
                    if (totalCost < minCost) {
                        minCost = totalCost;
                        List<Integer> fullPath = new ArrayList<>(curr.path);
                        fullPath.add(0);
                        bestPath = fullPath;
                    }
                }
                continue;
            }

            for (int j = 0; j < n; j++) {
                if (curr.reducedMatrix[curr.vertex][j] != INF && !curr.path.contains(j)) {
                    Node child = createNode(curr.reducedMatrix, curr.path, curr.level + 1, curr.vertex, j);
                    int costToChild = curr.reducedMatrix[curr.vertex][j];
                    int reductionCost = reduceMatrix(child.reducedMatrix);
                    child.cost = curr.cost + costToChild + reductionCost;
                    if (child.cost < minCost) pq.add(child);
                }
            }
        }

        if (bestPath != null) {
            System.out.println("Optimal Route: " + bestPath);
            System.out.println("Minimum Cost: " + minCost);
        } else {
            System.out.println("No feasible route found.");
        }
    }

    public static void main(String[] args) {
        int[][] costMatrix = {
            { INF, 20, 30, 10, 11 },
            { 15, INF, 16, 4, 2 },
            { 3, 5, INF, 2, 4 },
            { 19, 6, 18, INF, 3 },
            { 16, 4, 7, 16, INF }
        };

        System.out.println("SwiftShip Route Optimization using Branch & Bound:");
        solve(costMatrix);
    }
}
