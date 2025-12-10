package DFS;

import java.util.*;
import java.io.*;

class DFS_s {

    static int time;
    static List<Integer> dfsOrder = new ArrayList<>();

    static class Vertex {
        String color;          // "WHITE", "GRAY", "BLACK"
        int discoveryTime;
        int finishingTime;
        Integer parent;        // index, null = NIL

        Vertex() {
            color = "WHITE";
            parent = null;
            discoveryTime = 0;
            finishingTime = 0;
        }
    }

    static void dfsVisit(int u, ArrayList<ArrayList<Integer>> adj, Vertex[] vtx) {
        time++;
        vtx[u].discoveryTime = time;
        vtx[u].color = "GRAY";
        dfsOrder.add(u);

        for (int v : adj.get(u)) {
            if (vtx[v].color.equals("WHITE")) {
                vtx[v].parent = u;
                dfsVisit(v, adj, vtx);
            }
        }

        vtx[u].color = "BLACK";
        time++;
        vtx[u].finishingTime = time;
    }

    static void dfs(int n, ArrayList<ArrayList<Integer>> adj) {
        Vertex[] vtx = new Vertex[n];
        for (int i = 0; i < n; i++) vtx[i] = new Vertex();

        time = 0;
        dfsOrder.clear();

        for (int u = 0; u < n; u++) {
            if (vtx[u].color.equals("WHITE")) {
                dfsVisit(u, adj, vtx);
            }
        }

        String[] labels = {"s", "r", "t", "u", "v", "w", "x", "y", "z", "q"};

        // traversal order
        for (int i = 0; i < dfsOrder.size(); i++) {
            int idx = dfsOrder.get(i);
            System.out.print(labels[idx]+" ");
        }
        System.out.println();
        // per-vertex info
        for (int i = 0; i < n; i++) {
            String parentLabel;
            if (vtx[i].parent == null) {
                parentLabel = "NIL";
            } else {
                parentLabel = labels[vtx[i].parent];
            }
            System.out.println(
                    "Vertex " + labels[i] +
                            ": discovery = " + vtx[i].discoveryTime +
                            ", finish = " + vtx[i].finishingTime +
                            ", parent = " + parentLabel
            );
        }
    }

    public static void main(String[] args) throws IOException {
        final String FILE_NAME = "graphbfs.txt";

        BufferedReader br=new BufferedReader(new FileReader(FILE_NAME));
        String line = br.readLine();
        if (line == null) {
            br.close();
            return;
        }

        String[] first = line.trim().split("\\s+");
        int n = Integer.parseInt(first[0]);
        int m = Integer.parseInt(first[1]);

//        @SuppressWarnings("unchecked")
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        // undirected edges from file
        for (int i = 0; i < m; i++) {
            line = br.readLine();
            if (line == null) break;
            String[] parts = line.trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        br.close();

        dfs(n, adj);
    }
}
