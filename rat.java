import java.util.*;
import java.util.LinkedList;

import javax.sound.midi.Soundbank;

// // rat in maze
public class rat {
  static class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }

  //static class BinaryTree {
    static int indx = -1;

    public static Node BuildTree(int nodes[]) {
      indx++;
      if (nodes[indx] == -1) {
        return null;
      }
      Node newNode = new Node(nodes[indx]);
      newNode.left = BuildTree(nodes);
      newNode.right = BuildTree(nodes);
      return newNode;
    }

    public static void preOrder(Node root) {
      if (root == null) {
        return;

      }
      System.out.print(root.data + " ");
      preOrder(root.left);
      preOrder(root.right);

    }

    public static void InOrder(Node root) {
      if (root == null) {
        return;
      }
      InOrder(root.left);
      System.out.print(root.data + " ");
      InOrder(root.right);
    }

    public static void postOrder(Node root) {
      if (root == null) {
        return;

      }
      postOrder(root.left);
      postOrder(root.right);
      System.out.print(root.data + " ");
    }

    public static void LevelOrder(Node root) {
      if (root == null) {
        return;
      }
      Queue<Node> q = new LinkedList<>();
      q.add(root);
      q.add(null);
      while (!q.isEmpty()) {
        Node currNode = q.remove();
        if (currNode == null) {
          System.out.println();
          if (q.isEmpty()) {
            break;
          } else {
            q.add(null);
          }

        } else {
          System.out.print(currNode.data + " ");
          if (currNode.left != null) {
            q.add(currNode.left);
          }
          if (currNode.right != null) {
            q.add(currNode.right);
          }
        }
      }
    }
  public static int SumofNode(Node root){
    if(root == null){
      return 0;
    }
    int lSum = SumofNode(root.left);
    int rSum = SumofNode(root.right);
    return (lSum+rSum)+root.data;
  }
   // ------------- Height ----------------------
   public  static int Height(Node root){
     if(root == null){
      return 0;
     }
     int lHt = Height(root.left);
     int rHt = Height(root.right);
     return Math.max(lHt, rHt)+1;
   }
  public static void main(String[] args) {
   Node root = new Node(1);
   root.left = new Node(2);
      root.right = new Node(3);
      root.left.left = new Node(4);
      root.left.right = new Node(5);
      root.right.left = new Node(6);
      root.right.right = new Node(7);
      System.out.println(Height(root));
  }
}
// }
// public static boolean iSSafe(int maze[][] , int x , int y){
// int n = maze.length;
// if(x>=0 && y>=0 && x<n && y<n && maze[x][y]==1){
// return true;
// }
// return false;

// }
// public static boolean TheMaze(int maze[][], int x, int y , int newMaze[][] ){
// // base case
// if(x == maze.length-1 && y == maze.length-1 && maze[x][y] == 1){
// newMaze [x][y] = 1;
// return true;
// }
// // Recursion
// if(iSSafe(maze, x, y)){
// newMaze[x][y] = 1;
// // down - x,y+1
// if(TheMaze(maze,x, y+1, newMaze)){
// return true;
// }
// // right - x+1,y
// if(TheMaze(maze, x+1, y, newMaze)){
// return true;
// }

// newMaze [x][y] = 0; // backtraking
// return false;
// }
// return false;
// }
// public static void printMaze(int newMaze[][]){
// for(int i = 0; i<newMaze.length; i++){
// for(int j = 0; j<newMaze.length; j++){
// System.out.print(" "+newMaze[i][j] + " ");
// }
// System.out.println();
// }
// }
// public static boolean solvemaze(int maze[][]){
// int n = maze.length;
// int newMaze[][] = new int [n][n];
// if(TheMaze(maze, 0, 0, newMaze)==false){
// System.out.println("Solution do not exists");
// return false;
// }
// printMaze(newMaze);
// return true;
// }
// }