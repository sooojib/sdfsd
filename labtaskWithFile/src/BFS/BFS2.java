
package BFS;

import java.util.*;
import java.io.*;

class BFS2 {

    static class Vertex {
        String color;      // "WHITE", "GRAY", "BLACK"
        int dist;          // distance from source
        Integer parent;    // predecessor (null = NIL)

        Vertex() {
            color = "WHITE";
            dist = Integer.MAX_VALUE;
            parent = null;
        }
    }

    static void bfs(int n, List<Integer>[] adj, int s) {
        Vertex[] vtx = new Vertex[n];
        for (int i = 0; i < n; i++) vtx[i] = new Vertex();

        vtx[s].color = "GRAY";
        vtx[s].dist = 0;
        vtx[s].parent = null;

        Queue<Integer> q = new LinkedList<>();
        q.add(s);

        List<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : adj[u]) {
                if (vtx[v].color.equals("WHITE")) {
                    vtx[v].color = "GRAY";
                    vtx[v].dist = vtx[u].dist + 1;
                    vtx[v].parent = u;
                    q.add(v);
                }
            }
            vtx[u].color = "BLACK";
        }

        String[] lbl = {"s", "r", "t", "u", "v", "w", "x", "y", "z", "q"};

        // traversal order
        for (int i = 0; i < order.size(); i++) {
            System.out.print(lbl[order.get(i)]+" ");
        }
        System.out.println();

        // per-vertex data
        for (int i = 0; i < n; i++) {
            String d = (vtx[i].dist == Integer.MAX_VALUE) ? "∞" : String.valueOf(vtx[i].dist);
            String p = (vtx[i].parent == null) ? "NIL" : lbl[vtx[i].parent];
            System.out.println("Vertex " + lbl[i] +
                    ": distance = " + d +
                    ", predecessor = " + p );
        }
    }

    public static void main(String[] args) throws IOException {
        // hardcoded file name; change path if needed
//        final String FILE_NAME = "graphbfs.txt";

        BufferedReader br = new BufferedReader(new FileReader("graphbfs.txt"));
        String line = br.readLine();
        if (line == null) {
            br.close();
            return;
        }

        String[] first = line.trim().split("\\s+");
        int n = Integer.parseInt(first[0]);
        int m = Integer.parseInt(first[1]);

//        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            line = br.readLine();
            if (line == null) break;
            String[] parts = line.trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            adj[u].add(v);
            adj[v].add(u);   // undirected
        }
        br.close();

        bfs(n, adj, 0);      // source 0 = 's'
    }
}