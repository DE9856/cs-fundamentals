//Develop a program to find the shortest path between vertices using the Bellman-Ford and path vector routing algorithm

import java.util.*;

public class ShortestPathAlgorithm{
  static void BellmanFord(int[][] graph, int n, int src){
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[src]=0;
    
    for(int i=1;i<n;i++)
      for(int u=0;u<n;u++)
        for(int v =0;v<n;v++)
          if(graph[u][v]!=0 && dist[u]!=Integer.MAX_VALUE && dist[u]+graph[u][v]<dist[v])
            dist[v] = dist[u]+graph[u][v];
    
    for(int u=0;u<n;u++)
      for(int v = 0;v<n;v++)
        if(graph[u][v]!=0 && dist[u]!=Integer.MAX_VALUE && dist[u]+graph[u][v] < dist[v]){
          System.out.println("Graph contains negative weight cycle");
          return;
        }
    
    System.out.println("Bellman-Ford Algorithm (Shortest Path from Source "+src+"):");
    for(int i=0;i<n;i++)
      System.out.println("Node "+i+": "+(dist[i]==Integer.MAX_VALUE?"INF":dist[i]));
  }
  
  static void pathVectorRouting(int[][] graph, int n){
    int[][] table = new int[n][n];
    for(int i=0;i<n;i++)
      for(int j =0 ;j<n;j++)
        table[i][j] = (i==j)? 0 :(graph[i][j]!=0 ? graph[i][j] : Integer.MAX_VALUE);
    boolean updated;
    do{
      updated = false;
      for(int i=0;i<n;i++)
        for(int j =0;j<n;j++)
          if(i!=j)
            for(int k=0;k<n;k++)
              if(table[i][k]!=Integer.MAX_VALUE && table[k][j]!=Integer.MAX_VALUE){
                int newd = table[i][k]+table[k][j];
                if(newd<table[i][j]){
                  table[i][j]=newd;
                  updated = true;
                }
              }
    } while(updated);
    System.out.println("\nPath Vector Routing Algorithm (Final Routing Tables):");
    for(int i=0;i<n;i++){
      System.out.println("Routing table for Node "+i+":");
      for(int j=0;j<n;j++)
        System.out.print((table[i][j]==Integer.MAX_VALUE ? "INF" : table[i][j])+" ");
      System.out.println();
    }
  }
  
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of nodes: ");
    int n = sc.nextInt();
    int[][] graph = new int[n][n];
    
    System.out.println("Enter the number of edges: ");
    int edge = sc.nextInt();
    System.out.println("Enter the edges in the format (u,v,weight): ");
    for(int i=0;i<edge;i++){
      int u = sc.nextInt(), v = sc.nextInt(), weight = sc.nextInt();
      graph[u][v] = weight;
    }
    
    System.out.println("Enter the source node for Bellman Ford: ");
    int src = sc.nextInt();
    
    BellmanFord(graph, n, src);
    pathVectorRouting(graph, n);
  }
}
