 import java. util.*;
import java.util.LinkedList;

import javax.swing.event.ListDataEvent;

 public class BinaryR{
    static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;

        }
    } 
    static int indx = -1;
    //static class BinaryTree{
        public static Node BuildTree(int nodes[]){
            indx++;
            if(nodes[indx] == -1){
                return null;
            }
            Node newNode = new Node(nodes[indx]);
           newNode.left = BuildTree(nodes);
           newNode.right = BuildTree(nodes);
           return newNode;
        }
        public static void inOrder(Node root){
            if (root == null) {
                return;
            }
           
           inOrder(root.left);
            System.out.print(root.data+" ");
           inOrder(root.right); 
          
        }
       public static void LevelOrder(Node root){
        if (root == null) {
            return;
        }
        Queue<Node>q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                }else{
                    q.add(null);
                }
            }else{
                System.out.print(currNode.data+" ");
                if (currNode.left != null) {
                    q.add(currNode.left);

                }
                if (currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
       }
   // } 
   public static int Height(Node root){
    if (root == null) {
        return 0;
    }
    int LH = Height(root.left);
    int RH = Height(root.right);
    return Math.max(LH, RH)+1;
   }
   public static int CountNode(Node root){
    if (root == null) {
        return 0;
    }
    int LC = CountNode(root.left);
    int RC = CountNode(root.right);
    return LC+RC+1;
   }
   public static int SumofNode(Node root){
    if (root == null) {
        return 0;
    }
    int LS = SumofNode(root.left);
    int RS = SumofNode(root.right);
    return LS+RS+root.data;
   }
   // -----------> Binary Tree part - 2 <-------------
   public static int Diameter(Node root){  // tc = O(n^2)
    if (root == null) {
        return 0;
    }
    int LDiam = Diameter(root.left);
    int RDiam = Diameter(root.right);
    int lh = Height(root.left);
    int rh = Height(root.right);
    
    return Math.max(Math.max(LDiam,RDiam),lh+rh+1);
   }
   static class info{
    int height;
    int DiaMeter;
    info(int height,int DiaMeter){
         this.height = height;
         this.DiaMeter = DiaMeter;
    }
   }
   public static info Diamm(Node root){
    if (root == null) {
        return new info(0,0);
    }
     info leftinfo = Diamm(root.left);
     info rightinfo = Diamm(root.right);
     int finalDiam = Math.max(leftinfo.height + rightinfo.height+1,Math.max(leftinfo.DiaMeter,rightinfo.DiaMeter));
     int height = Math.max(leftinfo.height,rightinfo.height)+1;
    return new info(height, finalDiam);
   }
   public static boolean isIdentical(Node node, Node subroot){
     if (node == null && subroot == null) {
        return true;
     }
     else if (node == null || subroot == null || node.data != subroot.data) {
        return false;
     }
     if (!isIdentical(node.left, subroot.left)) {
        return false;
     }
     if (!isIdentical(node.right, subroot.right)) {
        
     }
     return true;
   }
   public static boolean isSubTree(Node root, Node subroot){
    if (root == null) {
        return false;
    }
    if (root.data == subroot.data) {
        if (isIdentical(root,subroot)) {
            return true;
        }
    }
    return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);
   }


static class Info{
    Node nodes;
    int hd;
    public Info(Node nodes,int hd){
        this.nodes = nodes;
        this.hd = hd;
    }
}
public static void TopView(Node root){
    // level order
    Queue<Info>q = new LinkedList<>();
    HashMap<Integer,Node>map = new HashMap<>();
    int min = 0, max = 0;
    q.add(new Info(root, 0));
    q.add(null);
    while (!q.isEmpty()) {
        Info curr = q.remove();
        if (curr == null) {
            if (q.isEmpty()) {
                break;
            }else{
                q.add(null);
            }
        }else{
            // first time Ocuring
            if (!map.containsKey(curr.hd)) {
                map.put(curr.hd,curr.nodes);
            }
            if (curr.nodes.left != null) {
                q.add(new Info(curr.nodes.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            }
            if (curr.nodes.right != null) {
                q.add(new Info(curr.nodes.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);           
            }
        }
    }
    for (int i = min; i <= max; i++) {
        System.out.print(map.get(i).data+" ");
    }
    System.out.println();
}
  // -----------> Binary Tree part - 3 <-----------------
 public static void Kthlevel(Node root, int level , int k){ // TC = O(n)  
    if (root == null) {
        return ;
    }
    if (level == k) {
        System.out.print(root.data+" ");

    }
    Kthlevel(root.left, level+1, k);
    Kthlevel(root.right, level+1, k);

 }
 public static boolean getpath(Node root, int n, ArrayList<Node>path){
   if (root == null) {
     return false;
   }
    path.add(root);
    if (root.data == n ) {
        return true;
    }
    boolean foundL = getpath(root.left, n, path);
    boolean foundR = getpath(root.right, n, path);
    if (foundL || foundR) {
        return true;
    }
    path.remove(path.size()-1);
    return false;
 }
 public static Node Lca (Node root, int n1, int n2 ){
    ArrayList<Node>path1 = new ArrayList<>();
    ArrayList<Node>path2 = new ArrayList<>();
    getpath(root, n1, path1);
    getpath(root , n2, path2);
    int i = 0;
    for(; i<path1.size() && i<path2.size(); i++){
        if(path1.get(i) != path2.get(i)){
            break;
        }
    }
    Node lca = path1.get(i-1);
    return lca;
 }
 // Approach 2
 public static Node lca(Node root , int n1, int n2){
    if (root == null || root.data == n1 || root.data == n2) {
        return root;
    }
    Node leftlca = lca(root.left, n1, n2); 
    Node rightlca = lca(root.right, n1, n2);
    if (leftlca == null) {
        return rightlca;
    }
    if (rightlca == null) {
        return leftlca;
    }
    return root;
 }
 // minimum Ditaince Between nodea
 public static Node loCA(Node root , int n1, int n2){
    if (root == null || root.data == n1 || root.data == n2) {
        return root;
    }
    Node  leftlca = loCA(root.left, n1, n2);
    Node rightlca = loCA(root.right, n1, n2);
    if (leftlca == null) {
        return rightlca;
    }
    if (rightlca == null) {
        return leftlca;
    }
    return root;
 } 
 public static int lowestDist(Node root , int n){
    if (root == null) {
        return -1;
    }
    if (root.data == n) {
        return 0;
    }
    int leftD = lowestDist(root.left, n);
    int rightD = lowestDist(root.right, n);
    if (leftD == -1 && rightD == -1) {
        return -1;
    }
    else if (leftD == -1) {
        return rightD+1;
    }else {
        return leftD+1;
    }
 }
 public static int minDistaince(Node root , int n1 , int n2){
    Node lca = loCA(root, n1, n2);
    int  D1 = lowestDist(root, n1);
    int D2 = lowestDist(root, n2);
    return D1+D2;
 }
 // Kth Ancestor
 public static int KthAncestor(Node root , int node, int k){
    if (root == null ) {
        return -1;

    }
    if (root.data == node ) {
        return 0;
    }
    int Cheakleft = KthAncestor(root.left, node, k);
    int Cheakright = KthAncestor(root.right, node, k);
    if (Cheakleft == -1 && Cheakright == -1) {
        return -1;
    }
    int max = Math.max(Cheakleft, Cheakright);
    if (max+1 == k) {
        System.out.print(root.data);
    }
    return max+1;
 }
 // transfrom of Sum
 public static int Transform(Node root){
    if (root == null) {
        return 0;
    }
    int leftchild = Transform(root.left);
    int rightchild = Transform(root.right);
    int data = root.data;
    int newleft = root.left == null?0:root.left.data;
    int newright = root.right == null?0:root.right.data;
    root.data = newleft+leftchild+newright+rightchild;
    return data;
 }
 public static void preOrder(Node root){
    if (root == null) {
        return ;

    }
    System.out.print(root.data+" ");
    preOrder(root.left);
    preOrder(root.right);
 }
    public static void main(String[] args) {
       Node root = new Node(1);
       root.left = new Node(2);
       root.right = new Node(3);
       root.left.left = new Node(4);
       root.left.right = new Node(5);
       root.right.left = new Node(6);
       root.right.right = new Node(7);
       Transform(root);
       preOrder(root);
  //  System.out.println(minDistaince(root, 4, 7));
       //    int n1 = 4;
    //    int n2 = 6; 
      
    //    Node subroot = new Node(2);
    //    //subroot.left = new Node(4);
    //    subroot.right = new Node(5);
    // TopView(root);
      //System.out.println(isSubTree(root, subroot));
    }
}
    
        