import java.rmi.server.SocketSecurityException;
import java.util.*;
public class Home {
  // ---------------------------->> ARRAYS <<--------------------------------
  // public static int LinearSearch(int arr[], int key) {
  // for (int i = 0; i < arr.length; i++) {
  // if (arr[i] == key) {
  // return i;
  // }
  // }
  // return -1;
  // }

  // public static void Largest(int arr[]) {
  // int max = Integer.MIN_VALUE;
  // for (int i = 0; i < arr.length; i++) {
  // if (max <= arr[i]) {
  // max = arr[i];
  // }
  // }
  // System.out.println("max number = " + max);
  // }

  // public static void MINvalu(int arr[]) {
  // int min = Integer.MAX_VALUE;
  // for (int i = 0; i < arr.length; i++) {
  // if (min >= arr[i]) {
  // min = arr[i];
  // }
  // }
  // System.out.println(min);
  // }

  // public static int BinarySearch(int arr[], int key) {
  // int start = 0;
  // int end = arr.length;
  // while (start < end) {
  // int mid = start + (end - start) / 2;
  // if (arr[mid] == key) {
  // return mid;
  // }
  // if (arr[mid] < key) {
  // end = mid - 1;
  // } else {
  // start = mid + 1;
  // }
  // }
  // return -1;
  // }

  // public static void Reverse(int arr[]){
  // int swap = 0;
  // int start = 0;
  // int end = arr.length-1;
  // while (start<end) {
  // int temp = arr[end];
  // arr[end] = arr[start];
  // arr[start] = temp;
  // swap++;
  // start++;
  // end--;
  // }
  // System.out.println("Swap = "+swap);
  // }

  // public static void Pair(int arr[]) {
  // for (int i = 0; i < arr.length; i++) {
  // int start = arr[i];
  // for (int j = i + 1; j < arr.length; j++) {
  // System.out.print("(" + start + "," + arr[j] + ")");
  // }
  // System.out.println();
  // }
  // System.out.println();
  // }

  // public static void SubArray(int arr[]) {
  // for (int i = 0; i < arr.length; i++) {
  // int start = i;
  // for (int j = i; j < arr.length; j++) {
  // int end = j;
  // for (int k = start; k <= end; k++) {
  // System.out.print(arr[k] + " ");
  // }
  // System.out.println();
  // }
  // System.out.println();
  // }
  // System.out.println();
  // }

  // public static void maxSubarrySum(int arr[]) {
  // int maxSum = Integer.MIN_VALUE;
  // int currSum = 0;
  // for (int i = 0; i < arr.length; i++) {
  // int start = i;
  // for (int j = i; j < arr.length; j++) {
  // int end = j;
  // currSum = 0;
  // for (int k = start; k <= end; k++) {
  // currSum += arr[k];
  // }
  // System.out.println(currSum);
  // if (maxSum < currSum) {
  // maxSum = currSum;
  // }
  // }
  // }
  // System.out.println("Max Sum = " + maxSum);
  // }
  // public static void Kadance(int arr[]){
  // int maxSum = Integer.MIN_VALUE;
  // int currSum = 0;
  // for(int i=0; i<arr.length; i++){
  // currSum += arr[i];
  // if (currSum < 0) {
  // currSum = 0;
  // }
  // maxSum = Math.max(maxSum, currSum);
  // }
  // System.out.println("Max Sum = "+maxSum);
  // }
  // // ------------------ Trapping Rain Water -------------------
  // public static int RainTrapping(int Bar_height[]){
  // int trappedWater = 0;
  // int n = Bar_height.length;
  // // calculate left max bar
  // int leftMax [] = new int [n];
  // leftMax[0] = Bar_height[0];

  // for(int i=1; i<n; i++){
  // leftMax[i] = Math.max(Bar_height[i], leftMax[i-1]);
  // }

  // // calculate right max bar
  // int rightMax [] = new int [n];
  // rightMax[n-1] = Bar_height[n-1];

  // for(int i=n-2; i>=0; i--){
  // rightMax[i] = Math.max(Bar_height[i], rightMax[i+1]);
  // }
  // for(int i=0; i<n; i++){
  // int waterHeight = Math.min(leftMax[i], rightMax[i]);
  // trappedWater += waterHeight - Bar_height[i];
  // }
  // return trappedWater;
  // }
  // // --------------------- Max Profit -------------------------
  // public static int Stock(int price[]){
  // int maxPofit = 0;
  // int buyPrice = Integer.MAX_VALUE;
  // for(int i=0; i<price.length; i++){
  // if(buyPrice<price[i]){
  // int profit = price[i]-buyPrice;
  // maxPofit = Math.max(maxPofit, profit);
  // }else{
  // buyPrice = price[i];
  // }
  // }
  // return maxPofit;
  // }
  // ----------------- max Subarray Sum With Subarray print
  // -------------------------
  // public static void maxSubarrySum(int arr[]){
  // int maxSum = Integer.MIN_VALUE;
  // int currSum = 0;
  // int n = arr.length;
  // int i,j,k;
  // for(i=0; i<n; i++){
  // int start = i;
  // for(j=i; j<n; j++){
  // int end = j;
  // currSum = 0;
  // for(k=start; k<=end; k++){
  // System.out.print(arr[k]+" ");
  // currSum += arr[k];

  // }
  // System.out.println();
  // System.out.println("Curr Sum = "+ currSum);
  // maxSum = Math.max(maxSum, currSum);
  // }
  // System.out.println();
  // }
  // System.out.println();
  // System.out.println("Max Sum = "+maxSum);
  // }
  // ================ Question ====================
  // public static boolean TwiceCheck(int arr[]){
  // for(int i=0; i<arr.length; i++){
  // for(int j=i+1; j<arr.length; j++){
  // if (arr[i] == arr[j]) {
  // return true;
  // }
  // }
  // }
  // return false;
  // }
  // ================== bouble sort =======================
  // public static void BoubleSort(int arr[]){
  // int Swap = 0;
  // for(int i=0; i<arr.length-1; i++){
  // for(int j=0; j<arr.length-1-i; j++){
  // if (arr[j] > arr[j+1]) {
  // int temp = arr[j];
  // arr[j] = arr[j+1];
  // arr[j+1] = temp;
  // Swap++;
  // }
  // }
  // }
  // System.out.println(Swap);
  // }
  // // ==================== Selection Sort =============================
  // public static void SelectionSort(int arr[]){
  // for(int i=0; i<arr.length-1; i++){
  // int smallest = i;
  // for(int j=i+1; j<arr.length; j++){
  // if (arr[smallest]>arr[j]) {
  // smallest = j;
  // }
  // }
  // int temp = arr[smallest];
  // arr[smallest] = arr[i];
  // arr[i] = temp;
  // }
  // }
  // // Inbuilt Srt
  // public static void inbuiltSort (Integer arr[]){
  // Arrays.sort(arr,Collections.reverseOrder());

  // }

  // public static void Print(Integer arr[]){
  // for(int i=0; i<arr.length; i++){
  // System.out.print(arr[i]+" ");
  // }
  // System.out.println();
  // }
  // --------------------->> 2D ARRAYS <<-------------------------------
  // public static boolean Search(int Matrix[][], int key){
  // for(int i=0; i<Matrix.length; i++){
  // for(int j=0; j<Matrix[0].length; j++){
  // if(Matrix[i][j] == key){
  // return true;
  // }
  // }
  // }
  // return false;
  // }
  // // ------------------- Spiral Matrix ----------------
  // public static void SpiralMatrix(int Mat[][]){
  // int Srow = 0;
  // int Scol = 0;
  // int Erow = Mat.length-1;
  // int Ecol = Mat[0].length-1;
  // while(Srow <= Erow && Scol <= Ecol){
  // // top
  // for(int j=Scol; j<=Ecol; j++){
  // System.out.print(Mat[Srow][j]+" ");
  // }

  // // right
  // for(int i=Srow+1; i<=Erow; i++){
  // System.out.print(Mat[i][Ecol]+" ");
  // }

  // // bottom
  // for(int j=Ecol-1; j>=Scol; j--){
  // if (Srow == Erow) {
  // break;
  // }
  // System.out.print(Mat[Erow][j]+" ");
  // }

  // // left
  // for(int i=Erow-1; i>=Srow+1; i--){
  // if (Scol == Ecol) {
  // break;
  // }
  // System.out.print(Mat[i][Scol]+" ");
  // }
  // Scol++;
  // Srow++;
  // Ecol--;
  // Erow--;
  // }
  // }
  // // -------------------- Digonal Sum -------------------
  // public static int DigonalSum(int Mat[][]){
  // int sum = 0;
  // for(int i = 0; i<Mat.length; i++){
  // for(int j=0; j<Mat[0].length; j++){
  // if (i == j) {
  // sum += Mat[i][j];
  // }else if(i+j == Mat.length-1){
  // sum += Mat[i][j];
  // }
  // }
  // }
  // return sum;
  // }
  // // ---------------- Digonal Sum Optimize --------------------\
  // public static int OptmizDigonal(int Mat[][]){
  // int Sum = 0;
  // for(int i=0; i<Mat.length; i++){
  // // print primary
  // Sum += Mat[i][i];
  // // Secondry
  // if(i != Mat.length-1-i){
  // Sum += Mat[i][Mat.length-1-i];
  // }
  // }
  // return Sum;
  // }
  // // ---------------- StairCase Search ------------------
  // public static boolean Staircase(int Mat[][], int key){
  // int row = Mat.length-1;
  // int col = 0;
  // while(row >=0 && col<=Mat[0].length-1 ){
  // if (Mat[row][col] == key) {
  // System.out.println("("+row+","+col+")");
  // return true;
  // }
  // else if(key<Mat[row][col]){
  // row--;
  // }else{
  // col++;
  // }
  // }
  // System.out.println("Not found");
  // return false;
  // }
  // // ------------------- Exersice ---------------------
  // public static void Count(int Mat[][]){
  // int count = 0;
  // for(int i=0; i<Mat.length; i++){
  // for(int j=0; j<Mat[0].length; j++){
  // if (Mat[i][j] == 7){
  // count++;
  // }
  // }
  // }
  // System.out.println("count of 7's = "+count);
  // }
  // public static void SecondRowSum(int Mat[][]){
  // int Sum = 0;
  // for(int j=0; j<Mat[0].length; j++){
  // Sum += Mat[1][j];
  // }
  // System.out.println(Sum);
  // }
  // public static int [][]Transpose(int Mat[][]){
  // int row = Mat.length;
  // int col = Mat[0].length;
  // int Trans[][] = new int [col][row];
  // for(int i = 0; i<Mat.length; i++){
  // for(int j=0; j<Mat[0].length; j++){
  // Trans[j][i] = Mat[i][j];
  // }
  // }
  // return Trans;
  // }
  // public static void print(int Mat[][]){
  // for(int i = 0; i<Mat.length; i++){
  // for(int j=0; j<Mat[0].length; j++){
  // System.out.print(Mat[i][j]+" ");
  // }
  // System.out.println();
  // }
  // }
  // public static void main(String arg[]){
  // int Mat[][] = {{1,2,7},{4,5,6},{7,8,9}};
  // print(Mat);
  // System.out.println("new Matrix");
  // print(Transpose(Mat));

  // --------------------> STRINGS <-----------------------------

  // ******************************************************************** */
  // ===== IMPORTANT FUNCTION =====
  // .equals - jb 2 valiable ko cheak krte hai tab ise use krte hai.(true/false)
  // .substring - jha hame name ko tor kr likhna chahyte us jgha use krte hai.
  // .compareTo() - case (uper/lower) ko dhyan rkhte hue compare krte hai.
  // .compareTo IgnoreCase() - simple iska use ham compare krne ke liye krte hai.
  // .toString() - StringBuilder
  // .setcharAt() - StringBuilder
  // .insert() - StringBuilder
  // .delete() - StringBuilder
  // .append() - StringBuilder
  // .replece()
  // .toCharArray() - for String array
  // *************************************************************************
  // public static boolean isPalindrom(String word){
  // int n = word.length();
  // for(int i=0; i<word.length()/2; i++){
  // if (word.charAt(i) != word.charAt(n-1-i) ) {
  // return false;
  // }
  // }
  // return true;
  // }
  // public static float SortestPath(String path){
  // int x = 0, y = 0;
  // for(int i=0; i<path.length(); i++){
  // char dir = path.charAt(i);
  // if (dir == 'E') {
  // x++;
  // }else if(dir == 'W'){
  // x--;
  // }else if (dir == 'N') {
  // y++;
  // }else{
  // y--;
  // }
  // }
  // int x2 = x*x; // x^2
  // int y2 = y*y; // y^2;
  // return (float) Math.sqrt(x2+y2); // type conversion
  // }
  // public static String SubString (String name , int si, int ei){
  // String str = " ";
  // for(int i = si; i<ei; i++){
  // str += name.charAt(i);
  // }
  // return str;
  // }
  // public static String upperCase(String str){
  // StringBuilder s = new StringBuilder(" ");
  // char ch = Character.toUpperCase(str.charAt(0));
  // s.append(ch);
  // for(int i=1; i<str.length(); i++){
  // if (str.charAt(i) == ' ' && i<str.length()-1) {
  // // add space
  // s.append(str.charAt(i)); // space
  // i++;
  // s.append(Character.toUpperCase(str.charAt(i))); // each word first character
  // }else{
  // s.append(str.charAt(i));
  // }
  // }
  // return s.toString();
  // }
  // public static String Compresion(String str){
  // String str2 = " ";

  // for(int i=0; i<str.length(); i++){
  // Integer count = 1;
  // while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1) ) {
  // count++;
  // i++;
  // }
  // str2 += str.charAt(i);
  // if (count>1) {
  // str2 += count.toString();
  // }
  // }
  // return str2;
  // }
  // public static String compp(String str){
  // StringBuilder sb = new StringBuilder(" ");
  // for(int i=0; i<str.length(); i++){
  // Integer count = 1;
  // while ( i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
  // count++;
  // i++;
  // }
  // sb.append(str.charAt(i));
  // if (count>1) {
  // sb.append(count.toString());
  // }

  // }
  // return sb.toString();
  // }
  // public static void countVowels(String str){
  // int count = 0;
  // for(int i=0; i<str.length(); i++ ){
  // char ch = str.charAt(i) ;
  // if (ch == 'a' || ch == 'e'|| ch == 'i'|| ch == 'o'|| ch == 'u') {
  // count++;
  // }
  // }
  // System.out.println("count of vowel = "+count);
  // }

  // public static void Anagram(String str, String str2){
  // if (str.length() != str2.length()) {
  // System.out.println("false");
  // }else{
  // // all character convert to lowerCase
  // str = str.toLowerCase();
  // str2 = str2.toLowerCase();
  // // crate character array
  // char arrofstr [] = str.toCharArray(); //function
  // char arrofstr2 [] = str2.toCharArray();
  // // all array in sorted form
  // Arrays.sort(arrofstr);
  // Arrays.sort(arrofstr2);
  // int flag = 0;
  // for(int i=0; i<str.length(); i++){
  // if (arrofstr[i] != arrofstr2[i] ) {
  // flag = 1;
  // break;
  // }

  // }

  // if (flag == 0) {
  // System.out.println("That is a Anagram");
  // }else{
  // System.out.println("Not a Anagram");
  // }
  // }
  // }
  // public static void main(String args[]){
  // String str ="Mahe";
  // String str2 = "Hema";
  // Anagram(str, str2);
  // System.out.println(sb);
  // sb.setCharAt(0, 'A');
  // System.out.println(sb);
  // sb.insert(6," ray");
  // System.out.println(sb);
  // sb.delete(6, 10);
  // System.out.println(sb);
  // sb.append("shaldh");
  // System.out.println(sb);
  // System.out.println(name.substring( 0, 6));
  // String name2 = "Manish"; // simple Implementation
  // String name3 = new String("Mahesh"); // unique Implementation
  // jab v ham 2 String ke value ko cheak krte hai tb hame ".equals" funcion ka
  // use krte
  // hai. agr ham "= =" ka use krenge to answer Wrong aata hai.
  // System.out.println(name.equals(name3));

  // =========================>> Bit Manipulation <<==========================

  // public static void Type(int n){
  // int bitMarks = 1;
  // if((n&bitMarks) == 0) {
  // System.out.println("Even type");
  // }else{
  // System.out.println("odd type");
  // }
  // }
  // public static int Getbits(int n , int i){
  // int bitMarks = 1<<i;
  // if ((n & bitMarks) == 0 ) {
  // return 0;
  // }else{
  // return 1;
  // }
  // }
  // public static int setBit(int n , int i){
  // int bitMarks = 1<<i;
  // return n | bitMarks;
  // }

  // public static void main(String args[]){
  // System.out.println(setBit(10, 3));
  // }
  // }

  // ============================= OOPS ======================================

  
  // public static void main(String arg[]){
    // Pen p1 = new Pen();
    // p1.setTip(5);
    // System.out.println(p1.tip);
    // p1.setColor("Red");
    // System.out.println(p1.color); 
    // Student s1 = new Student();
    // s1.setName("Mahesh");
    // s1.setHeight(6);
    // System.out.println(s1.name+" "+s1.Height);
    // Bank b1 = new Bank();
    // b1.setName("SBI");
    // b1.rupess(10000);
    // System.out.println(b1.getname());
    // System.out.println(b1.rupess());
    //Mobile m1 = new Mobile();
    
    //Mobile m4 = new Mobile(m2);
    //System.out.println(m4.name);
    // Fish shark = new Fish();
    // shark.Swim();
    //Student s1 = new Student();
    
    //System.out.println(s1.infoSum(1, 0 , 3));
    // Dolphin d1 = new Dolphin();
    // d1.size = 120;
    // d1.eat();
    // System.out.println(d1.size);
    //Shark s1 = new Shark();
    // System.out.println(s1.color = "white"); 
    // s1.size = 130;
    // System.out.println(s1.size);
    //s1.eat();
//   }
// }
// run time Polymorphism
// Single level inheritance
// class Shark{
//   void eat(){
//     System.out.println("shark eat");
//   }
// }
// class Dolphin extends Shark{
//   int size;
// }
// class Penguin extends Shark{
//   String color; 
// }
// class Starfish extends Penguin{
//   int fins;
// }
// class Woman extends Starfish{
//   int age;
// }

// class Student{
  
//    int  infoSum(int a , int b){
//     return a+b;
//   }
//    int infoSum(int a , int b ,int c){
//     return a+b+c;
//   }
//   int infoSum(int a, int b, int c, int d){
//     return a+b+c+d;
//   }
//   // non-parameterized Constructer
//   Student(){
    // System.out.println("hema");
    // System.out.println("Mahesh");
  //}
  // parameterized Constructer
  // Student( String name, int roll){
    
  //   this.name = name;
  //   this.roll = roll;
  // }
  // // copy Constructer
  // Student(Student s2){
  //   this.name = s2.name;
  //   this.roll = s2.roll;
  // }
//}

// class Animal{
//   String name ;
//   void setName(){
//   System.out.println("mahesh");
//   }
// }
// class Fish extends Animal{
//  int fins;
//  void Swim(){
//     System.out.println("fish");
//   }
// }
// class Pen {
//     int tip;
//     String color;

//     void setTip(int newTip) {
//       tip = newTip;
//     }

//     void setColor(String newColor) {
//       color = newColor;
//     }
//   }
//   class Student {
//     String name;
//     int Height;

//     String setName(String newname){
//       return name = newname;
//     }
//     int setHeight(int newHeight){
//       return Height = newHeight;
//     }
//   }
//   class Bank{
//     private String name;
//     private int rupess;

//     // get
//       String getname(){
//         return this.name;
//       }
//       int rupess(){
//         return this.rupess;
//       }
//     //set
//     void setName(String newNmae){
//       this.name = newNmae;
//     }
//     void rupess(int newrupess){
//       rupess = newrupess;
//     }
//   }
//   class Mobile{
//     String name;
//     int price;
    
//     // Non-parameterized Constructer
//     Mobile(){
//     String name = "Mahesh";
//     System.out.println(name);
//     }
//    //parameterized Constructer
//     Mobile(String newName){
//     this.name = newName;
//   }
  

//   }
//-----------------------------  Recursion  ---------------------------

// -------------------------  IncresingOrder  -------------------------
// public static void Incresing(int num){
//   //bs
//   if (num==1) {
//     System.out.println(1);
//     return;
   
//   }
//   Incresing(num-1);
//   System.out.println(num);
// }
// //------------------------  DecresingOrder ----------------------------
//  public static void Decresing(int num){
//   if(num==1){
//     System.out.println(1);
//     return ;
//   }
//   System.out.println(num);
//   Decresing(num-1);
//  }
//  // -----------------------  Table ----------------------------
//  public static void Table( int num, int i){
//   if (i>10) {
//     return;
//   }
//   System.out.println(num+"x"+i+"="+num*i);
//   Table(num,i+1);
// }
// //------------------  Factorial  --------------------------------------
// public static int Factorial(int num){
//   if (num==0) {
//     return 1;
//   }
//   int factNm1 = Factorial(num-1);
//   return factNm1*num;
// }
// //---------------------  Sum of N number ------------------------------
// public static int SumofN(int num){
//   if (num==1) {
//     return 1;
//   }
//   int nm1 = SumofN(num-1);
//   return num+nm1;
// }
// // ------------------------   Fibonachi  ------------------------------
// public static int Fibonachi(int num){
//   if ((num==0) || (num==1)) {
//     return num;
//   }
//   int FibNm1 = Fibonachi(num-1);
//   int FibNm2 = Fibonachi(num-2);
//   return FibNm1+FibNm2;
// }
// // -----------------------------  Sorted  ---------------------------
// public static boolean Sort(int num[],int i){
//   if (i==num.length-1) {
//     return false;
//   }
//   if (num[i]>num[i+1]) {
//     return true;
//   }
//   return Sort(num, i+1);
  
// }
// //  -----------------------------  First Ocurence  --------------------------
// public static int lastOcurence(int arr[], int num, int i){
//   if (i==arr.length-1) {
//     return -1;
//   }
//   int found = lastOcurence(arr, num, i+1);
//   if (found != -1) {
//     return found;
//   }
//   if (arr[i] == num) {
//     return i; 
//   }

// }
// public static void main(String arg[]){
// }
// }

//--------------------------  Hashmap  ------------------------------

  // public static void main(String arg[]){
  //  TreeMap<String,Integer>map = new TreeMap<>();
  //   map.put("IND", 120);
  //   map.put("AUS", 100);
  //   map.put("CNA", 130);
  //   map.put("PAK", 110);
  //   System.out.println(map);
    // Set<String>keys = map.keySet();
    // for (String k : keys) {
    //   System.out.println(k+"="+map.get(k));
    // }
    // System.out.println(map.get("AUS"));
    // System.out.println(map.get("PAK"));
    // System.out.println(map.containsKey("IND"));
    // map.remove("PAK");
    // System.out.println(map.containsKey("PAK"));
    // map.clear();
    
  //  -----------------   Arrays  ------------------------------------

  // public static int LinearSearch(int number[], int key){
  //   for(int i=0; i<number.length; i++){
  //       if (number[i] == key) {
  //           return i;
  //       }
  //   }
  //   return -1;
  // }
  // public static int largest(int number[]){
  //   int maxValu = Integer.MIN_VALUE;
  //   for(int i=0; i<number.length; i++){
  //     if (maxValu<number[i]) {
  //        maxValu = number[i];
  //     }
  //   }
  //   return maxValu;
  // }
  // public static int smallest(int number[]){
  //   int minvalue = Integer.MAX_VALUE;
  //   for(int i=0; i<number.length; i++){
  //     if (minvalue>number[i]) {
  //         minvalue = number[i];
  //     }
  //   } 
  //   return minvalue;
  // }
//   public static int BinarySearch(int number[], int key){
//     int start = 0 ;
//     int  end = number.length;
//     while (start < end) {
//       int mid = start+(end-start)/2;
//       if (number[mid] == key ) {
//         return mid;
//       }  
//        if (number[mid] < key) {
//         start = mid+1;
//       }else{
//         end = mid-1;
//       }
      
//     }
// return -1;
//   }
// public static void Reverse(int number[]){
//   int first = 0;
//   int last = number.length-1;
//   while(first<last){
//       int temp = number[last];
//       number[last] = number[first];
//       number[first] = temp;
//       first++;
//       last-- ;
//     }
    
//   }
  

  // public static void printArr(int number[]){
  //   for(int i=0; i<number.length; i++){
  //     System.out.print(number[i]+" ");
  //   }
  //   System.out.println();
  // }

// public static void Pair(int arr[]){
//   int totalpair = 0;
//   for(int i=0; i<arr.length; i++){
//     int start = arr[i];
//     for(int j=i+1; j<arr.length; j++){
//       System.out.print("("+start+","+arr[j]+")");
//       totalpair++;
//     }
//     System.out.println();
//   }
//   System.out.println("total pair = "+totalpair);
// }
// public static void Subarray(int arr[]){
//   int totalSubArray = 0;
//   for(int i=0; i<arr.length; i++){
//     int start = i; 
//     for(int j=i; j<arr.length; j++){
//       int end = j;
//       for(int k = start; k<=end; k++){
//         System.out.print(arr[k]+" ");
//       }
//       System.out.println();
//     }
//     System.out.println();
//   }
//   System.out.println("Total sub Array = "+ totalSubArray);
// }

// // ---------------------  Array part - 2 ------------------------

// public static void SubarraySum(int arr[]){
//   int maxSum = Integer.MIN_VALUE;
//   int currSum = 0;
//   for(int i=0; i<arr.length; i++){
//     int start = i; 
//     for(int j=i; j<arr.length; j++){
//       int end = j;
//       currSum = 0;
//       for(int k = start; k<=end; k++){
//         currSum += arr[k];
//       }
//         if (maxSum < currSum) {
//           maxSum = currSum;
//         }
//     }
//   }
//   System.out.println("Max SubArray Sum = "+maxSum);
// }
// public static int Kadance(int arr[]){
//   int currSum = 0;
//   int maxSum = Integer.MIN_VALUE;
//   for(int i=0; i<arr.length; i++){
//     currSum += arr[i];
//   }
//   if (currSum < 0 ) {
//     currSum = 0;
//   }
//   return Math.max(maxSum, currSum);
// }

// public static int TrappingRainWater(int height[]){
//   int n = height.length;
//   int totalWaterTraped = 0;
//   int leftmax []= new int [n];
//   leftmax[0] = height[0];
//   for(int i=1; i<height.length; i++){
//     leftmax[i] = Math.max(leftmax[i-1], height[i]);
//   }

//   int rightmax [] = new int[n];
//   rightmax[n-1] = height[n-1];
//   for(int i=n-2; i>=0; i--){
//     rightmax[i] = Math.max(rightmax[i+1], height[i]);
//   }
//   for(int i=0; i<n; i++){
//     int trapedWaterHeight = Math.min(leftmax[i],rightmax[i]);
//     totalWaterTraped +=trapedWaterHeight-height[i];
//   }
//   return totalWaterTraped;
// }
  
// public static int StockProfit(int price[]){
//   int maxProfit = 0;
//   int buyPrice = Integer.MAX_VALUE;
//   for(int i=0; i<price.length; i++){
//     if (buyPrice<price[i]) {
//       int currdayprofit = price[i]-buyPrice;
//       maxProfit = Math.max(maxProfit,currdayprofit);
//     }else{
//       buyPrice = price[i];
//     }
//   }
//   return maxProfit;
// }
// // TC = O(n^2)
// public static boolean Appearing(int arr[]){
//   for(int i=0; i<arr.length; i++){
//     for(int j=i+1; j<arr.length; j++){
//       if (arr[i] == arr[j]) {
//         return true;
//       }
//       }
//     }
//     return false;
//   }
//   // better Approach  TC = O(nlogn)
//   public static boolean betterApproach(int arr[]){
//     Arrays.sort(arr);
//     for(int i=0; i<arr.length-1; i++){
//       if (arr[i] == arr[i+1]) {
//         return true;
//       }
//     }
//     return false;
//   }
//   // TC = O(n)
//   public static boolean bestTimeApproach(int arr[]){
//     HashSet<Integer>set = new HashSet<>();
//     for(int i=0; i<arr.length-1; i++){
//       if (!set.contains(arr[i])) {
//         return true;
//       }
//     }
//     return false;
//   }
// // ----------------------------   2D Array   -------------------------

// public static void Spiral(int arr[][]){
//   int sumOfSpiral = 0;
//   int srow = 0 , erow =arr.length-1;
//   int scol = 0 , ecol = arr[0].length-1;
//   while (srow<=erow && scol<=ecol) {
//     // top
//     for(int j=scol; j<=ecol; j++){
//       System.out.print(arr[srow][j]+" ");
//       sumOfSpiral += arr[srow][j];
//     }
//     // Right
//     for(int i=srow+1; i<=erow; i++){
//       System.out.print(arr[i][ecol]+" ");
//       sumOfSpiral += arr[i][ecol];
//     }
//     //Bottom
//     for(int j=ecol-1; j>=scol; j--){
//       if (srow==erow) {
//         break;
//       }
//       System.out.print(arr[erow][j]+" ");
//       sumOfSpiral += arr[erow][j];
//     }
//     // Left
//     for(int i=erow-1; i>=srow+1; i--){
//       if (scol==ecol) {
//         break;
//       }
//       System.out.print(arr[i][scol]+" ");
//       sumOfSpiral += arr[i][scol];
//     }
//     srow++;
//     scol++;
    
//     ecol--;
//     erow--;
//     System.out.println();
//   }
//   System.out.println("Sum of Spiral Number = "+sumOfSpiral);
// }
// public static int DigonalSum(int arr[][]){
//  int sum = 0;
//  for(int i=0; i<arr.length; i++){
//     for(int j=0; j<arr[0].length; j++){
//       if (i == j) {
//         sum+=arr[i][j];
//       }else{
//       if (i+j == arr.length-1) {
//         sum+=arr[i][j];
//       }
//     }
//   }
//   }
//   return sum;
// }
// //------------------   Optimize Method ----------------------
// public static int digonalSum(int arr[][]){
//   int sum =0;
//   for(int i=0; i<arr.length; i++){
//     sum+=arr[i][i];
  
//   if (i!= arr.length-1-i) {
//     sum +=arr[i][arr.length-i-1];    
//   }

//   }
//   return sum;
// }
// public static boolean SearchKey(int arr[][], int key){
//   // Search with bottom
//   int row = arr.length-1, col=0;
// while (row>=0 && col<=arr[0].length-1) {
//    if (arr[row][col] == key) {
//     return true;
//    }
//    if (key<arr[row][col]) {
//     // move top
//     row--;
//    }else{
//     col++;
//    }
// }
// return false;
// }

// public static int SumofSecondRow(int arr[][]){
//   int sum  = 0;
//   for(int j=0; j<arr[0].length; j++){
//     sum+=arr[1][j];
//   }
//   return sum;
// }

// public static int[][] Transform(int arr[][]){
//   int row = arr.length;
//   int col = arr[0].length;
//   int transF [][] = new int [col][row];
//   for(int i=0; i<row; i++){
//     for(int j=0; j<col; j++){
//       transF[j][i] = arr[i][j];
//     }
//   }
//  return transF;
// }
// public static void PrintArr(int arr[][]){ 
//  for(int i=0; i<arr.length; i++){
//   for(int j=0; j<arr[0].length; j++){
//     System.out.print(arr[i][j]+" ");
// }
// System.out.println();
// }
// }
//   public static void main(String[] args) {
//   int arr[][] = {{1,2,3},{5,6,7}};
//   PrintArr(arr);
//   System.out.println("new TransForm Matrix ---->");
//   PrintArr(Transform(arr));
//   }
// }

// ---------------------  String -------------------------------
public static boolean isPalindrom(String str){
  int n = str.length();
  for (int i = 0; i <= str.length()/2; i++) {
    char ch = str.charAt(i);
    if (ch == str.charAt(n-i-1)) {
       return true;
    }
  }
  return false;
}
public static void Print(String str){
  for (int i = 0; i < str.length(); i++) {
    System.out.println(str.charAt(i));
  }
  System.out.println();
}
public static int SortestPath(String str){
  int X = 0;
  int Y = 0;
  for(int i=0; i<str.length(); i++){
    char ch = str.charAt(i);
    if (ch == 'E') {
      X++;
    }else if (ch == 'W') {
      X-- ;
    }else if (ch == 'N') {
      Y++;
    }else{
      Y--;
    }
  }
  int X2 = X*X;
  int Y2 = Y*Y;
  return (int)Math.sqrt(X2+Y2);
}
public static boolean Anagram(String str1, String str2){
  char Arrstr1[] = str1.toCharArray(); 
  char Arrstr2[] = str2.toCharArray(); 
  Arrays.sort(Arrstr1);
  Arrays.sort(Arrstr2);
  for(int i=0; i<Arrstr1.length; i++){
    if (Arrstr1.length != Arrstr2.length && 
       Arrstr1[i] != Arrstr2[i]) {
    return false;
  }
  }
  return true;
}
public static int CountVowels(String str){
  int count = 0;
  for(int i=0; i<str.length(); i++){
    char ch = str.charAt(i);
    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
      count++;
    }
  }
  return count;
}
public static void LargestString(String str[]){
  String largest = str[0];
  for(int i=0; i<str.length; i++){
    if(largest.compareTo(str[i])<0){
      largest = str[i];
    }
  }
System.out.println(largest+" ");
}
public static String toUpperCase(String str){
  StringBuilder sb = new StringBuilder(" ");
  char ch = Character.toUpperCase(str.charAt(0));
  sb.append(ch);
  for(int i=1; i<str.length(); i++){
    if (str.charAt(i) == ' '&& i<str.length()-1) {
      sb.append(str.charAt(i));  //space
      i++;
      sb.append(Character.toUpperCase(str.charAt(i)));
    }else{
      sb.append(str.charAt(i)); 
    }
  }
  return sb.toString();
}
public static String Compresion(String str){
  StringBuilder newsb = new StringBuilder(" ");
  for(int i=0; i<str.length(); i++){
    Integer count = 1;
     while (i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
      count++;
      i++;
     }
     newsb.append(str.charAt(i));
     if (count>1) {
      newsb.append(count.toString());
     }
  }
  return newsb.toString();
}
public static void main(String[] args) {
  String str = "i aam a veryyy niceee perrrson ";
  System.out.println(Compresion(str));

}
}