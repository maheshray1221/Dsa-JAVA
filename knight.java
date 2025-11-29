import java.util.*;
public class knight {
     // ---------------------K N I G H T ---- T O U R --------------------------------
  static int n = 8;
  public static boolean issSafe(int board[][] , int row,int col){
        if(row>=0 && row<=n && col>=0 && col<=n && board[row][col] == 0){
          printknight(board);
          return true;
        }
        return false;
  }
  public static void knight(int board[][], int row ,  int col , int num){
   // base case
  if(board[row][col] == n*n){
    printknight(board);
 
   }
   // recursion
    if(issSafe(board,row,col)){
    board [row][col] = num+1; 
  
    
      // 2 up or 1 left
    knight(board, row-2,col-1 , num+1);
    board [row][col] = num+1; 
  
 
   // 1 up or 2 left
   knight(board, row-1, col-2, num+1);
    board [row][col] = num+1; 
 
   
  //  1 down or 2 left
  knight(board, row+1, col-2 , num+1);
    board [row][col] = num+1; 
   
  
  // 2 down or 1 left
knight(board, row+2, col-1 , num+1);
    board [row][col] = num+1; 
    
  
  //2 up or 1 right
  knight(board, row-2, col+1 , num+1);
    board [row][col] = num+1;
    
  
  // 1 up or 2 right
  knight(board, row-1, col+2 , num+1);
    board [row][col] = num+1; 
    
  
  // 1 down or 2 right 
  knight(board, row+1, col+2 , num+1);
    board [row][col] = num+1; 
    

  // 2 down or 1 right
 knight(board, row+2, col+1 , num+1);
    board [row][col] = num+1; 

    }

board[row][col] = 0;

   
  }
  public static void printknight(int board[][]){
System.out.println(" -------------CHESS BOARD--------");
    for(int i=0; i<n; i++){
      for(int j=0; j<n; j++){
          System.out.print( " "+board [i][j]+" ");
      }
      System.out.println();
    }
  }
  public static void main (String arg[]){
    int board[][] = new int [n][n];
     knight(board, 0, 0, 0);
  }
  
}

