import java.util.*;

public class backtracking {
  public static void changeArr(int arr[], int idx, int val) {
    // base case
    if (idx == arr.length) {
      printArr(arr);
      return;
    }
    // recursion
    arr[idx] = val;
    changeArr(arr, idx + 1, val + 1);
    // Backtracking
    arr[idx] -= 2;
  }

  public static void printArr(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
    System.out.println();
  }

  public static void findSubsets(String str, String ans, int i) {
    // base case
    if (i == str.length()) {

      System.out.print(ans + " ");
      return;
    }
    // recursion
    // backtraking
    // choice = yes
    findSubsets(str, ans + str.charAt(i), i + 1);
    // choice = no
    findSubsets(str, ans, i + 1);
  }

  public static void findpermutation(String str, String ans) {
    // base case
    if (str.length() == 0) {
      System.out.println(ans);
      return;
    }
    for (int i = 0; i < str.length(); i++) {
      char curn = str.charAt(i);

      // recursion
      String Newstr = str.substring(0, i) + str.substring(i + 1);
      findpermutation(Newstr, ans + curn);
    }
  }

  // --->NQueens all soluation<----
  public static boolean isSafe(char board[][], int row, int col) {
    // vertical up
    for (int i = row - 1; i >= 0; i--) {
      if (board[i][col] == 'Q') {
        return false;
      }
    }

    // left Diagonal
    for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
      if (board[i][j] == 'Q') {
        return false;
      }
    }

    // right diagonal
    for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
      if (board[i][j] == 'Q') {
        return false;
      }
    }
    return true;
  }

  public static boolean nQueens(char board[][], int row) {
    // base
    if (row == board.length) {
      // printBoard(board);

      return true;
    }
    // recursion
    // column loop
    for (int j = 0; j < board.length; j++) {
      if (isSafe(board, row, j)) {
        board[row][j] = 'Q';
        if (nQueens(board, row + 1)) {
          return true;
        } else {
          board[row][j] = 'x';
        }

      }

    }
    return false;
  }

  public static void printBoard(char board[][]) {
    System.out.println("------ chess bord -------");
    for (int i = 0; i < board.length; i++) {
      for (int j = 0; j < board.length; j++) {
        System.out.print(board[i][j] + " ");
      }
      System.out.println();
    }
  }

  public static int gridWays(int i, int j, int n, int m) {
    // base case
    // ---> target
    if (i == n - 1 && j == m - 1) {
      return 1;
    } else if (i == n || j == m) {
      return 0;
    }

    // Recursion
    int w1 = gridWays(i + 1, j, n, m); // down
    int w2 = gridWays(i, j + 1, n, m); // right
    return w1 + w2;
  }

  public static int fact(int n) {
    if (n == 0) {
      return 1;
    }
    // recursion
    int nm1 = fact(n - 1);

    return n * nm1;
  }

  // math trick to find gridways
  public static int gridways(int n, int m) {
    int fnm1mm1 = fact((n - 1) + (m - 1));
    int fnm1 = fact(n - 1);
    int fmm1 = fact(m - 1);
    return fnm1mm1 / (fnm1 * fmm1);
  }

  public static boolean issafe(int sudoku[][], int row, int col, int digit) {
    // col - constant
    for (int i = 0; i <= 8; i++) {
      if (sudoku[i][col] == digit) {
        return false;
      }
    }
    // row - constant
    for (int j = 0; j <= 8; j++) {
      if (sudoku[row][j] == digit) {
        return false;
      }
    }
    // single Grid 3x3
    int sr = (row / 3) * 3;
    int sc = (col / 3) * 3;
    for (int i = sr; i <= sr + 3; i++) {
      for (int j = sc; j <= sc + 3; j++) {
        if (sudoku[row][col] == digit) {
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
    int nextrow = row, nextcol = col + 1;
    if (col + 1 == 9) {
      nextrow = row + 1;
      nextcol = 0;
    }
    if (sudoku[row][col] != 0) {
      return sudokuSolver(sudoku, nextrow, nextcol);
    }
    for (int digit = 1; digit <= 9; digit++) {
      if (issafe(sudoku, row, col, digit)) {
        sudoku[row][col] = digit;
        if (sudokuSolver(sudoku, nextrow, nextcol)) {// solution exists
          return true;
        }
        sudoku[row][col] = 0;
      }
    }
    return false;
  }
public static void printSudoku(int sudoku[][]){
  for(int i = 0; i<9; i++){
    for(int j = 0; j<9; j++){
    System.out.print(sudoku[i][j] + " ");   
    }
    System.out.println();
  }
}
// rat in maze
public static boolean iSSafe(int maze[][] , int x , int y){
   int n = maze.length;
   if(x>=0 && y>=0 && x<n && y<n && maze[x][y]==1){
    return true;
   }
   return false;
  
}
public static boolean TheMaze(int maze[][], int x, int y , int newMaze[][] ){
  // base case
  if(x == maze.length-1 && y == maze.length-1 && maze[x][y] == 1){
     newMaze [x][y] = 1;
    return true;
  }
  // Recursion
  if(iSSafe(maze, x, y)==true){
    newMaze[x][y] = 1;
    // down - x,y+1
    if(TheMaze(maze,x, y+1, newMaze)){
      return true;
    }
    // right - x+1,y
    if(TheMaze(maze, x+1, y, newMaze)){
      return true;
    }
 
  newMaze [x][y] = 0; // backtraking
  return false;
  } 
  return false;
}
public static void printMaze(int newMaze[][]){
    for(int i = 0; i<newMaze.length; i++){
      for(int j = 0; j<newMaze.length; j++){
      System.out.print(" "+newMaze[i][j] + " ");   
      }
      System.out.println();
    }
  }
public static boolean solvemaze(int maze[][]){
  int n = maze.length;
    int newMaze[][] = new int [n][n];
    if(TheMaze(maze, n, n, newMaze)){
        System.out.println("Solution do not exists");
        return false;
    }
    printMaze(newMaze);
    return true;
  }
  static int n = 8;
  public static boolean issSafe(int board[][] , int row,int col){
        if(row>=0 && row<=n && col>=0 && col<=n && board[row][col] == -1){
          printknight(board);
          return true;
        }
        return false;
  }
 
  public static void main (String arg[]){
    int maze[][] = {{1,0,0,0},{1,1,0,1},{0,1,0,0},{1,1,1,1}};
    solvemaze(maze);
  }
}