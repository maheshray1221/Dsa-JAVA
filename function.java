// import java .util.*;
//  public class function {
//     public static int printsum(int num1, int num2){
//         int sum = num1 + num2;
//         return sum;
//     }
//     public static void main(String arg[]){
//     //Function call

      // Scanner sc = new Scanner(System.in);
//      int a = sc.nextInt();
//      int b =sc.nextInt();
//      int sum= printsum(a,b);
//       System.out.println("sum is :"+sum);
//     } 

// }
//   import java .util.*;
// public class function {
//     public static void swap(int a, int b){

//     //swap
//        int intrcng;
//        intrcng=a;
//        a=b;
//        b=intrcng;
//        System.out.println("a"+"="+a);
//        System.out.println("b"+"="+b);
//     }
//     public static int multiply(int num1 , int num2){
//       int mult=num1*num2;
//       return mult;
//     }
//        public static int factorial(int n){
//         int fact=1;
//         for(int i=1; i<=n;i++){
//           fact=fact*i;  
//         }
//         return fact;
//        }
//     public static void main(String arg[]){
//       Scanner sc=new Scanner (System.in);
//       int n = sc.nextInt();
//       int fact= factorial(n);
//       System.out.println("factorial is:"+fact);
//     }
//   }
//BINOMIAL COFFICIANT!!!
//  import java.util.*;
//  public class function{
//   public static int factorial(int n){
//    int fact=1;
//    for(int i=1; i<=n; i++){
//     fact=fact*i;
//    }
//    return fact;
//   }
//   public static int bincoff(int n ,int r){
//     int nfact = factorial(n);
//     int rfact = factorial(r);
//     int nmrfact = factorial(n-r);
//    int bincoff=nfact/(rfact*nmrfact);
//      return bincoff;
//   }
//   public static void main (String args[]){
//     System.out.println(bincoff(5,4));

//   }
//  }
// import java.util.*;
//  public class function{
//  public static int sum(int a, int b){
//   return a+b;
//  }
//  public static float sum(float a,float b, float c){
//   return a+b+c;
//  }
//  public static void main(String arg[]){
//   System.out.println(sum(3,4));
//   System.out.println(sum(2,4,6));
//  }
//  }
//CHEAK IF A NUMBER PRIME

// public static boolean isprime(int n){

// if(n==2){
//   return true;
// }
// for(int i=2; i<=Math.sqrt(n); i++){
//   if(n%i==0){
//     return false;
// }
// }
//  return true;
// }
// public static void primeinrange(int n){
//  for(int i=2; i<=n; i++){
//   if(isprime(i)){
//     System.out.print(i+" ");
//   }
//  }
//  System.out.println();
// }
// public static void main(String args[]){
// primeinrange(100);    
// }
// }
//    import java.util.*;
//  public class function{
//   public static void bintodec(int binnum){
//    int pow=0;
//    int decnum =0;
//    int mynum = binnum;
//    while(binnum>0){
//     int lastdigit=binnum%10;
//     decnum=decnum+(lastdigit*(int)Math.pow(2,pow));
//     pow++;
//     binnum=binnum/10;
//    }
//    System.out.println("decimal of"+mynum+"="+decnum);
//   }
//   public static void main(String args[]){
//     bintodec(101);
//   }

//   }
// import java.util.*;
// public class function{
//   public static void dectobin(int n){
//     int binnum=0;
//     int pow=0;
//     int mynum=n;
//     while(n>0){
//       int rem=n%2;
//       binnum=binnum+(rem*(int)Math.pow(10,pow));
//       pow++;
//       n=n/2;
//     }
//     System.out.println("binary number of"+mynum+"="+binnum);
//   }
//   public static void main(String arg[]){
//     dectobin(6);
//   }      
//}
//  import java.util.*;
//  public class function{
//   public static boolean isprime(int n){
//     if(n==2){
//       return true;
//     }
//     for(int i=2; i<=Math.sqrt(n); i++){
//       if(n%i==0){
//         return false;
//       }
//     }
//     return true;
//   }

//   public static void main(String args[]){
//    System.out.println(isprime(19));
//   }

//  }
//  import java.util.*;
//   public class function{
//     public static void hello(){
//       System.out.println("hello hema");
//       System.out.println("hello mahesh");
//       return ;
//     }
//     public static void print_sum(int a, int b){
//       int sum = a+b;
//       System.out.println("sum is = "+sum);
//     }
//     public static int sum(int a,int b){
//     int sum=a+b;
//     return sum;
//     }
//     //swaping numbers
//     public static void swaping(int a,int b){
//       int temp = a;
//       a=b;
//       b=temp;
//       System.out.println("a is = "+a);
//       System.out.println("b is = "+b);
//       return ;
//     }
//     //find product of a and b
//     public static int printproduct(int a,int b){
//      int product= a*b;
//      return product;
//     }
//     // Factorial of a number
//     public static int factorial(int num){
//       int fact=1;
//       for(int i=1; i<=num; i++){
//       fact=fact*i;
//      }
//       return fact;

//   }
//   public static int bincoff(int n, int r){
//     int fact_n=factorial(n);
//     int fact_r =factorial(r);
//     int fact_nmr=factorial(n-r);
//     int bincoff=fact_n/(fact_r*fact_nmr);
//     return bincoff;
//   }
//   public static boolean prime(int num){
//     if(num==2){
//       return true;
//     }
//     for(int i=2; i<=Math.sqrt(num); i++){
//       if(num%i==0){
//         return false;
//       }
//     }
//     return true;
//   }
//     //function call
//        public static void main(String args[]){
//        System.out.println(prime(7));
//         //hello();
//        //print_sum(4,5);
//      //System.out.println(sum(5,5));
//      //swaping(5,7); 
//      //
//      //System.out.println("product of a and b = "+printproduct(5,5));
//     //System.out.println(bincoff(5,2)); 
//     //System.out.println(factorial(5));  
//     }
//   }
// import java.util.*;

// public class function {
//   public static void swap(int a,int b){
//     int temp=a;
//     a=b;
//     b=temp;
//     System.out.println("a="+a);
//     System.out.println("b="+b);
//     return ;
//   }
//   public static int product(int a,int b){
//     int prod=a*b;
//     return prod;
//   }
//   public static int factorial(int n){
//     int fact=1;
//     for(int i=1; i<=n; i++){
//       fact=fact*i;
//     }
//     return fact;
//   }
//   // binomial cofficeant
//   public static int bincoff(int n,int r){
//     int fact_n=factorial(n);
//     int fact_r=factorial(r);
//     int fact_nmr=factorial(n-r);
//     int bincoff=fact_n/(fact_r*fact_nmr);
//     return bincoff;
//   }
//   public static int pow(double a, double b){
//     int power=(int)Math.pow(a,b);
//     return power;
//   }
//   // public static boolean isprime(int n){
//   //   if(n==2){
//   //     return true;
//   //   }
//   //   for(int i=2; i<=Math.sqrt(n); i++){
//   //     if(n%i==0){
//   //       return false;
//   //     }
//   //   }
//   //   return true;
//   // }
//   public static boolean isprime(int n){
//     if(n==2){
//       return true;
//     }
//     for(int i=2;i<=Math.sqrt(n); i++){
//       if(n%i==0){
//         return false;
//       }
//     }
//     return true;
//   } 
//   public static void inrange(int n){
//     for(int i=2; i<=n; i++){
//     if(isprime(i)){
//       System.out.print(i+" ");
//     }
//   }
//     System.out.println();
//     }

//     public static void main(String arg[]){
//     inrange(1000);
//       //System.out.println(isprime(10));
//     //Scanner sc= new Scanner (System.in);
//    //System.out.println(pow(2,3));
//     // System.out.println("enter two number");
//     //int n=sc.nextInt();
//     //int b=sc.nextInt();
//     //System.out.println(bincoff(5,2));
//     //swap(a,b);

//   }

// }

// import java.util.*;
// public class function{
//  public static boolean prime(int n){
//   if(n==2){
//     return true;
//   }
//   for(int i=2; i<=Math.sqrt(n); i++){
//     if(n%i==0){
//       return false;
//     }
//   }
//   return true;
//  }
//  public static void main(String arg[]){
// System.out.println(prime(7));
//  }
// }


// import java.util.*;
// public class function {
//   public static void printHello() {
//     System.out.println("hello mahesh");
//   }

//   /// ----->>> Parameter Function
//   public static void sum(int a, int b) {

//     int add = a + b;
//     System.out.println(add);
//   }

//   public static int Sum(int num_1, int num_2) {

//     int add = num_1 + num_2;
//     return add;
//   }

//   // ------------>>>>>Swaping
//   public static void Swaping(int a, int b) {
//     int temp;
//     temp = a;
//     a = b;
//     b = temp;
//     System.out.println("a =" + a);
//     System.out.println("b =" + b);
//   }

  // ------------>>>> Factorial
//   public static int Factorial(int num) {
//     int Fact = 1;
//     for (int i =1; i <= num; i++) {
//       Fact = Fact * i;
//     }
//     System.out.println(Fact);
//   return Fact;
// } 
// -------------->>> BINOMIAL COFFICENT
// public static int Factorial(int n){
//   int fact = 1;
//   int i; 
//   for(i=1; i<=n; i++){
//     fact = fact*i;
//   }
//   return fact;
// }
// public static int BinCoff(int n , int r){
//   int fact_n = Factorial(n);
//   int fact_r = Factorial(r);
//   int fact_nMr = Factorial(n-r);
//   int bincoffi = fact_n/(fact_r*fact_nMr);
//   return bincoffi;
// }
// ---------->>>>>  Function overloading
// public static int Sum(int a, int b){
//   return a+b;
//}
// public static int Sum(int a, int b ,int c ){
//  return a+b+c;
// }
// public static float Sum(float a, float b){
//   return a+b;
// }

//    public static void main(String arg[]) {
//     // printHello();
//     Scanner sc = new Scanner(System.in);
//     System.out.println(Sum(5.0f, 5.0f ));
//     System.out.println(Sum(3, 4, 3));

//     // System.out.println(BinCoff(5,2));
//   }

//  }
import java.util.*;
public class function{
  public static void hard(int n){
    for(int i=1; i<=n; i++){
      for(int j=1; j<i; j++){
        System.out.print(" ");
      }
      System.out.println("*"+" ");
    }
   
  }
  public static void main(String[] args) {
  //hard(5);
    int n = 5;
    for(int i=1; i<=n; i++){
      // space
       for(int j = 1; j<=n; j++ ){
        if( j==n-i-1){
         System.out.print(" "); 
        }else{
          System.out.print("*"+" ");
        }
           
      }
          System.out.println();
      }
  
    }
}
