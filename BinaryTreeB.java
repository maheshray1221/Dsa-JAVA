import java.util.LinkedList;
import java.util.*;

public class BinaryTreeB {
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

    static int indx = -1;

    // static class BinaryTree{
    public static Node buildTree(int nodes[]) {
        indx++;
        if (nodes[indx] == -1) {
            return null;
        }
        Node newNode = new Node(nodes[indx]);
        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);
        return newNode;
    }
    // public static void preOder(Node root){
    // if (root == null) {
    // System.out.print(-1+" ,");
    // return;
    // }
    // System.out.print(root.data+" ");
    // preOder(root.left);
    // preOder(root.right);
    // }
    // public static void InOrder(Node root){
    // if(root == null){
    // System.out.print(-1+" , ");
    // return;
    // }
    // InOrder(root.left);
    // System.out.print(root.data+" ");
    // InOrder(root.right);
    // }
    // public static void postOrder(Node root){
    // if ( root == null) {
    // return;
    // }
    // postOrder(root.left);
    // postOrder(root.right);
    // System.out.print(root.data+" ");
    // }

    // public static void LevelOrder(Node root){
    // Queue<Node>q = new LinkedList<>();
    // if(root == null){
    // return;
    // }
    // q.add(root);
    // q.add(null);
    // while (!q.isEmpty()) {
    // Node currNode = q.remove();
    // if(currNode == null){
    // System.out.println();

    // if(q.isEmpty()){
    // break;
    // }else{
    // q.add(null);
    // }

    // }else{
    // System.out.print(currNode.data+" ");
    // if(currNode.left != null){
    // q.add(currNode.left);

    // }if(currNode.right != null){
    // q.add(currNode.right);
    // }
    // }
    // }
    // }
    // public static int Height(Node root){
    // if( root == null){
    // return 0;
    // }
    // int lh = Height(root.left);
    // int rh = Height(root.right);
    // return Math.max(lh, rh)+1;
    // }
    // public static int totalCount(Node root){
    // if( root == null){
    // return 0;

    // }
    // int lc = totalCount(root.left);
    // int rc = totalCount(root.right);
    // return lc+rc+1;
    // }
    // public static int SumOfNodeData(Node root){
    // if(root == null){
    // return 0;
    // }
    // int leftSum = SumOfNodeData(root.left);
    // int rightSum = SumOfNodeData(root.right);
    // return leftSum+rightSum+root.data;
    // }
    // public static int Diameter(Node root){
    // if(root == null){
    // return 0;
    // }
    // int lh = Height(root.left);
    // int lDiam = Diameter(root.left);
    // int rh = Height(root.right);
    // int rDiam = Diameter(root.right);
    // int selfDiam = lh+rh+1;
    // return Math.max(selfDiam,Math.max(lDiam,rDiam));
    // }
    // static class Info{
    // int diam;
    // int Ht;

    // public Info(int diam, int Ht){
    // this.diam = diam;
    // this.Ht = Ht;
    // }
    // }
    // public static Info Diameter2(Node root){
    // if(root == null){
    // return new Info(0,0);
    // }
    // Info leftInfo = Diameter2(root.left);
    // Info rightInfo = Diameter2(root.right);
    // int FinalDiam = Math.max(Math.max(leftInfo.diam, rightInfo.diam),
    // leftInfo.Ht+rightInfo.Ht+1);
    // int Height = Math.max(leftInfo.Ht, rightInfo.Ht)+1;
    // return new Info(FinalDiam, Height);
    // }
    // public static boolean isIdentical(Node root, Node subroot){
    // if(root == null && subroot == null){
    // return true;
    // }
    // else if (root == null || subroot == null || root.data != subroot.data) {
    // return false;
    // }
    // if(!isIdentical(root.left, subroot.left)){
    // return false;
    // }
    // if (!isIdentical(root.right, subroot.right)) {
    // return false;
    // }
    // return true;
    // }
    // public static boolean isSubTree(Node root, Node subroot){
    // if(root == null){
    // return false;
    // }
    // if(root.data == subroot.data){
    // if(isIdentical(root , subroot)){
    // return true;
    // }
    // }
    // return isSubTree(root.left, subroot) || isSubTree(root.right, subroot);
    // }
    static class Info {
        Node node;
        int hd;

        public Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void topView(Node root) {
        // level traversal
        Queue<Info>q = new LinkedList<>();
        HashMap <Integer,Node> map = new HashMap<>();
        int min = 0, max = 0;
        q.add(new Info(root, 0));
        q.add(null);
        while(!q.isEmpty()){
            Info curr = q.remove();
            if (curr == null) {
                if(q.isEmpty()){
                    break;
                }else{
                    q.add(null);
                }
            }else{
                if(!map.containsKey(curr.hd)){
                    map.put(curr.hd, curr.node);
                }
                if(curr.node.left != null){
                    q.add(new Info(curr.node.left , curr.hd-1));
                    min  = Math.min(min,curr.hd-1);
                }
                if(curr.node.right != null){
                    q.add(new Info(curr.node.right , curr.hd+1));
                    max = Math.max(max,curr.hd+1);
                }
            }
        }
        for(int i=min; i<=max; i++){
            System.out.print(map.get(i).data+" ");
        }
        System.out.println();
    } //-------------- k th level (Recursion)  -------------
    public static void kLevel (Node root, int level, int k){
        if (root == null) {
            return;
        }
        if (level == k) {
            System.out.print(root.data+" ");
        }
        kLevel(root.left, level+1, k);
        kLevel(root.right, level+1, k);
    }
    // -------------------- k th level (Itreation) -------------
    
    // ------------------->  L C A  <-----------------------
    public static boolean getpath(Node root, ArrayList<Node>path, int n){
        if(root == null){
            return false;
        }
        path.add(root);
        if(root.data == n){
          return true;
        }
        boolean foundleft = getpath(root.left, path, n);
        boolean foundright = getpath(root.right, path, n);
        if(foundleft || foundright){
            return true;
        }
        path.remove(path.size()-1);
        return false;
    }
    public static Node Lca(Node root, int n1, int n2){
        ArrayList<Node>path1 = new ArrayList<>();
        ArrayList<Node>path2 = new ArrayList<>();

        getpath(root,path1,n1);
        getpath(root,path2,n2);
  
        int i=0;
        for(;i<path1.size() && i<path2.size(); i++){
            if(path1.get(i) != path2.get(i)){
                break;
            }
        }
        Node lca = path1.get(i-1);
        return lca;
    }
    // Approach
    public static Node Lca2(Node root, int n1, int n2){
        if (root== null || root.data == n1 || root.data == n2) {
            return root;
        }
        Node leftLca = Lca2(root.left, n1, n2);
        Node rightLca = Lca2(root.right, n1, n2);
        if(rightLca == null){
            return leftLca;
        }
        if(leftLca == null){
            return rightLca;
        }
        return root;
    }
    //------------ Minimum Distance between Two Nodes ---------------------
    public static int lcaDist(Node root , int n){
        if(root == null){
            return -1;

        }
        if(root.data == n){
            return 0;
        }
        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if(leftDist == -1 && rightDist == -1){
           return -1;
        }
        else if(leftDist == -1){
            return rightDist+1;
        }else{
            return leftDist +1;
        }
    }
    public static int minDist(Node root, int n1, int n2){
        Node lca = Lca2(root, n1, n2);
        int Dist1 = lcaDist(lca, n1);
        int Dist2 = lcaDist(lca, n2);
        return Dist1+Dist2;
    }
    public static int KthAncestor(Node root , int node, int k){
        if (root == null) {
            return -1;
        }
        if (root.data == node) {
            return 0;
        }
        int leftDist = KthAncestor(root.left, node, k);
        int rightDist = KthAncestor(root.right, node, k);
        if (leftDist == -1 && rightDist == -1) {
            return -1;
        }
        int max = Math.max(leftDist, rightDist);
        if (max+1 == k) {
            System.out.println(root.data);
        }
        return max+1;
    }
    public static int Transform(Node root){
        if (root == null) {
            return 0;
        }
        int leftchild = Transform(root.left);
        int rightchild = Transform(root.right);
        int data = root.data;
        int newleft = root.left == null?0:root.left.data;
        int newright = root.right == null?0:root.right.data;
        root .data = newleft+leftchild+newright+rightchild;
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
        /*
          * 1
         * / \
       * 2     3
      * / \   / \
     * 4   5  6  7
     */
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
       Transform(root);
       preOrder(root);
        //    KthAncestor(root, 5, 2);
       //System.out.println(minDist(root, 3, 7));
        // // // subTree
        // // // 2
        // // // / \
        // // // 4 5

        // // Node subroot = new Node(2);
        // // //subroot.left = new Node(4);
        // // subroot.right = new Node(5);
        // // System.out.println(isSubTree(root, subroot));
    }

}