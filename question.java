import java.util.*;

import javax.sound.sampled.SourceDataLine;
   public class question{
      static class Node{
         int data;
         Node left;
         Node right;
         public Node (int data){
            this.data = data;
            this.left = null;
            this.right = null;
         }
      } 
      public static boolean Univalued(Node root){
         if (root == null) {
            return true;
         }
        if (root.left != null && root.data != root.left.data) {
         return false;
        }
        if (root.right != null && root.data != root.right.data) {
         return false;
        }
        return Univalued(root.left) && Univalued(root.right);
        
      }
      public static Node Mirror(Node root){
         if (root == null) {
            return root;
         }
          Node left = Mirror(root.left);
         Node right = Mirror(root.right);
        root.left = right;
        root.right = left;
         return root;
      }
      public static void preOder(Node root){
         if (root == null) {
            return;

         }
         System.out.print(root.data+" ");
         preOder(root.left);
         preOder(root.right);
      }
      public static void main(String[] args) {
         Node root = new Node(1);
         root.left = new Node(2);
         root.right = new Node(3);
         root.left.left = new Node(4);
         root.left.right = new Node(5);
         root.right.left = new Node(6);
         root.right.right = new Node(7);
         Mirror(root);
         preOder(root);
         //    Univalued(root);
      //    if (Univalued(root)) {
      //    System.out.println("YES");
      //   }else{
      //    System.out.println("No");
      //   }
      }
   }
      //l.*;// import java.uti
// public class question {
//     public static int average(int a,int b,int c){
//         int avg=((a+b+c)/3);
//         return avg;
//     }
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         int c=sc.nextInt();
//         System.out.println("AVERAGE IS");
//         System.out.println(average(+a,b,c));
          
//     }
// }
//  public static boolean iseven(int n){
//     if(n%2==0){
//         return true;
//     } 
//     else{
//         return false;
//     }
// }
 
//     public static void main(String args[]){
//         Scanner sc=new Scanner (System.in);
//         int n=sc.nextInt();
//         if(iseven(n)){
//         System.out.println("IS EVEN\n");
//         }
//         else{
//             System.out.println("IS ODD\n");
//         }
            
//         }
// }
//    public static boolean ispalindrome(int num){
//     int temp=num;
//     int rev=0;
//     while(temp!=0){
//        int rem=temp%10;
//         rev =rev*10+rem;
//         temp=temp/10;
//     }
//     if(num == rev){
//         return true;
//     }
//         return false;
    
//    }
//   public static void main(String args[]){
//     Scanner sc = new Scanner (System.in);
//     int temp=sc.nextInt();
//     if(ispalindrome(temp)){
//         System.out.println("number  "+temp+"  is palindrome");
//     }else{
//         System.out.println("number  "+temp+"  is not palindrome");
//     }
//     }
//   }
// import java.util.*;
// public class question{
//     public static void main (String arg[]){
//     Student s1 = new Student();
//     s1.name = "Mahesh";
//     s1.roll = 231;
//     s1.password = "hema";
//     s1.marks[0]=100;
//     s1.marks[1]=90;
//     s1.marks[2]=70;
//     Student s2=new Student(s1);
//     s2.password = "hema11";
//     for(int i=0; i<=3; i++){
//         System.out.println(s2.marks[i]);
//     }
// }

// }
// class Student{
//     String name ;
//     String password;
//     int roll;
//     int marks[];
//     //copy constructor
//     Student(Student s1){
//         marks = new int[3];
//          this.roll = s1.roll;
//        this.name = s1.name;
//         this.marks = s1.marks;
//     }
   
//     Student (int roll){
//         marks = new int [3];
//         this.roll=roll;
//     }
//     Student(String newname){
//         marks = new int [3];
//         this.name=newname;
  //System.out.println("where are you....");
   

//     public Student() {
//        
// }
//     // public static int avg(int a, int b, int c){
    //     int avrg = ((a+b+c)/3);
    //     System.out.println(avrg);
    //     return avrg;
    // }
    // public static boolean iseven(int n ){
    //     if(n%2==0){
    //         return true;
    //     }else{
    //         return false;
    //     }
    // }
    // public static void main (String arg[]){
    // // avg(3,3,3);
    // Scanner sc = new Scanner (System.in);
    // int n = sc.nextInt();
    // if(iseven(n)){
    //     System.out.println("is a even number");
    // }else{
    //     System.out.println("is a odd number");
    // }
    // }
    // }

    // print the revrse number
//     import java.util.*;
//     public class question{
//       //print the reverse of a number
//       public static void reverse(int n){
//         while (n>0) {
//           int lastDigit = n%10;
//           System.out.print(lastDigit);
//           n = n/10;
//         }
//         System.out.println();
//       }
//       // reverse the number
//       public static void revse(int n){


//         int rev = 0;
//         while(n>0){
//           int last_digit = n%10;
//           rev = (rev * 10)+last_digit;
//           n = n/10;
//         }
//         System.out.println(rev);
//       }
//       // count 7 how much time
//       public static void countof7(int arr[][]){
//         int count = 0;
//         for(int i=0; i<arr.length; i++){
//           for(int j=0; j<arr[0].length; j++){
//             if(arr[i][j]==7){
//               count++;
//             }
//           }
//         }
//         System.out.println(count);
//       }
//       // addd secound row
//       public static void addSecondRow(int num[][]){
       
//        int sum = 0;
//         for(int j=0; j<num[0].length; j++){
//          sum+=num[1][j];
//         }
//         System.out.println(sum);
//       }
//       public static int[][] transpose(int matrix[][]){
//        int row = matrix.length;
//        int col = matrix[0].length;
//        int trans[][] = new int [col][row];
//        for(int i=0; i<row; i++){
//         for(int j=0; j<col; j++){
//           trans[j][i] = matrix[i][j]; 
//         }
//        }
//     return trans;
//     }
//     public static void print(int matrix[][]){
//       for(int i=0; i<matrix.length; i++){
//         for(int j=0; j<matrix[0].length; j++){
//           System.out.print(matrix[i][j]+" ");
//     }
//     System.out.println();
//   }
// }
//     public static void main(String[] args) {
//       int matrix[][] = {{2,3,7},{5,6,7}};
//       print(matrix);
//       print(transpose(matrix));
//     }
//     }
//  //addSecondRow(num);
//        //countof7(arr);
//         //revse(4321) ;      
//         //revers e(1234);
//     //   public static void main(String arg[]){
//     //     int n = 12345;
//     //     while(n>0){
//     //       int lastD = n%10;
//     //       System.out.print(lastD+" ");
//     //     /// remove
//     //     n = n/10;
//     //     }
        
//     //   }
//     // }
//  // reverse a given number

// //  public static void main(String arg[]){
// //  int rev = 0;  int n = 12345;
// //   while(n>0){
// //     int lastD = n%10;
   
// //     rev = (rev*10)+lastD;
  
// //    n = n/10;
// //   }

// //  System.out.println(rev);
// // }
// //     }

//     public static void printArr(int arr[]){
//       for(int i=0; i<arr.length; i++){
//         System.out.print(arr[i]+" ");
//     }
//     System.out.println();
// }
   
//     public static void mergesort(int arr[], int si, int ei ){
//        // base case
//        if(si>=ei){
//         return;
//        }
//        int mid = si+(ei-si)/2;
//         mergesort(arr, si,mid);// left part
//         mergesort(arr , mid+1, ei); // right part
//         merge(arr , si, mid, ei);

//     }
//     public static void merge(int arr[], int si, int mid, int ei){
//      int temp[] = new int[ei-si+1];
//      int i = si;// itration for left part
//      int j = mid+1;// itration for right part
//      int k = 0;// iteration for temp
//      // compresion
//      while(i<= mid && j<= ei){
//         if(arr[i]<arr[j]){
//             temp[k] = arr[i];
//             i++;
//         }else{
//              temp [k] = arr[j];
//              j++;
//         }
//         k++;
//      }
//      // bacha hua left part
//      while(i<=mid){
//         temp[k++] = arr[i++];
//      }
//      // bacha hua right part
//      while(j<=ei){
//         temp[k++] = arr [j++];
//      } 
//      // copy of temp to orginal arr 
//      for(k=0 , i=si; k<=temp.length-1; k++,i++){
//         arr[i] = temp[k];
//      }
//     }

//     public static void main(String arg[]){
//         int arr [] = {6, 3, 9, 5, 2, 8};
//         mergesort(arr, 0,arr.length-1);
//        printArr(arr);
//     }
//   }
