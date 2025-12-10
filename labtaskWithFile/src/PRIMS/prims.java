package PRIMS;



import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.io.IOException;



public class prims {
    static final int INF = 1000000000;

    static class Edge {
        int to, weight;
        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static void prims(List<List<Edge>> adj, int n) {
        if (n == 0) {
            System.out.println("Empty graph: no vertices.");
            return;
        }

        int[] parent = new int[n];
        int[] minCost = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(minCost, INF);
        Arrays.fill(parent, -1);
        Arrays.fill(visited, false);

        minCost[0] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = -1;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || minCost[j] < minCost[u])) {
                    u = j;
                }
            }

//            // If we didn't find any unvisited vertex, the remaining vertices are disconnected.
//            if (u == -1) {
//                break;
//            }

            visited[u] = true;

            for (int j = 0; j < adj.get(u).size(); j++) {
                Edge edge = adj.get(u).get(j);
                if (!visited[edge.to] && minCost[edge.to] > edge.weight) {
                    minCost[edge.to] = edge.weight;
                    parent[edge.to] = u;
                }
            }
        }

        int totalCost = 0;
        System.out.println("Edge  Cost");
        for (int i = 1; i < n; i++) {
            if (parent[i] != -1 && minCost[i] != INF) {
                System.out.println(parent[i] + "-" + i + "   " + minCost[i]);
                totalCost += minCost[i];
            } else {
                System.out.println("No connection to vertex " + i + " (disconnected component)");
            }
        }
        System.out.println("Total Cost = " + totalCost);
    }

    static List<List<Edge>> createGraph(int vertex, int edge, BufferedReader in) throws IOException {
        List<List<Edge>> Adj = new ArrayList<>();
        for (int i = 0; i < vertex; i++) {
            Adj.add(new ArrayList<>());
        }

        int edgesRead = 0;
        String line;
        while (edgesRead < edge && (line = in.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue; // skip empty lines
            }
            String[] parts = line.split("\\s+");
            if (parts.length < 3) {
                // malformed edge line, skip or handle as needed
                System.out.println("Skipping malformed edge line: " + line);
                continue;
            }

            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            int w = Integer.parseInt(parts[2]);

            if (u < 0 || u >= vertex || v < 0 || v >= vertex) {
                System.out.println("Skipping edge with invalid vertex index: " + line);
                continue;
            }

            Adj.get(u).add(new Edge(v, w));
            Adj.get(v).add(new Edge(u, w));
            edgesRead++;
        }

        return Adj;
    }

    public static void main(String[] args) throws IOException {
        try (BufferedReader in = new BufferedReader(new FileReader("graph.txt"))) {
            String line;

            // Read first non-empty line: vertex count.txt
            do {
                line = in.readLine();
                if (line == null) {
                    throw new IOException("Unexpected end of file while reading vertex count.txt.");
                }
                line = line.trim();
            } while (line.isEmpty());
            int vertex = Integer.parseInt(line);

            // Read next non-empty line: edge count.txt
            do {
                line = in.readLine();
                if (line == null) {
                    throw new IOException("Unexpected end of file while reading edge count.txt.");
                }
                line = line.trim();
            } while (line.isEmpty());
            int edge = Integer.parseInt(line);

            List<List<Edge>> adj = createGraph(vertex, edge, in);
            prims(adj, vertex);
        }
    }
}