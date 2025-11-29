import java.util.*;
public class bits {
//     public static void OddorEven(int n){
//         int bitMacks = 1;
//         if((n & bitMacks) == 0){
//             System.out.println("even number");
//         }else{
//             System.out.println("odd number");
//         }
//     }
//     public static int getith(int n, int i){
//         int bitMacks = 1<<i;
//         if((n&bitMacks)==0){
//             return 0;
//         }else{
//             return 1;
//         }
//     }
//     // public static int setithbit(int n , int i){
//     //     int bitMacks = 1<<i;
//     //     return n | bitMacks;
//     // }
//     // public static int clearithBit(int n,int i){
//     //     int bitmaks = ~(1<<i);
//     //     return n&bitmaks;
//     // }
//     public static int setithBit(int n, int i){
//         int bitmaks = 1<<i;
//         return n|bitmaks;
//     }
//     public static int clearithBit(int n, int i){
//         int bitmaks = ~(1<<i);
//         return n&bitmaks;
//     }
//     public static int updateBit(int n, int i, int newBit){
//        // --->> newbit = 0 or 1 only
//         // if(newBit == 0){
//         //     return clearithBit(n, i);
//         // }else{
//         //     return setithBit(n, i);
//         // }
//         n=clearithBit(n, i);
//         int bitmaks = newBit<<i;
//         return n | bitmaks;
//     }
//     public static int cleariBit(int n, int i){
//         int bitmaks = (~0)<<i;
//         return n & bitmaks;
//     }
//     public static int clearbitRange(int n, int i, int j){
//         int a = ((~0)<<(j+1));
//         int b = (1<<i)-1;
//         int bitmaks = a | b;
//         return n & bitmaks;
//     }
//     public static int countsetbits(int n){
//         int count = 0;
//         while(n>0){
//             if((n&1)!=0){
//                 count++;
//             }
//             n=n>>1;
//         }
//         return count;
//     }
//    // public static void powerof2(int n){
//     // if(((n) & (n-1))==0){
//     //     System.out.println("its a power of 2"); 
//     // }else{
//     //     System.out.println("its not a power of 2");
//     // }
//     // }
//     public static boolean powerof2(int n){
//         return (n&(n-1)) == 0;
//     }
    // public static void OddorEven(int n ){
    //       if((n&1)==0){
    //         System.out.println("Even number");
    //       }else{
    //         System.out.println("Odd number");
    //       }
    // }
    // public static int getith(int n, int i){
    //     int bitmaks = 1<<i;
    //     if((n & bitmaks)==0 ){
    //         return 0;
    //     }else{
    //         return 1;
    //     }
    // }
    // public static int setith(int n, int i){
    //     int bitmaks = 1<<i;
    //     return n|bitmaks;
    // }
    // public static int clearith(int n , int i){
    //     int bitmaks = ~(1<<i);
    //     return n&bitmaks;
    // }
    // public static int updateithBit(int n, int i, int newbit){
    //    if(newbit==0){
    //     return clearith(n,i);
    //    }else{
    //     return setith(n, i);
    //    }
    //    // n = clearith(n, i);
    //     // int bitmaks = newbit<<i;
    //     // return n|bitmaks;
    // }
    // public static int lastibit(int n, int i){
    //     int bitmaks = 1<<i;
    //     return n&bitmaks;
    // }
    // public static int clearlastibit(int n , int i){
    //     int bitmas  = ((~0)<<i);
    //     return n&bitmas;
    // }
    // public static void not(int n){
    //     System.out.println("n + 1 = "+-~n );
    // }

    // upper case to lower case
   
     public static void main(String arg[]){
      for(char ch = 'A'; ch<='Z'; ch++){
        System.out.print((char)(ch | ' ')+" ");
      }
    }
        // int n=9;
    // System.out.println("n = 9 + 1 = "+-~n);
    //  }
        // int a = 3; int b = 5; 
    // a = a^b;
    // b = a^b;
    // a = a^b;
    // System.out.println("a = "+a+" "+"b = "+b);
    // }
       
        // not(-6);
        // int a = 2;
        // int b = 3;
        // a = a^b;
        // b=a^b;
        // a = a^b;
        // System.out.println("a = "+a+" "+"b = "+b);
                //  System.out.println(clearlastibit(15,2));
        //System.out.println(countsetbits(10));
        // OddorEven(6);
        // OddorEven(11);
        // // & = multipication
        // | = addition
        // ^ = same same = 0;
        //~ = not
        // a<<b = poduct ko left ki or khich te hai
        // a>>b = product ko right ki or sift kro
 //    for(char ch = 'A'; ch<='Z'; ch++){
    //        System.out.println((char)(ch|' '));
    //    }
       // System.out.println(4>>3);
     }

