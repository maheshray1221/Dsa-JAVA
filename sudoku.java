import java.util.*;

public class sudoku {

  // base

  // recursion
  /*
   * number
   * safe ya not safe
   * store
   * call main suduku solver
   * return
   * not safe then not store
   * end return
   * 
   */
  public static boolean isSafe(int sudoku[][] , int row , int col, int digit){
    // col - constant
    for(int i = 0; i<=8; i++){
      if(sudoku[row][col] == digit ){
        return false;
      }
    }
    // row - constant
     for(int j = 0; j<=8; j++){
      if(sudoku[row][col] == digit){
        return false;
      }
     }
    // Grid 3x3
    int sr = (row/3)*3;
    int sc = (col/3)*3;
    for(int i= sr; i<sr+3; i++){
      for(int j = sc; j<sc+3; j++){
        if(sudoku[i][j] == digit){
          return false;
        }
      }
    }
 return true;
  }

  public static boolean sudokuSolver(int sudoku[][], int row, int col) {
    // base case
    if (row == 9) {
      return true;
    }
    // Recursion
    int nextrow = row;
    int nextcol = col + 1;
    if (col + 1 == 9) {
      nextrow = row + 1;
      nextcol = 0;
    }
    if (sudoku[row][col] != 0) {
      return sudokuSolver(sudoku, nextrow, nextcol);
    }
    for (int digit = 1; digit <= 9; digit++) {
      if (isSafe(sudoku, row, col, digit)) {
        sudoku[row][col] = digit;
        if (sudokuSolver(sudoku, nextrow, nextcol)) {
          return true;
        }
      sudoku[row][col] = 0; 
    }      
    }
    return false;
  }
 public static void printSudoku(int sudoku[][]){
  for(int i=0; i<9; i++){
    for(int j= 0; j<9; j++){
      System.out.print(sudoku[i][j]+" ");
    }
    System.out.println();
  }
 }
 public static int Gridway(int i , int j ,int n , int m ){
  // base 
   if(i==n-1 && j==m-1){
       return 1;
   }else if(i==n || j==m){
    return 0;
   }
  // Recursion
  // row
  int w1 = Gridway(i+1, j , n, m);
  int w2 = Gridway(i, j+1, n, m);
  return w1+w2;
} /*
  strint str, String newstr , int i
*/
public static void findSubsets(String str , String ans , int i){
  // basse 
  if( i == str.length()){
    System.out.println(ans);
    return;
  }
  //recursion/backtracking
  findSubsets(str, ans+str.charAt(i), i+1);// yesssss
  findSubsets(str, ans, i+1); // noo
}
// n-queens
public static boolean issafe(char board[][], int row, int col){
  // vartical
  for(int i=row-1; i>=0; i--){
     if(board[i][col]=='Q'){
      return false;
     }
  }
  // left diagonal
  for(int i=row-1 , j = col-1; i>=0 && j>=0; i--,j--){
   
      if(board[i][j] == 'Q'){
        return false;
      }
    }
 
  // right diagonal
  for(int i=row-1, j=col+1; i>=0 && j<board.length; i--, j++){
   if( board [i][j]== 'Q'){
      return false;
    }
  }
  return true;
}
public static boolean NQueens(char board[][] , int row){
  // base
   if(row == board.length){
      //printBoard(board);
      //count++;
      return true;
   }
  // Recursion
  // colm loop
  for(int j=0; j<board.length; j++){
    if(issafe(board, row, j)){
      board [row][j] = 'Q';
    
   if( NQueens(board, row+1)){
    return true;
   }
    // backtraking
    board [row][j] = 'x';
  }
}
return false;
}
public static void printBoard(char board[][]){
  System.out.println("----> chess board <-----");
  for(int i=0; i<board.length; i++){
    for(int j=0; j<board.length; j++){
      System.out.print(board[i][j]+" ");
    }
    System.out.println();
  }
}
static int count = 0;
  public static void main(String arg[]) {
    int n = 4;
    char board[][] = new char[n][n]; 
    for(int i=0; i<n; i++){
      for(int j=0; j<n; j++){
        board[i][j] = 'x';
      }
    }
 if( NQueens(board, 0)){
  System.out.println("solution are exists ");
  printBoard(board);
 }else{
  System.out.println("not exists");
 }
  // System.out.println("total way to find = "+count);
   
  // findSubsets("abc", " ", 0);
    // System.out.println(Gridway(0, 0, 3, 3));
    // int sudoku[][] = { 
    //     { 0, 0, 8, 0, 0, 0, 0, 0, 0 },
    //     { 4, 9, 0, 1, 5, 7, 0, 0, 2 },
    //     { 0, 0, 3, 0, 0, 4, 1, 9, 0 },
    //     { 1, 8, 5, 0, 6, 0, 0, 2, 0 },
    //     { 0, 0, 0, 0, 2, 0, 0, 6, 0 },
    //     { 9, 6, 0, 4, 0, 5, 3, 0, 0 },
    //     { 0, 3, 0, 0, 7, 2, 0, 0, 4 },
    //     { 0, 4, 9, 0, 3, 0, 0, 5, 7 },
    //     { 8, 2, 7, 0, 0, 9, 0, 1, 3 } };
    // if(sudokuSolver(sudoku, 0, 0)){
    //   System.out.println(" solution are exists ");
    //   printSudoku(sudoku);
    // }else{
    //   System.out.println(" solution does not exists ");
    // }
  }
}
