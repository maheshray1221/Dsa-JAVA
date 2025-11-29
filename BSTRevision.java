import java.util.*;
public class BSTRevision {
   static class Node {
      int data;
      Node left;
      Node right;
      public Node (int data){
        this.data = data;
      }
   }    
   public static Node BuildBST(Node root, int val){
    if(root == null){
        return new Node(val);
    }
    if(root.data > val){
        root.left = BuildBST(root.left, val);
    }else{
        root.right = BuildBST(root.right, val);
    }
    return root;
    
   }
   public static void InOrder(Node root){
    if(root == null){
        return;

    }
    InOrder(root.left);
    System.out.print(root.data+" ");
    InOrder(root.right);
   }
   public static boolean SearchBST(Node root, int key){
    if (root == null) {
        return false;
    }
    if (root.data == key) {
        return true;
    }
    else if (root.data> key) {
        return SearchBST(root.left, key);

    }else{
        return SearchBST(root.right, key);
    }
   }
   public static Node delete(Node root, int val){
    if (root.data > val ) {
        root.left =  delete(root.left, val);
    }else if (root.data < val) {
        root.right = delete(root.right, val);
    }else{
        // root == val
        //case 1 - No child
        if (root.left == null && root.right == null) {
            return null;
        }
        //case 2 - one Child
         if (root.left == null) {
           return root.right; 
        }else if (root.right == null) {
             return root.left;
        }  // case 3 - two child
        // InOrder Successer
        // delete jiska IS nikala hai
        Node IS =  InOrderSuccesser(root.right);
        root.data = IS.data;
        root.right = delete(root.right, IS.data);
    }
    return root;
   }
   public static Node InOrderSuccesser(Node root){
    while (root.left != null) {
        root = root.left;
    }
    return root;
   }
   public static void PrintRange(Node root, int k1, int k2){
    if (root == null) {
        return;
    }
    if (k1 <= root.data && k2 <= root.data) {
        PrintRange(root.left, k1, k2);
    }else if (k1 >= root.data && k2 >= root.data) {
        PrintRange(root.right, k1, k2);
    }else{
        PrintRange(root.left, k1, k2);
        System.out.print(root.data+" ");
        PrintRange(root.right, k1, k2);
    }
   }
   public static void printPath(Node root, ArrayList<Integer>path ){
    if (root == null) {
        return;
    }
    path.add(root.data);
    if (root.left == null && root.right == null) {
      print(path);  

    }
    printPath(root.left, path);
    printPath(root.right, path);
    path.remove(path.size()-1);
   }
   public static void print(ArrayList<Integer>path){
    for(int i= 0; i<path.size(); i++){
        System.out.print(path.get(i)+"-> ");

    }
    System.out.println();
   }
   public static Node Mirror(Node root){
    if (root == null) {
        return null;
    }
    Node leftMirror = Mirror(root.left);
    Node rightMirror = Mirror(root.right);
    root.left = rightMirror;
    root.right = leftMirror;
    return root;
   }
   public static void PreOrder(Node root){
    if (root == null) {
        return;
    }
    System.out.print(root.data+" ");
    PreOrder(root.left);
    PreOrder(root.right);
   }
   public static void main(String arg[]){
    int valus[] = {8,5,3,1,4,6,10,11,14};
    Node root = null;
    for(int i= 0; i<valus.length; i++){
        root = BuildBST(root, valus[i]);
    }
    InOrder(root);
    System.out.println();
  
  Mirror(root);
 PreOrder(root);
}
}
