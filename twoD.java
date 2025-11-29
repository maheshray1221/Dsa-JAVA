import java.util.*;

public class twoD{
    // Spiral matrix
    public static void Spiral(int matrix[][]){
      int sr = 0;
      int er = matrix.length-1;
      int sc = 0; 
      int ec = matrix[0].length-1;
      while(sr<=er && sc<=ec){
         // top
         for(int j=sc; j<=ec; j++){
             System.out.print(matrix[sr][j]+" ");
         }
         // right
         for(int i=sr+1; i<=er; i++){
          System.out.print(matrix[i][ec]+" ");
         }
         // bottom
         for(int j=ec-1; j>=sc; j--){
          if(sr==er){
            break;
          }
          System.out.print(matrix[er][j]+" ");
         }
         // left
         for(int i=er-1; i>=sr+1; i--){
          if(sc==ec){
            break;
          }
          System.out.print(matrix[i][sc]+" ");
         }
         sc++;
         sr++;
         ec--;
         er--;
      }
      System.out.println();
    }
   
    // diagonal Sum
   public static void Diagonal(int matrix[][]){
     
    int sum = 0; 
    int n = matrix.length;
     for(int i=0; i<matrix.length; i++){
      // optimised method
      sum += matrix[i][i];
     if(i!=matrix.length-1-i){
      sum+=matrix[i][matrix.length-i-1];
     }
  //      for(int j=0; j<matrix[0].length; j++){
  //        if(i==j){
  //          sum+=matrix[i][j];
  //        } if(i+j==n){
  //         sum+=matrix[i][j];
  //        }
  //     }
  //  }
   
  }System.out.println(sum);
   }

    // Search in sortedv  matrix (Staircase Search) 
    public static boolean Search(int matrix[][], int key){
      
      int row = 0; 
    int col = matrix[0].length-1 ;
    while(row<=matrix.length-1 && col>=0){
      if(matrix[row][col]==key){
       System.out.print("key found = ("+row+","+col+")");  
        return true;
      }else if(key<matrix[row][col]){
          col--;
      }else{
        row++;
      }
    }
    System.out.println("key not found");
    return false;
  }
  public static void Seven(int matrix[][]){
    int count = 0;
    for(int i=0; i<=matrix.length-1; i++){
      for(int j=0; j<=matrix[0].length-1; j++){
        if(matrix[i][j]==5){
          count++;
        }
      }
    }
    System.out.println(count);
  }
  public static void Sum(int matrix[][]){
    int sum = 0;
    for(int j=0; j<matrix[0].length; j++){
      sum+= matrix[1][j];
    }
    System.out.println(sum);
  }
public static int [][] transpose(int matrix[][]){
  int row = matrix.length;
  int col = matrix[0].length;
  int arr[][] = new int[col][row];
  for(int i=0; i<row; i++){
    for(int j=0; j<col; j++){
    arr[j][i] = matrix[i][j];
    }
    
  }
return arr;
}
public static void println(int matrix[][]){
  for(int i=0; i<matrix.length; i++){
    for(int j=0; j<matrix[0].length; j++){
      System.out.print(matrix[i][j]+" ");
    }
    System.out.println();
  }
}
    public static void main(String arg[]){
      int matrix[][]={{1, 5,5,4},{5,6,7,8}};
      println(matrix);
      println(transpose(matrix));

      }
        
    }
//     public static boolean Search(int arr[][], int key){
//       for(int i=0; i<arr.length; i++){
//         for(int j=0; j<arr[0].length; j++){
//             if(arr[i][j]==key){
//               System.out.println("key found at index = ("+i+","+j+")");
//              return true;
//             }
                
//             }
//         }
//       System.out.println("keey not found");
//                 return false;
//     }
//     // Spiral matrix
//    public static void Spiral(int matrix[][]){
//     int sr =0;
//     int sc = 0;
//     int er = matrix.length-1;
//     int ec = matrix[0].length-1;
//     while (sr<=er && sc<=ec) {
//       //top
//       for(int j=sc; j<=ec; j++){
//         System.out.print(matrix[sr][j]+" ");
//       }
//       // right
//       for(int i=sr+1; i<=er; i++){
//         System.out.print(matrix[i][ec]+" ");
//       }
//       //bottom
//       for(int j=ec-1; j>=sc; j--){
//         if(sr==er){
//           break;
//         }
//         System.out.print(matrix[er][j]+" ");
//       }
//       //left
//       for(int i=er-1; i>=sr+1; i--){
//         if(sc==ec){
//           break;
//         }
//         System.out.print(matrix[i][sc]+" ");
//       }
//       sc++;
//       sr++;
//       ec--;
//       er--;
//     }
//     System.out.println();
//    }
//    // diagonal sum( brute force)
//    public static void diagonal(int matrix[][]){
//     int sum=0;
//     int n = matrix.length;
//     for(int i=0; i<matrix.length; i++){
//       for(int j=0; j<matrix[0].length; j++){
//        if(i==j){
//          sum += matrix[i][j];
//     }else if(i+j==(n-1)){
//          sum += matrix[i][j];
//     }
   
//         }
//     } 
//     System.out.println(sum+" "); 
//   }
//   //Advance method
//   public static void Diagonal(int matrix[][]){
//     int sum = 0; int n = matrix.length;
//     for(int i=0; i<matrix.length; i++){
//         sum +=matrix[i][i];
  
//     if(i!=matrix.length-1-i){
//       sum+=matrix[i][n-i-1];
//     }
//   }
//   System.out.println(sum);
// }
// // searching upper right cornner
// public static  int searching(int matrix[][], int key){
//   int col;
//   int row;
//   for(int i=0; i<matrix.length; i++){
//     for(int j=0; j<matrix[0].length; j++){
//     if(key==matrix[i][j]){
//        return matrix[i][j];
//     }else if(key<matrix[i][j]){
//       col--;
//     }else{
//       row++;
//     }
 
//     }
//   }
// }

//    public static void main(String[] args) {
//     int matrix [][] = {{1, 2, 3, },{4, 5, 6},{7, 8, 9}};
//     for(int i=0; i<matrix.length; i++){
//       for(int j=0; j<matrix[0].length; j++){
//         System.out.print(matrix[i][j]+" ");

//       }
//       System.out.println();
//     }
//     Diagonal(matrix);
//    }
//   }