import java.util.*;
public class Leetcode {
    // public static void Twosum(int nums[], int target){
    //     int n = nums.length;
    //     for(int i=0; i<n-1; i++){
    //         for(int j=i+1; j<n; j++){
    //             if (nums[i]+nums[j] == target) {
    //                 System.out.println("{"+i+","+j+"}");
    //             }
    //         }
    //     }
    // }
    // ------------  Batter approach  O(n)  -----------------
    // ---------------  palindrom ----------------------
//     public static boolean ispalindrom(int x){
//         if (x<0) {
//             return false;
//         }
//         int temp = x;
//         int reverse = 0;
//         while(temp!=0){
//         int lastdigt = temp%10; 
//         reverse = (reverse*10)+lastdigt;
//         temp = temp/10;
//         }
//         if (x == reverse ) {
//             return true;
//         }else{
//             return false;  
//         }
        
//     }
//     public static void main(String arg[]){
//         int temp = -101;
//         if(ispalindrom(temp)){
//             System.out.println("that is palindrom");
//         }else{
//              System.out.println("not a palindrom");
       
//     }
// }

// --------------------  validparentheses  -------------------------
    // public static boolean validparentheses(String str){
    //     Stack<Character>s = new Stack<>();
    //     for(int i=0; i<str.length(); i++){
    //         char ch = str.charAt(i);
    //         if (ch == '(' || ch == '{' || ch == '[') {
    //             s.push(ch);
    //         }else{
    //             if (s.isEmpty()) {
    //                 return false;
    //             }
    //             if (s.peek() == '(' && ch == ')' || 
    //             s.peek() == '{' && ch == '}' ||
    //             s.peek() == '[' && ch == ']' ) {
    //                s.pop(); 
    //             }else{
    //                 return false;
    //             }
    //         }
          
    //     } 
    //      if (s.isEmpty()) {
    //             return true;
    //         }else{
    //             return false;
    //         }
    // }
    // public static void main(String arg[]){
    //     String str = new String();
    //     System.out.println(validparentheses("{}[]()"));
    // }


    //----------------------  Roman to Integer  -----------------------

    // public static int RomanToInteger(String str){
    //     HashMap<Character,Integer>map = new HashMap<>();
    //     map.put('I', 1);
    //     map.put('V', 5);
    //     map.put('X', 10);
    //     map.put('L', 50);
    //     map.put('C', 100);
    //     map.put('D', 500);
    //     map.put('M', 1000);
    //     int ans = 0;
    //     for(int i=0; i<str.length(); i++){
    //         if (i<str.length()-1 && map.get(str.charAt(i))<map.get(str.charAt(i+1))){
    //             ans-= map.get(str.charAt(i));
    //         }else{
    //             ans+= map.get(str.charAt(i));
    //         }
    //     }
    //     return ans;
    // }
    // public static void main(String arg[]){
    //     String str = "MCD";
    //     System.out.println(RomanToInteger(str));
    // }


    // -------------------------  CHEACK Palindrom  -----------------------

    // public static boolean Palindrom(int number){
    //     int temp = number;
    //     int reverse = 0;
    //     if (number <0) {
    //         return false;
    //     }
    //     while (temp != 0) {
    //         int lastDigt = temp%10;
    //         reverse = (reverse*10)+lastDigt;
    //         temp = temp/10;
    //     }
    //     if (number == reverse) {
    //         return true;
    //     }else{
    //         return false;
    //     }
    // }
    // public static void main(String[] args) {
    //     int number ;
    //     System.out.println(Palindrom(212));
    // }

    // ------------------------  ---------------------------
    
}