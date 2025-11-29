import java.rmi.server.SocketSecurityException;
import java.util.*;
public class DailyRevision {
public static int TrappingWater(int Height[]){
    int trappedWater = 0;
    int n = Height.length;
    int leftMax [] = new int [n];
    leftMax[0] = Height[0];
    for(int i=1; i<n; i++){
        leftMax[i] = Math.max(Height[i] , leftMax[i-1]);
    }
    int rightMax [] = new int [n];
    rightMax[n-1] = Height[n-1];
    for(int i=n-2; i>=0; i--){
        rightMax[i] = Math.max(Height[i], rightMax[i+1]);
    }
    for(int i=0; i<n; i++){
         int waterHeight = Math.min(leftMax[i],rightMax[i]);
   
   trappedWater += waterHeight - Height[i];
   }  
 return trappedWater;
}   
public static int kadance(int Height[]){
    int currSum = 0;
    int MaxSum = Integer.MIN_VALUE;
    for(int i=0; i<Height.length; i++){
        currSum += Height[i];
        if (currSum < 0) {
            currSum = 0;
        }
        MaxSum = Math.max(MaxSum , currSum);
    }
    return MaxSum;
}
public static void maxSubarraySum(int Height[]){
    int maxSum = Integer.MIN_VALUE;
    int currSum = 0;
    for(int i=0; i<Height.length; i++){
        int start = i;
        for(int j = i; j<Height.length; j++){
            int end = j;
            currSum = 0;
            for(int k=start; k<=end; k++){
                currSum += Height[k];
                System.out.print(Height[k]+" ");
            }
            System.out.println();
            System.out.println("curr sum = "+currSum);
            maxSum = Math.max(maxSum,currSum);
        }
        System.out.println();
    }
    System.out.println("Max Sum = "+maxSum);
}
public static int Sell_Buy(int Price[]){
    int buyPrice = Integer.MAX_VALUE;
    // selling price -> price
    int Maxprofit = 0;
    for(int i=0; i<Price.length; i++){
        if (buyPrice<Price[i]) {
            int currprofit = Price[i]-buyPrice;
             Maxprofit = Math.max(Maxprofit, currprofit);
        }else{
            buyPrice = Price[i];
        }
   
    }
    
    return Maxprofit;
}
public static boolean twoice(int price[]){
    for(int i=0; i<price.length; i++){
        for(int j=i+1; j<price.length; j++){
            if (price[i] == price[j]) {
                return true;
            }
        }
    }
    return false;
}
public static void Spiral(int arr[][]){
int Srow = 0;
int Scol = 0;
int Erow = arr.length-1;
int Ecol = arr[0].length-1;
while(Srow<=Erow && Scol<=Ecol){   
// top
for(int j=Scol; j<=Ecol; j++){
    System.out.print(arr[Srow][j]+" ");
}
// right
for(int i=Srow+1; i<=Erow; i++){
    System.out.print(arr[i][Ecol]+" ");
}
// Bottom
for(int j=Ecol-1; j>=Scol; j--){
    if (Srow == Erow) {
        break;
    }
    System.out.print(arr[Erow][j]+" ");
}
// left
for(int i=Erow-1; i>=Srow+1; i--){
    if (Scol == Ecol) {
        break;

    }
    System.out.print(arr[i][Scol]+" ");
}
 Scol++;
 Srow++;
 Ecol--;
 Erow--;
}
}
public static void DigonalSum(int arr[][]){
    int sum = 0;
    for(int i = 0; i<arr.length; i++){
        for(int j=0; j<arr.length; j++){
            // primary
            if (i == j){
             sum += arr[i][j];
            }
            else if (i+j == arr.length-1) {
                sum += arr[i][j];
            }
        }
    }
    System.out.println("Sum = "+sum);
}
public static void Optimiz(int arr[][]){
    int sum = 0;
    for(int i = 0; i<arr.length; i++){
        sum += arr[i][i];
        if (i != arr.length-1-i) {
            sum += arr[i][arr.length-1-i];
        }
    }
    System.out.println("Sum = "+sum);
}
public static boolean StairCase(int arr[][] , int key){
  int row = arr.length-1;
  int col = 0;
  while (row >= 0 && col<=arr[0].length-1) {
    if (arr[row][col] == key) {
        
        System.out.println("index = ("+row+","+col+")");
        return true;
    }
    else if (key<arr[row][col]) {
        row--;
    }else{
        col++;
    }
  }
  System.out.println("Not Found  ");
  return false;
}
public static int [][] Transpoes(int arr[][]){
    int row = arr.length;
    int col = arr[0].length;
    int Trans[][] = new int [col][row];
    for(int i = 0; i<row; i++){
        for(int j = 0; j<col; j++){
            Trans[j][i] = arr[i][j];
        }
    }
    return Trans;
}
public static void print(int arr[][]){
    for(int i = 0; i<arr.length; i++){
        for(int j = 0; j<arr[0].length; j++){
            System.out.print(arr[i][j]+"  ");
        }
        System.out.println();
    }
}
// --------------------- Strings -----------------------------------
public static boolean isPalindrom(String str){
    int n = str.length();
    for(int i=0; i<n/2; i++){
        if (str.charAt(i) != str.charAt(n-1-i)) {
            return false;
        
        }
    }
    return true;
}
public static float path(String str){
    int x = 0; int y = 0;
    for(int i=0; i<str.length(); i++){
        char dir = str.charAt(i);
        if (dir == 'E') {
            x++;
        }else if (dir == 'W') {
            x--;
        }else if (dir == 'N') {
            y++;
        }else{
            y--;
        }
    }
    int x2 = x*x;
    int y2 = y*y;
    return (float)Math.sqrt(x2+y2);
}
public static String firstCapital(String str ){
    StringBuilder sb = new StringBuilder(" ");
char ch = str.charAt(0);
sb.append(Character.toUpperCase(ch));
for(int i=1; i<str.length(); i++){
   if (str.charAt(i) == ' ' && i<str.length()) {
     sb.append(str.charAt(i));
     i++;
     sb.append(Character.toUpperCase(str.charAt(i)));
   }else{
    sb.append(str.charAt(i));
   }
}
return sb.toString();
}
public static String Compression(String str){
    StringBuilder sb = new StringBuilder(" ");
    for(int i=0; i<str.length()-1; i++){
        Integer count = 1;
        // agr ham while loop lagte hai to hame proper size dena parta hai
        // agr ham if lagate hai to hame size n dene se v ho jata hai
        while (i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
            count++;
            i++;
        }
        sb.append(str.charAt(i));
        if (count >1) {
            sb.append(count.toString());
        }
    }
    return sb.toString();
}
public static void vowel(String str){
   int count = 0;
    for(int i=0; i<str.length(); i++){
        char ch = str.charAt(i);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            count++;
        }
    }
    System.out.println(count);
}
public static void Anagram(String str, String str2){
    if (str.length() != str2.length()) {
        System.out.println("Not a Anagram");
    }else{
        str = str.toLowerCase();
        str2 = str2.toLowerCase();
        // make String array
        char strarray1 [] = str.toCharArray();
        char strarray2 [] = str2.toCharArray();
       //sort the array
       Arrays.sort(strarray1);
       Arrays.sort(strarray2);
       // loop in str string 
       int flag = 0;
       for(int i=0; i<str.length(); i++){
        if (strarray1[i] != strarray2[i]) {
            flag = 1;
            break;
        }
       }
       if (flag == 0) {
        System.out.println("it's a Anagram");
        
       }else{
        System.out.println("Not a Anagram");
       }
    }
}
public static void main(String args[]){
    String str = "mahe";
    String str2 = "hema";
    Anagram(str, str2);
}
}
