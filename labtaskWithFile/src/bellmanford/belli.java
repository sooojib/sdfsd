package bellmanford;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;


public class belli {
    static int nvert;
    static int[] dist;
    static int[] parent;
    static int INF=Integer.MAX_VALUE;

    static class Edge{
        int to,weight;
        Edge(int to,int weight){
            this.to=to;
            this.weight=weight;
        }
    }

    static ArrayList<ArrayList<Edge>> adj(int n, int m, BufferedReader br)throws IOException {
        ArrayList<ArrayList<Edge>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<m;i++){
            String line=br.readLine();
            if(line==null || line.isEmpty()){
                break;
            }
            String[] parts=line.split("\\s+");
            int u=Integer.parseInt(parts[0]);
            int v=Integer.parseInt(parts[1]);
            int w=Integer.parseInt(parts[2]);
            adj.get(u).add(new Edge(v,w));
        }
        return adj;
    }

      public static void bellmanford(int n,int s,ArrayList<ArrayList<Edge>> adj){
        nvert=n;
        dist=new int[n];
        parent=new int[n];
        Arrays.fill(dist,INF);
        Arrays.fill(parent,-1);
        dist[s]=0;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<nvert;j++){
                for(Edge e:adj.get(j)){
                    if(dist[j]+e.weight<dist[e.to]){
                        dist[e.to]=dist[j]+e.weight;
                        parent[e.to]=j;
                    }
                }
            }
        }

        for(int i=0;i<nvert;i++){
            for(Edge e:adj.get(i)){
                if(dist[i]+e.weight<dist[e.to]){
                    System.out.println("Negative cycle detected");
                    return;
                }
            }
        }
          System.out.println("No negative cycle detected");
          System.out.println();
    }

    public static void print(int s){
        System.out.println("Vetex\tDistance\tParent");
        for(int i=0;i<nvert;i++){
            System.out.print(i+"\t\t"+dist[i]+"\t\t\t");
            if(parent[i]==-1){
                System.out.print("NULL");
            }else{
                System.out.print(parent[i]);
            }
            System.out.println();

        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new FileReader("Graph1.txt"));
        String line=br.readLine();
        String[] parts=line.split("\\s+");
        int n=Integer.parseInt(parts[0]);
        String line2=br.readLine();
        String[] parts2=line2.split("\\s+");
        int m=Integer.parseInt(parts2[0]);
        ArrayList<ArrayList<Edge>> adj=adj(n,m,br);
        String line1= br.readLine();
        String[] parts1=line1.split("\\s+");
        int s=Integer.parseInt(parts1[0]);
        bellmanford(n,s,adj);
        print(s);
    }
}
