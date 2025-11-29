import java.util.*;
import java.util.LinkedList;
import java.util.ArrayList;
public class Graph {
         static class Edge{
            int src;
            int dest;
            //int wt;
            public Edge(int s, int d){
                this.src = s;
                this.dest = d;
               // this.wt = w;
            }
         }    
         // static void creatGraph(ArrayList<Edge> graph[]){
         //    for(int i=0; i<graph.length; i++){
         //       graph[i] = new ArrayList<>();
         //      }

         //      // 0th vertex
         //      graph[0].add(new Edge(0,1,1));
         //      graph[2].add(new Edge(0,2,1));
             
         //      // 1st vertex
         //      graph[1].add(new Edge(1,0,1));
         //      graph[1].add(new Edge(1,3,1));
              
      
         //      // 2nd vertex
         //      graph[2].add(new Edge(2,0,1));
         //      graph[2].add(new Edge(2,4,1));
            
         //      // 3rd vertex 
         //      graph[3].add(new Edge(3,1,1));
         //      graph[3].add(new Edge(3,4,1));
         //      graph[2].add(new Edge(3,5,1));
             
         //      // 4th vertex 
         //      graph[4].add(new Edge(4,2,1));
         //      graph[2].add(new Edge(4,3,1));
         //      graph[2].add(new Edge(4,5,1));
              
         //     // 5th vertex
         //     graph[2].add(new Edge(5,3,1));
         //     graph[2].add(new Edge(5,4,1));
         //     graph[2].add(new Edge(5, 6, 1));

         //     // 6th vertex
         //     graph[2].add(new Edge(6,5,1));
             
         // }
         // // =================>> BFS treversal <<==================
         // public static void Bfs(ArrayList<Edge>[] graph){
         //    Queue<Integer>q = new LinkedList<>();
         //    boolean vist[] = new boolean[graph.length];
         //    q.add(0);
         //    while (!q.isEmpty()) {
         //       int curr = q.remove();

         //       if (!vist[curr]) {
         //          System.out.print(curr+" ");
         //          vist[curr] = true;
         //          for(int i=0; i<graph[curr].size(); i++){
         //             Edge e = graph[curr].get(i);
         //             q.add(e.dest);
         //          } 
         //       }
         //    }
         // }

         // //===============>  DFS treversal (Recursion) <===========================

         // public static void getDfs(ArrayList<Edge>graph[] , int curr, boolean vis[]){
         //    // visit
         //    System.out.print(curr+" ");
         //    vis[curr] = true;
            
         //       for(int i=0; i<graph[curr].size(); i++){
         //          Edge e = graph[curr].get(i);
         //          if (!vis[e.dest]) {
         //          getDfs(graph, e.dest, vis);
         //       }
         //    }
         // }

         // // ==============>  Has Path(Dfs)  <==================

         // public static boolean HasPath(ArrayList<Edge>graph[], int src, int dest, boolean vis[]){
         //    if (src == dest) {
         //       return true;
         //    }
         //    vis[src] = true;

         //    //find neghibor

         //    for(int i=0; i<graph[src].size(); i++){
         //       Edge e = graph[src].get(i);
            
         //       // e.dest = neghibor
             
         //       if (!vis[e.dest] && HasPath(graph, e.dest, dest, vis)){
         //          return true;
         //       }
         //    }
         //    return false;
         // }
         // public static void main(String arg[]){
         //    int v = 7;
         //    ArrayList<Edge> graph[] = new ArrayList[v];  
         //  creatGraph(graph);
         // System.out.println(HasPath(graph, 0, 5, new boolean[v]));
           
           
         // }


   // ====================>   PART ~ 2  (Graphs)   <===============================
   
   // conected Componanet
   // BFS
   public static void Bfs(ArrayList<Edge>graph[]){
      boolean vis[] = new boolean[graph.length];
      for(int i=0; i<graph.length; i++){
         if(!vis[i]){
            Bfsutill(graph, vis);
         }
      }
      
   }
   public static void Bfsutill(ArrayList<Edge>graph[], boolean vis[]){
      Queue<Integer>q = new LinkedList<>();
      q.add(0);
      while(!q.isEmpty()){
         int curr = q.remove();
         if(!vis[curr]){
            System.out.print(curr+" ");
            vis[curr] = true;
            for(int i = 0; i<graph[curr].size(); i++){
               Edge e = graph[curr].get(i);
               q.add(e.dest);
            }
         }
      }
   }
   public static void Dfs(ArrayList<Edge>graph[]){
      boolean vis[] = new boolean[graph.length];
      for(int i=0; i<graph.length; i++){
         if(!vis[i]){
            Dfsutill(graph, i,vis);
         }
      }
      
   }
    public static void Dfsutill(ArrayList<Edge>graph[] , int curr, boolean vis[]){
            // visit
            System.out.print(curr+" ");
            vis[curr] = true;
            
               for(int i=0; i<graph[curr].size(); i++){
                  Edge e = graph[curr].get(i);
                  if (!vis[e.dest]) {
                  Dfsutill(graph, e.dest, vis);
               }
            }
         }
   public static void Creategraph(ArrayList<Edge>graph[]){
     for(int i = 0; i<graph.length; i++){
      graph[i] = new ArrayList<>();
     }
    // graph[0].add(new Edge(0,0));
     
     //graph[1].add(new Edge(1,0));
   
     graph[2].add(new Edge(2,3));
     
     graph[3].add(new Edge(3,1));
    
     graph[4].add(new Edge(4,0));
     graph[4].add(new Edge(4,1));

     graph[5].add(new Edge(5,0));
     graph[5].add(new Edge(5,2));
    

   }

   // Cycle in graph

   public static boolean Cycledetect(ArrayList<Edge>graph[]){
      boolean vis[] = new boolean[graph.length];
      for(int i=0; i<graph.length; i++){
         if (!vis[i]) {
            if(CycledetectUtill(graph, vis, i, -1)){
               return true;
            }
         }
      }
      return false;
   }
   public static boolean CycledetectUtill(ArrayList<Edge>graph[], boolean vis[] , int curr , int par){
      vis[curr] = true;
      for (int i = 0; i < graph[curr].size(); i++) {
         Edge e = graph[curr].get(i);
         // case 3 
         if (!vis[e.dest]) {
            if(CycledetectUtill(graph, vis, e.dest, curr)){
               return true;
            }
         }
         // case 1
         else if(vis[e.dest] && e.dest != par ){
            return true;
         }
         // case 2 - continue

      }
      return false;
   }
   // ------------------>  Bipartite Graph <----------------------------
   public static boolean Bipartite(ArrayList<Edge>graph[]){
      int col [] = new int [graph.length];
      for(int i=0; i<col.length; i++){
         col[i] = -1; // no color
      }
      Queue<Integer>q = new LinkedList<>();
      for(int i=0; i<graph.length; i++){
         // BFS
         if (col[i]==-1) {
            q.add(i);
            col [i] = 0; // yellow
            while (!q.isEmpty()) {
               int curr = q.remove();
               // find neghbour

               for(int j=0; j<graph[curr].size(); j++){
                  Edge e = graph[curr].get(j);
                  if (col[e.dest] == -1) {
                     int newCol = col[curr] == 0?1:0;
                     col[e.dest] = newCol;
                     q.add(e.dest);
                  }else if(col[e.dest] == col[curr]){
                     return false;
                  }
               }
            }
         }

      }
      return true;
      
   }

   // -----------------> Cycle Detect (In Directed Graph) <-------------------------

   public static boolean isCycle(ArrayList<Edge>graph[]){
      boolean vis[] = new boolean[graph.length];
      boolean stack[] = new boolean[graph.length];
      for(int i = 0; i<graph.length; i++){
         if(!vis[i]){
            if (isCycleUtil(graph, i, vis, stack)) {
               return true;
            }
         }  
      }
      return false;
   }
   public static boolean isCycleUtil(ArrayList<Edge>graph[], int curr, boolean vis[], boolean stack[]){
      
      vis[curr] = true;
      stack[curr] = true;
      // Find Neaghbor
      for(int i=0; i<graph[curr].size(); i++){
         Edge e = graph[curr].get(i);
         if (stack[e.dest]) {
            // is cycle
            return true;
         }
         if (!vis[e.dest] && isCycleUtil(graph, e.dest, vis, stack)) {
            return true;
         }
      }
      stack[curr] = false;
      return false;

   }

   // -------------------> TopoLogical Sort <-------------------------

   public static void TopSort(ArrayList<Edge>graph[]){
      boolean vis[] = new boolean[graph.length];
      Stack<Integer>s = new Stack<>();

      for(int i=0; i<graph.length; i++){
         if(!vis[i]){
            TopSortUtil(graph,i,vis,s);
         }
      }
      while(!s.isEmpty()){
        System.out.print(s.pop()+" ");
      }
   }
   public static void TopSortUtil(ArrayList<Edge>graph[], int curr, boolean vis[], Stack<Integer>s){
   vis[curr] = true;

   for (int i = 0; i < graph[curr].size(); i++) {
      Edge e  = graph[curr].get(i);
      if (!vis[e.dest]) {
         TopSortUtil(graph, e.dest, vis, s);
      }
   }
   s.push(curr);
   }
   public static void main(String[] args) {
      int v = 6;
      ArrayList<Edge>graph[] = new ArrayList[v];
      Creategraph(graph);
      TopSort(graph);
   }
}
