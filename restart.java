// import java.util.*;
// public class restart {
// public static void main(String arg[]) {
//     Scanner sc=new Scanner(System.in);
//     System.out.println("enter your incom \n");
//     int income = sc.nextInt();
//     int tax;
//     if(income<500000){
//         tax=0;
//     }else if(income>500000&&income<1000000){
//         tax = (int)(income*0.1);
//     }else if(income>1000000&&income<2000000){
//         tax = (int)(income*0.2);
//     }else{
//         tax = (int)(income*0.3);
//     }
//     System.out.println("your tax is-->"+tax);
// }
// }
// import java.util.*;
// public class restart{
//  public static void main(String arg[]){
//     Scanner sc = new Scanner (System.in);
//     System.out.print("enter a number ");
//     int a = sc.nextInt();
//     System.out.print("enter a number");
//     int b = sc.nextInt();
//     System.out.print("operator");
//     char operator = sc.next().charAt(0);
//     switch(operator){
//         case '+': System.out.print(+a+b);
//         break;
//         case '-': System.out.print(+a-b);
//         break;
//         case '*': System.out.print(a*b);
//         break;
//         case '/': System.out.print(a/b);
//         break;
//         case '%': System.out.print(a%b);
//         break;
//         default: System.out.print("its a very small calculeter so peles enter only +,-,*,/,%");
//     }
//     }
//  }
// int number=1;
// int sum =0;
// int num =sc.nextInt();

// for(int i=1; i<=num; i++){
//     sum =sum+i;
// }
// System.out.println(sum);
//  }
// }

// while(number<=num){
//   sum=sum+number;
//   number++;
// }
// System.out.print(sum);
//  }
// }
// import java.util.*;
// public class restart{
//  public static void main(String arg[]){
//   Scanner sc = new Scanner (System.in);    
//   int number = sc.nextInt();
//   String type = (number%2==0)?"even":"odd";
//   System.out.println(type);
//  }
// }
// int number = 1;
// int sum=0;
// int n= sc.nextInt();
// while(number<=n){
//   sum =sum + number;
//   number++;
// }
//  System.out.println(sum);
// }
// }
// int n= 987654321;
// int rev = 0;
// while(n>0){
//     int lastdigit = n%10;
//     rev=(rev * 10)+lastdigit;
    
//     n =n/10;
//  }System.out.print(rev);
// }

// }
//    int lastdigit = n%10;
//    System.out.print(lastdigit+" ");

// // for removing number
// n= n/10;
// }
// System.out.println();
//  }
// }
// for(int i = 1; i<=10; i++){
//   if(i==5){
//     continue;
//   }
//   System.out.println(i);
//  do{
//   System.out.println("plz enter your number:");
// int num=sc.nextInt();
//   if(num%10==0){
//       break;
//   }
//   System.out.println(num);
// }while(true);
  
// }
//  }
// do{
//   System.out.println("plz enter your number:");
// int num=sc.nextInt();
//   if(num%10==0){
//       continue;
//   }
//   System.out.println(num);
//   num++;
// }while(true);
  
// }
//  }
// ----> print a prime number <-----
//  import java.util.*;
//  public class restart{
//    public static void main(String arg[]){
//     Scanner sc = new Scanner(System.in);
//      System.out.println("enter number for check the number prime or not-->");
//      int n = sc.nextInt();
//      if(n==2){
//       System.out.println("number is prime");
//      }else{
//       boolean isprime = true;
//       for(int i =2; i<=Math.sqrt(n); i++){
//         if(n%i==0){
//           isprime = false;
//         }
//       }
//       if(isprime==true){
//         System.out.println("number is prime");
//       }else{
//         System.out.println("not a prime number");
//       }
//      }
//    }
//  }
// import java.util.*;

// import javax.swing.SpringLayout;
// public class restart{
//   public static void main(String arg[]){
//     Scanner sc= new Scanner (System.in);
//     System.out.println("enter a number ");
//     int num = sc.nextInt();
//     if(num==2){
//       System.out.println("is a prime number");
//     }else{
//       boolean isprime = true;
//       for(int i=2; i<=Math.sqrt(num); i++){
//         if (num%i==0){
//           isprime = false;
//         }
//       }
//       if(isprime == true){
//         System.out.println("is a prime number");
//       }else{
//         System.out.println("not a prime number");
//       }
//     }
//   }
// }
// int num = sc.nextInt();
// while(num>0){
//   int lastdigit = num%10;
//   System.out.print(lastdigit+" ");
//   num = num/10;
// }
// //System.out.println("\n");
//   }
// }


// int rev = 0;
// System.out.println("enter a number");
// int num = sc.nextInt();
// while(num>0){

  
// int lastdigit = num%10;
// rev  = (rev *10)+lastdigit;
// num = num/10;
// }
// System.out.println(rev);

//   }
// }
// int n = 4;
//  // outer loop
//  for(int i=1; i<=n; i++ ){
//   for(int j=1; j<=n-i+1; j++){
//     System.out.print(" POISON ");
//   } 
//   System.out.println();
//  }
// }
// }
// int n = sc.nextInt();

// for(int i=1; i<=n; i++){
//   for(int j=1; j<=i; j++){
//     System.out.print(j);
   
//   }
//   System.out.println();
// }
//   }
// }
//  import java.util.*;
//  public class restart{
//   public static void main(String arg[]){
//    Scanner sc = new Scanner (System.in);
//    char ch = 'A';
//    int n= sc.nextInt();
//    //outer loop
//    for(int i=1; i<=n; i++){
//      for(int j=1; j<=i; j++){
//       System.out.print(ch);
//     ch++;
//      }
//      System.out.println();
//    }
//   }
// }
//    for(int i=1; i<=n; i++){
//     for(int j=1; j<=i; j++){
//       System.out.print(ch);
//       ch++;
//     }
//     System.out.println();
//    }
//   }
// }
//  import java.util.*;
//  public class restart{ 
 
  // public static void printhello(){
     
  //   System.out.println("happy new year !!");
  //   System.out.println("lets party");
  //   public static int printsum(int a, int b){
    
  //   int sum = a+b;
  //   return sum;
  // }
//   public static int calculatediv(int a, int b){
//     int div = a/b;
//     return div;
//   }
//   public static void swap(int a, int b){
//     int temp;
//     temp = a;
//     a = b;
//      b = temp;
//      System.out.println("a is"+a);
//      System.out.println("b is "+ b);
//   }
//   public static int printproduct(int a, int b){
//     int prod = a*b;
//     return prod;
//   }
//   public static int factorial(int n){
//       int fact =1;
//       for(int i=1; i<=n; i++){
//           fact = fact*i;
//       }
//       return fact;
//     }
//     public static int bincoff(int n, int r){
//       int fact_n = factorial(n);
//       int fact_r = factorial(r);
//       int fact_nmr = factorial(n-r);
//       int bincof = fact_n/(fact_r*fact_nmr);
//       return bincof;
//     }
//     public static boolean prime(int n){
     
//       if(n==2){
//         return true;
//       } 
    
//       for(int i=2; i<=Math.sqrt(n); i++){
//         if(n%i==0){
//           return false;
//         }
//       }
//       return true;
      

//     }
//     public static void prime_in_range(int n){
//       for(int i=2; i<=n; i++){
//         if(prime(i)){
//           System.out.print(i+" ");
//         }
      
//       }
//     System.out.println();
//   }
//   public static void main(String arg[]){
//    Scanner sc = new Scanner (System.in);
//    prime_in_range(20);
//    //System.out.println(prime(7));
//    //System.out.println(printproduct(4,5)); 
//    //swap(5,3);
//    // System.out.println(calculatediv(10,5));
//    //int a= sc.nextInt();
//   // int b= sc.nextInt();
//    //int sum = printsum(a,b);
//    //System.out.println(sum);
//     //printhello();
//     //System.out.println(factorial(5));
//   //  System.out.println(bincoff(5,2));
//   }
//  }
import java.util.*;
public class restart{
 public static void bintodec(int binary){
  int decnum = 0;
  int pow = 0;
  int mynum = binary;
  while(binary>0){
    int lastdigt = binary%10;
    decnum = decnum + (lastdigt*(int)Math.pow(2,pow));
    pow++;
    binary = binary/10;
  }
  System.out.println("binary to decemal-->\n"+mynum +"="+decnum);
 }
 public static void DecToBin(int decemal){
   int pow = 0;
   int binnum = 0;
   int mynum = decemal;
   while(decemal>0){
    int rem = decemal%2;
    binnum = binnum+(rem*(int)Math.pow(10,pow));
    pow++;
    decemal = decemal/2;
   }
   System.out.println("decemal to binnum \n"+ mynum+"="+ binnum);
 }
  public static void main(String arg[]){
  //bintodec(110);
  DecToBin(10);  
}
}