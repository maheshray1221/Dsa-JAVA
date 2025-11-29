import java.net.SocketTimeoutException;
import java.util.*;
public class BST {
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         public Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert(Node root , int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if (root.data > val) {
//           root.left = insert(root.left, val);     
//         }else{
        
//             root.right = insert(root.right , val);
//         }
//         return root;
        
//     }
//     public static void InOrder(Node root){
//         if(root == null){
//             return;
//         }
//         InOrder(root.left);
//         System.out.print(root.data + " ");
//         InOrder(root.right);
//     }
//     public static boolean Search(Node root , int key){
//         if(root == null){
//            return false;
//         }
//         if(root.data == key){
//             return true;
//         }
//         if(root.data > key){
//           return Search(root.left, key);
//         }else{
      
//             return Search(root.right, key);
//         }
//     }
//     public static Node delete(Node root , int val){
//         // find the val
//        if(root.data > val){
//         root.left = delete(root.left, val);
//        }
//        else if(root.data < val){
//         root.right = delete(root.right , val);
//        }else{
//         // root.data == val
//         //case 1 No child
//         if(root.left == null && root.right == null){
//           return null;
//         }
//         //case 2 one Child
//         if(root.left == null){
//           return root.right;
//         }else if(root.right == null){
//             return root.left;
//         }
//         // case 3 Two child
//        Node IS =  findInorderSuccessor(root.right);
//        root.data = IS.data;
//        root.right = delete(root.right,IS.data);
//        }
//        return root;
//     }
//     public static Node findInorderSuccessor(Node root){
//         while(root.left != null){
//             root = root.left;
//         }
//         return root;
//     }
//     public static void PrintRange(Node root, int k1, int k2){
//         if (root == null) {
//             return;
//         }
//         if(k1<=root.data && k2<=root.data){
//             PrintRange(root.left, k1, k2);
           
//         }else if (k1>=root.data && k2>=root.data) {
//             PrintRange(root.right, k1, k2);
//         }else{
//             PrintRange(root.left, k1, k2);
//             System.out.print(root.data+" ");
//             PrintRange(root.right, k1, k2);
//         }
//     }
//     public static void print(ArrayList<Integer>path){
//         for(int i=0; i<path.size(); i++){
//             System.out.print(path.get(i)+"->");
//         }
//         System.out.println();
//     }
//     public static void printPath(Node root, ArrayList<Integer>path){
//        if (root == null) {
//         return;
//        }
//         path.add(root.data);
//         if (root.left == null && root.right == null) {
//             print(path);
//         }
//         printPath(root.left, path);
//         printPath(root.right, path);
//         path.remove(path.size()-1);
//     }
//     public static boolean isValidBST(Node root, Node min, Node max){
//         if (root == null) {
//             return true;
//         }
//         if (min != null && root.data <= min.data) {
//             return false;
//         }
//         else if (max != null && root.data >= max.data) {
//             return false;
//         }
//         return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
//     }
//     public static void main(String arg[]){
//         int values[]  = {1,1,1};
//         Node root = null;
//         for(int i = 0; i<values.length; i++){
//             root = insert(root, values[i]);
//         }
//         InOrder(root);
//         System.out.println();
//        if (isValidBST(root, null, null)) {
//           System.out.println("Valid");
//        }else{
//         System.out.println("Not Valid");
//        }
//     }
// }
// static class Node{
//     int data; 
//     Node left;
//     Node right;
//     public Node(int data){
//         this.data = data;
//         this.left = null;
//         this.right = null;
//     }

// }
// public static Node CreateMirror(Node root){
//     if (root == null) {
//         return null;
//     }
//     Node leftMirror = CreateMirror(root.left);
//     Node rightMirror = CreateMirror(root.right);
//     root.left = rightMirror;
//     root.right = leftMirror;
//     return root;
// }
// public static void preOrder(Node root){
//     if (root == null) {
//         return;
//     }
//     System.out.print(root.data+" ");
//     preOrder(root.left);
//     preOrder(root.right);
// }
// public static void main(String[] args) {
//     Node root = new Node(8);
//     root.left = new Node(5);
//     root.right = new Node(10);
//     root.left.left = new Node(3);
//     root.left.right = new Node (6);
//     root.right.right = new Node(11);
//    root =  CreateMirror(root);
//     preOrder(root);
// }
// ---------------------BST part-2 ---------------------------------
static class Node {
    int data ;
    Node left;
    Node right;
    public Node(int data){
        this.data = data;
    }
}
// ------------------- Create Balenced BST -----------------------------
// public static Node CreatBalencedBST(int arr[], int st, int end){
//     if (st>end) {
//         return null;
//     }
//     int mid = (st+end)/2;
//     Node root = new Node(arr[mid]);
//     root.left = CreatBalencedBST(arr, st, mid-1);
//     root.right = CreatBalencedBST(arr, mid+1, end);
//     return root;
// }
// public static void preOrder(Node root){
//     if (root == null) {
//         return;
//     }
//     System.out.print(root.data+" ");
//     preOrder(root.left);
//     preOrder(root.right);
// }
// ---------------- Convert BST to Balenced BST -----------------------
// public static void GetInOrder(Node root, ArrayList<Integer>inoder){
//     if (root == null) {
//         return;
//     }
//     GetInOrder(root.left, inoder);
//     inoder.add(root.data);
//     GetInOrder(root.right, inoder);
   
// }
// public static Node CreateBST(ArrayList<Integer>inoder, int st, int end){
//     if (st>end) {
//         return null;
//     }
//     int mid = (st+end)/2;
//     Node root = new Node(inoder.get(mid));
//     root.left = CreateBST(inoder, st, mid-1);
//     root.right = CreateBST(inoder, mid+1, end);
//     return root;
// }
// public static Node ConvertBalencedBST( Node root){
//   //  inOrder sequence
//   ArrayList<Integer>inoder = new ArrayList<>();
//   GetInOrder(root, inoder);
//   // inOrder sequence -> Balenced BST
//   root = CreateBST(inoder, 0, inoder.size()-1);
//   return root;
// }
// public static void preOrder(Node root){
//     if (root == null) {
//         return;
//     }
//     System.out.print(root.data+" ");
//     preOrder(root.left);
//     preOrder(root.right);
// }
// ------------------ Largest BST --------------------------------
// static class Info{
//     boolean isBST;
//     int size; 
//     int min;
//     int max;
//     public Info(boolean isBST, int size, int min, int max){
//         this.isBST = isBST;
//         this.size = size;
//         this.min = min;
//         this.max = max;
//     }
// }
// static int maxSize = 0;
// public static Info LargestBSt(Node root){
//   if (root == null) {
//     return new Info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
//   }
//   Info leftinfo = LargestBSt(root.left);
//   Info rightinfo = LargestBSt(root.right);
//   int size = leftinfo.size + rightinfo.size+1;
//   int min = Math.min(root.data,Math.min(leftinfo.min, rightinfo.min));
//   int max = Math.max(root.data,Math.max(leftinfo.max, rightinfo.max));
//   // BST condition chesk
//   if (root.data<= leftinfo.max || root.data >= rightinfo.min) {
//     return new Info(false, size, min, max);

//   }
//   if (leftinfo.isBST && rightinfo.isBST) {
//     maxSize = Math.max(maxSize, size);
//     return new Info(true, size, min, max);
//   }
//   return new Info(false, size, min, max);
// }
// --------------- Merge BST -----------------
public static void GetInorder(Node root , ArrayList<Integer>arr){
  if (root == null) {
    return;
  }
  GetInorder(root.left, arr);
  arr.add(root.data);
  GetInorder(root.right, arr);

}
public static Node CreateBST(ArrayList<Integer>list, int st, int end){
    if (st>end) {
        return null;
    }
    int mid = (st+end)/2;
    Node root = new Node(list.get(mid));
    root.left = CreateBST(list, st, mid-1);
    root.right = CreateBST(list, mid+1, end);
    return root;
}
public static Node MergeBSTs(Node root1, Node root2){
    // get inorder
    ArrayList<Integer>arr1 = new ArrayList<>();
    GetInorder(root1, arr1);

    ArrayList<Integer>arr2 = new ArrayList<>();
    GetInorder(root2, arr2);
    // Merge
    int i=0; int j=0;
    ArrayList<Integer>finalarr = new ArrayList<>();
    while (i<arr1.size() && j<arr2.size()) {
        if (arr1.get(i)<=arr2.get(j)) {
            finalarr.add(arr1.get(i));
            i++;
        }else{
            finalarr.add(arr2.get(j));
            j++;
        }
    }
    while (i<arr1.size()) {
        finalarr.add(arr1.get(i));
        i++;
    }
    while (j<arr2.size()) {
        finalarr.add(arr2.get(j));
        j++;
    }
    // sorted ArrList -> Balenced BST
    return CreateBST(finalarr, 0, finalarr.size()-1);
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
    Node root1 = new Node(2);
    root1.left = new Node(1);
    root1.right = new Node(4); 

    Node root2 = new Node(9);
    root2.left = new Node(3);
    root2.right = new Node(12);

   Node root = MergeBSTs(root1, root2);
    preOrder(root);
}
}
// static class info{
//     boolean isBST;
//     int size;
//     int min;
//     int max;
//     public info(boolean isBST, int size, int min, int max){
//         this.isBST = isBST;
//         this.size = size;
//         this.min = min;
//         this.max = max;
//     }
// }
// static int maxSize = 0;
// public static info LargestBSt(Node root){
//     if (root == null) {
//         return new info(true, 0, Integer.MAX_VALUE, Integer.MIN_VALUE);
//     }
//     info leftinfo = LargestBSt(root.left);
//     info rightinfo = LargestBSt(root.right);
//     int size = leftinfo.size+rightinfo.size+1;
//     int min = Math.min(root.data, Math.min(leftinfo.min, rightinfo.min));
//     int max = Math.max(root.data, Math.max(leftinfo.max, rightinfo.max));
// // check BST condition
//     if (root.data <= leftinfo.max || root.data >= rightinfo.min ) {
//         return new info(false, size, min, max);
//     }
//     if (leftinfo.isBST && rightinfo.isBST) {
//         maxSize = Math.max(maxSize, size);
//         return new info(true, size, min, max);
//     }
//     return new info(false, size, min, max);
// }
// public static void main(String[] args) {
//    Node root = new Node(50);
//    root.left = new Node(30);
//    root.left.right = new Node(20);

//    root.right = new Node(60);
//    root.right.left = new Node(45);
//    root.right.right = new Node(70);
//    root.right.right.left = new Node(65);
//    root.right.right.right = new Node(80);
//    info Info  =LargestBSt(root);
//    System.out.println("Largest BST size = "+maxSize);
// }
// }