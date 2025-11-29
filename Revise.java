import java.rmi.server.SocketSecurityException;
import java.util.*;
public class Revise{
//     public static void bubble(int arr[]){
//         for(int i=0; i<arr.length-1; i++){
//             for(int j=0; j<arr.length-1-i; j++){
//                 if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                 }
//             }
//         } 
//     }
// public static void selecion(int arr[]){
//     for(int i=0; i<arr.length-1; i++){
//         for(int j=i+1; j<arr.length-1; j++){
//             if(arr[i]<arr[j])
//         }
//     }
// }
//     public static void main(String[] args) {
//         int arr[] = {1, 3, 2, 5, 11, 3};
//       bubble(arr);
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
// }
// import java.util.*;

// public class Revise {
//     public static int LineaarSearch(int number[], int key){
//         for(int i = 0; i<=number.length; i++){
//             if(number[i]==key){
//                 return i;
//             }
            
//         }
//         return -1;
//     }
//     public static int getLrgst(int number[]){
//         int largest = Integer.MIN_VALUE;
//         for(int i= 0; i<number.length; i++){
//             if(largest < number[i]){
//                 largest = number[i];
                    
//             }
      
//         }
//         return largest;
//     }
//     public static int getSmallest(int number[]){
//         int smallest = Integer.MAX_VALUE;
//         for(int i=0; i<number.length; i++){
//             if(smallest> number[i]){
//                 smallest = number[i];
//             }
//         }
//         return smallest;
//     }
//     public static int binarySearch(int number[], int key){
//         int start =0;
//         int end = number.length-1;
//         while(start<=end){
//             int mid = (start+end)/2;
//             //compresion
//             if(number[mid]==key){
//                 return mid;
//             }
//             if(number[mid]<key){
//               start = mid+1; 
//             }else{
//                 end= mid-1;
//         }
        
//     }
//     return -1;
// }
// public static void Reverse(int number[]){
//     int first = 0;
//     int last = number.length-1;
//     while(first<last){
//         int temp = number[last];
//         number[last] = number[first];
//         number[first] = temp;
//         first++;
//         last--;
//     }
// }
// public static void pairs(int number[]){
//     for(int i = 0; i<number.length; i++){
//         for(int j=i+1; j<number.length; j++){
//             System.out.print("("+number[i]+","+number[j]+")");
//         }
//         System.out.println();
//     }
// }
// public static void Subarray(int number[]){
//     for(int i=0; i<number.length; i++){
//         for(int j=i; j<number.length; j++){
        
//             for(int k=i; k<=j; k++){
//                 System.out.print(number[k]+" ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }
// }
// // part 2 (ARRAYS)
// // max subarray sum(brute force)
// public static void maxSubarraySum(int number[]){
//     int currSum = 0;
//     int maxSum = Integer.MIN_VALUE;
//     for(int i=0; i<number.length; i++){
//         for(int j=i; j<number.length; j++){
//             currSum = 0;
//             for(int k=i; k<=j; k++){
//                 currSum += number[k];
//             }
//             //System.out.print(currSum+" ");
       
//                  if(maxSum<currSum){
//                  maxSum = currSum;
//                 }
        
//          }
//     }
//             System.out.println("max Sum of array = "+maxSum);
// }
// // max Subarray Sum(kadance law)
// public static void kadance(int number[]){
//     int currSum = 0; 
//     int maxSum = Integer.MIN_VALUE;
//     for(int i=0; i<number.length; i++){
//         currSum += number[i];
//         if(currSum<0){
//             currSum = 0;
//         }
//         maxSum = Math.max(currSum,maxSum );
//     }
//     System.out.println(" max Subarray sum is = "+maxSum);
// }
//     public static void main(String arg[]){
//         int number[]={-2, -3, 4, -1, -2, 1, 5, -3};
//       //  kadance(number);
//          maxSubarraySum(number);

        //  pairs(number);
    //   Reverse(number);  
    //   for(int i=0; i<=number.length; i++){
    //         System.out.print(number[i]+" ");
    //     }
    //     System.out.println();
        //  int key = 9;
        //  System.out.println(binarySearch(number,key));
       // System.out.println(getSmallest(number) );
        //System.out.println(getLrgst(number));
        //int key = 7;
    //     LineaarSearch(number,key);
    //    int index = LineaarSearch(number, key);
    //    if(index == -1){
    //     System.out.println(" not exist");
    //    }else{
    //     System.out.println("that's found index = "+index);
    //    }
        // int array[] = {23, 45, 53};
//         // System.out.println(array.length);
//     }
//     }
// //     public static void main (String arg[]){
//         int marks[] = new int [100];
//         Scanner sc = new Scanner (System.in);
//          marks[0] = sc.nextInt();
//          marks[1] = sc.nextInt();
//          marks[2] = sc.nextInt();
//          // print
//          System.out.println("math = "+marks[0]);
//          System.out.println("science = "+marks[1]);
//          System.out.println("sstd = "+marks[2]);
//          marks[1] = marks[1]+2;
//          System.out.println("sstd = "+marks[1]);
//     }
// }

    // define prime number in a range

    // public static boolean isPrime(int n) {
    //     if (n == 2) {
    //         return true;

    //     }
    //     int i;
    //     for (i = 2; i <= Math.sqrt(n); i++) {
    //         if (n % i == 0) {
    //             return false;

    //         }
    //     }
    //     return true;

    // }

    // // prime in range
    // public static void Range(int n) {
    //     for (int i = 2; i <= n; i++) {
    //         if (isPrime(i)) {
    //             System.out.println(i + " ");
    //         }
    //     }
    //     System.out.println();
    // }
    // // binary to decmal
    // public static void binTodec(int bin_num){
    //     int pow = 0;
    //     int dec = 0;
    //     int my_num = bin_num;
    //     while(bin_num>0){
    //         int lastD = bin_num%10;
    //         dec = dec+(lastD*(int)Math.pow(2,pow));
    //         pow++;
    //         bin_num = bin_num/10;
    //     }
    //     System.out.println("decmal -->" +my_num+" = "+dec);
    // }
    // // decmal to binary
    // public static void decTobin(int n){
    //     int pow = 0;
    //     int my_num = n;
    //     int bin = 0;
    //     while (n>0) {
    //         int rem = n%2;
    //         bin = bin+(rem*(int)Math.pow(10,pow));
    //         pow++;
    //         n = n/2;
    //     }
    //     System.out.println("binary---> "+my_num+" = "+bin);
    // }
    // // Q. average
    //    public static int avgrage(int a , int b, int c){
    //      int avg = (a+b+c)/3;
    //    return avg;
    // }
    // // Q. odd or  even
    // public static boolean isEven(int n) {
    //     if(n%2==0){
    //         return true;
    //     }
    //     return false;

    // }
    // // pallendrom
    // public static boolean palendrom(int n){
    //  /*lastD
    //  rev =0
    //  rev = rev*10+lastD
    //   removed lastD
    //   */
    //   int num = n;
    //   int rev =0;
    //   while(num!=0){
    //     int rem = num % 10;
    //     rev = (rev*10)+rem;
    //     //removed
    //     num = num/10;
    //   }
    //   if(n == rev){
    //     return true;
    //   }
    //   return false;
    // }
    // // binomial cofficeant
    // /*ncr = n!/r!(n-r)! */
    // public static int Factorial(int n){
    //     int fact = 1;
    //     for(int i = 1; i<=n; i++){
    //         fact = fact*i;
    //     }
    //     return fact;
    // }
    // public static void binCoficeant(int n, int r){
    //     int fact_n = Factorial(n);
    //     int fact_r = Factorial(r);
    //     int fact_nmr = Factorial(n-r);
    //     int bincoff = fact_n/(fact_r*fact_nmr);
    //     System.out.println(bincoff);
    // }

    // // print prime number in a range
    //  public static boolean Prime(int n){
    //     if(n==2){
    //         return true;
    //     }
    //     for(int i = 2; i<=Math.sqrt(n); i++){
    //         if(n%i==0){
    //             return false;
    //         }
    //     }
    //     return true;
    //  }
    //  public static void range(int n){
    //     for(int i=2; i<=n; i++){
    //      if(Prime(i)){
    //         System.out.println(i+" ");
    //      }
    //     }
    //  }
    //  public static void bintodec(int n){
    //     int pow = 0; 
    //     int dec = 0;
    //     int mynum = n;
    //     while(n>0){
    //         int lastD = n%10;
    //         dec = dec+(lastD*(int )Math.pow(2,pow));
    //          pow++;
    //          n = n/10;
    //     }
    //     System.out.println("binary no. "+mynum+" = "+dec);
    //  }
    //  public static void dectobin(int n){
    //     int pow = 0;
    //     int bin = 0;
    //     int mynum = n;
    //     while(n>0){
    //         int rem = n%2;
    //         bin = bin+(rem*(int)Math.pow(10,pow));
    //         pow++;
    //         n  = n/2;
    //     }
    //     System.out.println("decimal no. "+mynum+" = "+bin);
    //  }
    //  // palindrom
    //  public static boolean palindrom(int n){
    //     int rev = 0; 
    //     int num = n;
    //     while(num !=0){
    //         int rem = num%10;
    //         rev = (rev*10)+rem;
    //         num = num/10;
    //     }
    //     if(n == rev){
    //         return true;
    //     }
    //     return false;
      

    //  }
    // public static void main(String arg[]) {
    //     Scanner sc = new Scanner(System.in);
    //     int num = sc.nextInt();
    //      if(palindrom(num)){
    //      System.out.println("no."+num+"palindrom");
    //    }else{
    //     System.out.println("no."+num+"not palindrom");
    //    }
        //dectobin(7);
        // bintodec(111);//range(20);
       // binCoficeant(5, 2);
        //    Scanner sc = new Scanner(System.in);
    //     int num = sc.nextInt();
    //   
        // if(isEven(n)){
        //     System.out.println("evne number");
        // }else
        // {
        //     System.out.println("odd number");
        // }
        //System.out.println(avgrage(03, 2, 10));
       // decTobin(7);
        //binTodec(101);
        //Range(100);
//     }
// }
// public static boolean search(int matrix[][], int key){
//     for(int i=0; i<matrix.length; i++){
//         for(int j=0; j<matrix[0].length; j++){
//             if(matrix[i][j]==key){
//                 System.out.println("key at index ("+i+","+j+")");
//                return true;
//             }
//         }
//     }
//     System.out.println("not found ");
// return false;
// }
// public static void Spiral(int matrix[][]){
//     int strow = 0; 
//     int stcol = 0;
//     int endrow = matrix.length-1;
//     int endcol = matrix[0].length-1;
//     while(strow<=endrow && stcol<=endcol){
//     //top
//     for(int j=stcol; j<=endcol; j++){
//         System.out.print(matrix[strow][j]+" ");
//     }
//     //Right
//     for(int i=strow+1; i<=endrow; i++){
//         System.out.print(matrix[i][endcol]+" ");
//     }
//     // bollom
//     for(int j=endcol-1; j>=stcol; j--){
//         if(strow==endcol){
//             break;
//         }
//         System.out.print(matrix[endrow][j]+" ");
//     }
//     //left
//     for(int i=endrow-1; i>=strow+1; i--){
//         if(stcol==endcol){
//             break;
//         }
//         System.out.print(matrix[i][stcol]+" ");
//     }
//     stcol++;
//     strow++;
//     endcol--;
//     endrow--;
// }
//    System.out.println();
// }
// public static void Spiral(int matrix[][]){
//     int startrow = 0 ,  startcol = 0 , endrow = matrix.length-1 , endcol = matrix[0].length-1;
//     while(startrow<=endrow && startcol<=endcol){
//         //top
//         int i , j;
//         for(j=startcol; j<=endcol; j++){
//             System.out.print(matrix[startrow][j]+" ");
//         }
//         //right
//         for(i=startrow+1; i<=endrow; i++){
//             System.out.print(matrix[i][endcol]+" ");
//         }
//         //bottom
//         for(j=endcol-1; j>=startcol; j--){
//             if(startrow==endrow){
//                 break;
//             }
//             System.out.print(matrix[endrow][j]+" ");
//         }
//         //left
//         for(i=endrow-1; i>=startrow+1; i--){
//             if(startcol==endcol){
//                 break;
//             }
//             System.out.print(matrix[i][startcol]+" ");
//         }
//         startcol++;
//         startrow++;
//         endrow--;
//         endcol--;
//     }
//     System.out.println();
// }
// public static int DiagonalSum(int matrix[][]){
//     int sum = 0 ;
//     //brute force
//     // for(int i=0; i<matrix.length; i++){
//     //    for(int j=0; j<matrix[0].length; j++){
//     //     ///primary
//     //     if(i==j){
//     //         sum+=matrix[i][j];
//     //     }else if(i+j==matrix.length-1){
//     //          sum+=matrix[i][j];
//     //     }
//     // }
//     for(int i=0; i<matrix.length; i++){
//          sum+=matrix[i][i];
//          if(i!=matrix.length-1-i){
//             sum+=matrix[i][matrix.length-1-i];
//          }
//     }

// return sum;
// }
// // Search in sorted matrix
// public static boolean StaircaseSearch(int matrix[][],int key){
//     int row=0; int col = matrix[0].length-1;
//     while(row<=matrix.length-1 && col>=0){
//          if(matrix[row][col]==key){
//             System.out.println("key found at ("+row+","+col+")");
//             return true;
//          }
//          else if(key<matrix[row][col]){
//             //left
//             col--;
//          }else{
//             // bottom
//             row++;
//          }
//     }
//     System.out.println("not found");
//     return false;
// }
// public static void main(String arg[]){
//     int matrix[][] = {{10, 20, 30, 40},
//     {15, 25, 35, 45},
//     {27, 29, 37, 48},
//     {32, 33, 39, 50}};
//      for(int i=0; i<matrix.length; i++){
//         for(int j=0; j<matrix[0].length; j++){
//             System.out.print(matrix[i][j]+" ");
//         }
//         System.out.println();
//      }
//     System.out.println(DiagonalSum(matrix));
//     StaircaseSearch(matrix, 33);

//     //Spiral(matrix);
//      //search(matrix, 5);
//    }
public static void Char(String str){
    for(int i=0; i<str.length(); i++){
        System.out.print(str.charAt(i)+" ");
       
    }
     System.out.println(str.length());
}
// palindrom
public static boolean palindrom(String app){
    for(int i=0; i<app.length()/2; i++){
        int n = app.length();
        if(app.charAt(i) != app.charAt(n-1-i )){
            return false;
        }
    }
    return true;
}
public static float sortpath(String path){
    int x = 0;
    int y = 0;
    for(int i=0; i<path.length(); i++){
        char dir = path.charAt(i);
        // East
        if(dir == 'E'){
            x++;
        }
        // West
        else if(dir == 'W'){
            x--;
        }
        // north
        else if(dir == 'N'){
            y++;
        }
        // South
        else{
            y--;
        }

    }
    int x2 = x*x;
    int y2 = y*y;
    return (float)Math.sqrt(x2+y2);
}
// Decending order
public static int Decnding(int n){
    if(n==1){
        System.out.print(1+" ");
        return 1;
    }
      System.out.print(n+" ");
    return Decnding(n-1);
  
}
// Accending order
public static void Accending(int n){
    if(n==1){
        System.out.print(1+" ");
        return ;
    }
     
   Accending(n-1);
   System.out.print(n+" ");
}
// factorial
public static int Fact(int n){
    if (n==0){
        return 1;
    }
    return n*Fact(n-1);
}
// n natural number sum
public static int Sum(int num){
    if(num==1){
       return 1;
    }
    return num+ Sum(num-1);
}
// Fibonacchi
public static int Fib (int num){
    if(num == 0 || num == 1){
        return num;
    }
   int Fnm1 = Fib(num-1);
    int Fnm2 = Fib(num-2);
    return Fnm1+Fnm2;
}
// check a given array Sorted or not {12345}
public static boolean sorted(int arr[] , int i){
    if(i == arr.length-1){
         return false;
    }
    if(arr[i]<arr[i+1]){
        return true;
    }
    return sorted(arr, i+1);
}
public static void subset(String str , String ans , int indx){
    // base case
    if(indx==str.length()){
        if(ans.length()==0){
            System.out.println("null");
        }else{ 
            System.out.println(ans);
        }
        return;
    }
    // Recursion
    // choice - yes 
   
    subset(str, ans+str.charAt(indx), indx+1);
    // choice - noo
    subset(str, ans, indx+1);
}
 // ----------> N - Queens <------------
 public static boolean isSafe(char board[][], int row, int col){
    // vertical upp
      for (int i = row-1; i >= 0; i--) {
        if(board[i][col]=='Q'){
            return false;
        }
      }
    // left diagonal
      for(int i=row-1,j=col-1; i>=0 && j>=0; i--, j--){
        if(board[i][j]=='Q'){
            return false;
        }
      }
    // right diagonal
    for(int i=row-1,j=col+1; i>=0 && j<board.length; i--, j++){
        if(board[i][j]=='Q'){
            return false;
        }
      }
      return true;
 }
 public static void NQueens(char board[][], int row){
    // base case
     if(row==board.length){
        printBoard(board);
        return;

     }
    // recursion
    for(int j=0; j<board.length; j++){
        if(isSafe(board, row, j)){
             board [row][j] = 'Q'; 
             NQueens(board, row+1); // function call
             board [row][j] = 'x';  // backtracking step
           }
        }
    }
public static void printBoard(char board[][]){
    System.out.println("--------> chees board <--------");
    for(int i = 0; i<board.length; i++){
        for(int j = 0; j<board.length; j++){
           System.out.print(board[i][j]+" ");
        }
        System.out.println();
    }
}
public static void main(String[] args) {
   int n = 4; 
   char board[][] = new char[n][n];
   // intialize
   for(int i = 0; i<board.length; i++){
       for(int j = 0; j<board.length; j++){
           board[i][j] = 'x';
       }
    }
    NQueens(board, 0);
}
}