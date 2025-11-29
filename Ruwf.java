// import java.util.*;

// public class Ruwf {
// public static void main (String args[]){
// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// for(int i=1; i<=n; i++){
// for(int j=1; j<=i; j++){
// System.out.print("*");
// }
// System.out.println();
// }
// }
// }
// import java.util.*;

// public class Ruwf {
// public static void main (String args[]){
// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// for(int i=1; i<=n; i++){
// for(int j=1; j<=(n-i+1); j++){
// System.out.print("*");
// }
// System.out.println();
// }
// }
// }
// import java.util.*;

// public class Ruwf {
// public static void main (String args[]){
// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// for(int i=1; i<=n; i++){
// for(int j=1; j<=i; j++){
// System.out.print(j);
// }
// System.out.println();
// }
// }
// }
// import java.util.*;

// public class Ruwf {
// public static void main (String args[]){
// Scanner sc=new Scanner(System.in);
// int n=sc.nextInt();
// char ch='A';
// for(int i=1; i<=n; i++){
// for(int j=1; j<=i; j++){
// System.out.print(ch);
// ch++;
// }
// System.out.println();
// }
// }
// }

// Scanner sc= new Scanner(System.in);
// System.out.println("enter two number: ");
// int a = sc.nextInt();
// int b = sc.nextInt();
// System.out.println("addition of two number->\n"+(a+b));
// System.out.println("decreas of two number->\n" + (a-b));
// System.out.println("Multification of two number->\n"+(a*b));
// System.out.println("devition of two number->\n"+(a/b));
// System.out.println("Remender of two number->\n"+ (a%b));
// }
// }
// int a=10;
// int b=a++;
// System.out.println(a);
// System.out.println(b);
// Scanner sc=new Scanner(System.in);
// System.out.println("enter your number:");
// int num=sc.nextInt();
// if(num%2==0){
// System.out.println("even");
// }else{
// System.out.println("odd");
// }
// }
// }
// int age=sc.nextInt();
// if(age>18){
// System.out.println("adult");
// System.out.println("you can drive vical");
// System.out.println("you can vote");
// }else{System.out.println("not adult");System.out.println("Chal htttt!!");}}}
// import java.util.*;

// public class Ruwf {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter your age->");
//         int age = sc.nextInt();
//         if (age >= 18) {
//             System.out.println("adult");
//         } else if ((age < 18) && (age > 12)) {
//             System.out.println("teen ager");
//         } else if (age < 12) {
//             System.out.println("child ");
//         } else {
//             System.out.println("thank you for enter age");
//         }
//     }
// }<---

// INCOM TAX CALCULATER----
// >
// import java.util.*;

// public class Ruwf {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int tax;
//         System.out.println("enter incom ->");
//         int incom = sc.nextInt();
//         if (incom < 500000) {
//             tax = 0;
//         } else if ((incom > 500000) || (incom < 1000000)) {
//             tax = (int) (incom * 0.2);
//         } else {
//             tax = (int) (incom * 0.3);
//         }
//         System.out.println("your tax->" + " " + tax);
//     }

// }
// import java.util.*;

// public class Ruwf{
// public static void main(String args[]){
// Scanner sc=new Scanner(System.in);
// int num =sc.nextInt();
// String type = ((num%2)==0)?"even":"odd";
// System.out.println(type);
// int mark=sc.nextInt();
// String status =(mark>33)?"pass":"fail";
// System.out.println(status);

// }
// }
// int b =sc.nextInt();
// int c =sc.nextInt();
// if((a>b)&&(a>c)){
// System.out.println("a is greater");
// }else if(b>c){
// System.out.println(" b is greater");
// }else{
// System.out.println("c is grater");
// }
// }}
// import java.util.*;

// public class Ruwf {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         switch (num) {
//             case 1:
//                 System.out.println("monday\n");
//                 break;
//             case 2:
//                 System.out.println("tuesday\n");
//                 break;
//             case 3:
//                 System.out.println("wednesday\n");
//                 break;
//             case 4:
//                 System.out.println("thuesday\n");
//                 break;
//             case 5:
//                 System.out.println("friday\n");
//                 break;
//             case 6:
//                 System.out.println("saturday\n");
//                 break;
//             case 7:
//                 System.out.println("sunday\n");
//         }
//     }
// }
// import java.util.*;

// public class Ruwf {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a");
//         int a = sc.nextInt();
//         System.out.println("enter b");
//         int b = sc.nextInt();
//         System.out.println("enter opreator");
//         char operator = sc.next().charAt(0);
//         switch (operator) {
//             case '+':
//                 System.out.println("addition" + (a + b));
//                 break;
//             case '-':
//                 System.out.println(a - b);
//                 break;
//             case '*':
//                 System.out.println(a * b);
//                 break;
//             case '/':
//                 System.out.println(a / b);
//                 break;
//             case '%':
//                 System.out.println(a % b);
//                 break;
//             default:
//                 System.out.println("invalid number");
//         }
//     }
// }
// import java.util.*;

// public class Ruwf{
// public static void main (String arg[]){
// Scanner sc=new Scanner(System.in);
// System.out.println("enter a number:");
// int num = sc.nextInt();
// if(num>=0){
// System.out.println("number is positive!!");
// }else{
// System.out.println("number is negetiv!!");
// }
// }
// }
// System.out.println("enter your tepreatur->");
// float temp=sc.nextFloat();
// if(temp>100){
// System.out.println("you have fever !take medicine ");
// }else{
// System.out.println("you have not fever ! ");
// }
// }
// }
// int a=63,b=36;
// boolean x= (a<b)?true:false;
// int y=(a>b)?a:b;
// System.out.println(x);
// System.out.println(y);
// }}
// import java.util.*;

// public class Ruwf {
//     public static void main(String arg[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter a number");
//         int num = sc.nextInt();
//         int i = 1;
//         while (i <= num) {
//             System.out.println("hello hema");
//             i++;
//         }

//     }}System.out.println("enter a number");

//     int num = sc.nextInt();
//     int i = 1;
//     int sum = 0;while(i<=num)
//     {
//         sum = sum + i;
//         i++;
//     }System.out.println("sum is:"+"="+sum);}}System.out.println("enter number");
//     int n = sc.nextInt();for(
//     int i = 1;i<=n;i++)
//     {
//         for (int j = 1; j <= i; j++) {
//             System.out.print("*");
//         }
//         System.out.println();
//     }}}for(
//     int i = 1;i<=5;i++)
//     {
//         System.out.println("******");
//     }}}------>
//     PRINT THE
//     REVERS OF
//     THE NUMBER---->
// int n=12345;while(n>0)
//     {
//         int lastdigit = n % 10;
//         System.out.print(lastdigit);
//         // removing numbeer
//         n = n / 10;
//     }}}------>
//     REVERS OF
//     THE NUMBER----->
//     int n = 54321;
//     int rev = 0;while(n>0)
//     {
//         int lastdigt = n % 10;
//         rev = rev * 10 + lastdigt;
//         n = n / 10; // removing number
//     }System.out.println(rev);}}
//     int i = 1;do
//     {
//         System.out.println("maa");
//         i++;
//     }while(i<=10);}}for(
//     int i = 1;i<=10;i++)
//     {
//         System.out.println(i);
//         if (i == 5) {
//             break;
//         }
//     }}}do{System.out.println("enter a number");
//     int n = sc.nextInt();if(n%10==0)
//     {
//         break;
//     }System.out.println(n);}while(true);}}for(
//     int i = 1;i<=10;i++)
//     {
//         if (i == 5) {
//             continue;

//         }
//         System.out.println(i);
//     }}}do{System.out.println("enter a number");
//     int n = sc.nextInt();if(n%10==0)
//     {

//         System.out.println("oops wrong number");
//         continue;
//     }System.out.println(n);}while(true);}}------>
//     PRIME NUMBER---->

//     System.out.println("enter a number:");
//     int n = sc.nextInt();if(n==2)
//     {
//         System.out.println(n + "is a prime number");
//     }else
//     {
//         boolean isprime = true;
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0) {
//                 isprime = false;
//             }
//         }
//         if (isprime == true) {
//             System.out.println("is a prime number");
//         } else {
//             System.out.println("is not prime number");
//         }
//     }}System.out.println("enter a number");
//     int n = sc.nextInt();
//     int fact = 1;for(
//     int i = 1;i<=n;i++)
//     {
//         fact = fact * i;
//     }System.out.println(fact);
// }}
// import java.util.*;

// public class Ruwf {
//     public static void main(String arg[]) {
//         Scanner sc = new Scanner(System.in);
//         int number;
//         int choice;
//         int evensum = 0;
//         int oddsum = 0;
//         do {
//             System.out.println("enter a number");
//             number = sc.nextInt();
//             if (number % 2 == 0) {
//                 evensum = evensum + number;
//             } else {
//                 oddsum = oddsum + number;

//             }
//             System.out.println("do you want to continue to press 1 or no for press 0");
//             choice = sc.nextInt();

//         } while (choice == 1);

//         System.out.println("evensum is" + evensum);

//         System.out.println("oddsum is" + oddsum);
//     }
// }
// import java.util.*;

// public class Ruwf{
// public static void main (String arg[]){
// Scanner sc=new Scanner(System.in);
// int number;
// int choice;
// int evensum=0;
// int oddsum=0;
// do{
// System.out.println("enter a number");
// number=sc.nextInt();
// if(number%2==0){
// evensum =evensum+number;
// }else{
// oddsum =oddsum+number;
// }
// System.out.println("DO YOU WANT TO CONTINUE TO PRESS 1 FOR YES OR NO FOR 0");
// choice=sc.nextInt();

// }while(choice==1);
// System.out.println(" is evensum"+evensum);
// System.out.println("is oddsum"+oddsum);
// }
// }

// int num=sc.nextInt();
// for(int i=1;i<=10; i++){
// System.out.println(num+"x"+i+"="+num*i);
// }
// }}PATTERN----->
// import java.util.*;

// import javax.sound.sampled.SourceDataLine;

// public class Ruwf {
//     public static void main(String arg[]) {
//         Scanner sc = new Scanner(System.in);
//         for (int i = 1; i <= 4; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }}

//     int n = sc.nextInt();for(
//     int i = 1;i<=n;i++)
//     {
//         for (int j = 1; j <= n - i + 1; j++) {
//             System.out.print("*");
//         }
//         System.out.println();
//     }}}for(
//     int i = 1;i<=n;i++)
//     {
//         for (int j = 1; j <= i; j++) {
//             System.out.print(j);
//         }
//         System.out.println();
//     }}}
//     char ch = 'A';for(
//     int i = 1;i<=n;i++)
//     {
//         for (int j = 1; j <= i; j++) {
//             System.out.print(ch);
//             ch++;
//         }
//         System.out.println();
//     }}}System.out.println("enter a number");
//     int num = sc.nextInt();if(num==2)
//     {
//         System.out.println("is a prime number");
//     }else
//     {

//         boolean isprime = true;
//         for (int i = 2; i <= Math.sqrt(num); i++) {
//             if (num % i == 0) {
//                 isprime = false;
//             }
//         }

//         if (isprime == true) {
//             System.out.println("is a prime number");
//         } else {
//             System.out.println("is not a prime number");
//         }
//     }}}
//     print revers
//     of anumber----->System.out.println("enter a number");
//     int n = sc.nextInt();

//     while(n>0)
//     {
//         int lastdigit = n % 10;
//         System.out.print(lastdigit + " ");
//         n = n / 10;
//     }System.out.println();}}
//     revers the
//     given number----->
//     int n = 1234;
//     int rev = 0;while(n>0)
//     {
//         int lastdigit = n % 10;
//         rev = rev * 10 + lastdigit;
//         n = n / 10;
//     }System.out.println(rev);}}--->
//     print the
//     revers number<---
// int n =1234;while(n>0)
//     {
//         int lastdigit = n % 10;
//         System.out.print(lastdigit);
//         n = n / 10;
//     }System.out.println();}}
//     int n = sc.nextInt();if(n==2)
//     {
//         System.out.println("is not a prime number");
//     }else
//     {
//         boolean isprime = true;
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0) {
//                 isprime = false;
//             }
//         }
//         if (isprime == true) {
//             System.out.println("is a prime number");
//         } else {
//             System.out.println("is a not prime number");
//         }
//     }}}
//     char ch = 'A';for(
//     int i = 1;i<=7;i++)
//     {
//         for (int j = 1; j <= i; j++) {
//             System.out.print(ch);
//             ch++;
//         }
//         System.out.println();
//     }
// }}
// import java.util.*;

// public class Ruwf {
//     public static int factorial(int num) {
//         int fact = 1;
//         for (int i = 1; i <= num; i++) {
//             fact = fact * i;
//         }
//         return fact;
//     }

//     public static int bincoff(int n, int r) {
//         int fact_n = factorial(n);
//         int fact_r = factorial(r);
//         int fact_nmr = factorial(n - r);
//         int bincofficeant = fact_n / (fact_r * fact_nmr);
//         return bincofficeant;
//     }

//     public static void main(String args[]) {
//         System.out.println(bincoff(5, 2));
//     }

// }

//     public static void main(String arg[]) {
//         Scanner sc = new Scanner(System.in);
//         int a = 2;
//         int b = 2;
//         System.out.println(Math.pow(a, b));

//     }
// }
// import java.util.*;

// public class Ruwf {
//     public static boolean prime(int n) {
//         if (n == 2) {
//             return true;
//         }
//         for (int i = 2; i <= Math.sqrt(n); i++) {
//             if (n % i == 0) {
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void primeinrange(long n) {
//         for (int i = 2; i <= n; i++) {
//             if (prime(i)) {
//                 System.out.print(i + " ");
//             }
//         }
//         System.out.println();
//     }

//     public static void main(String arg[]) {
//         primeinrange(100);
//     }
// }
// import java.util.Scanner;

// public class Ruwf {
//     public static int largest(int number[]) {
//         int largest = Integer.MIN_VALUE;
//         for (int i = 0; i < number.length; i++) {
//             if (largest < number[i]) {
//                 largest = number[i];
//             }
//         }
//         return largest;
//     }

//     public static int getsmallest(int number[]) {
//         int smallest = Integer.MAX_VALUE;
//         for (int i = 0; i < number.length; i++) {
//             if (smallest > number[i]) {
//                 smallest = number[i];
//             }
//         }
//         return smallest;
//     }

//     public static void main(String arg[]) {
//         int number[] = { 2, 5, 4, 6, 24, 12, 7, 18 };
//         System.out.println("largest number is = " + largest(number));
//         System.out.println("largest number is = " + getsmallest(number));
//     }

// }

//     public static void binTodec(int binary) {
//         int dec = 0;
//         int pow = 0;
//         int mynum = binary;
//         while (binary > 0) {
//             int LD = binary % 10;
//             dec = dec + (LD * (int) Math.pow(2, pow));
//             pow++;
//             binary = binary / 10;
//         }
//         System.out.println("binary To Decemal\n" + mynum + "= " + dec);
//     }

//     public static void dectobin(int decmal) {
//         int pow = 0;
//         int bin = 0;
//         int mynum = bin;
//         while (decmal > 0) {
//             int rem = decmal % 2;
//             bin = bin + (rem * (int) Math.pow(10, pow));
//             pow++;
//             decmal = decmal / 2;
//         }
//         System.out.println("decmal to binary\n" + mynum + "= " + bin);
//     }

//     public static void main(String arg[]) {
//         dectobin(7);
//         binTodec(111);
//     }

// }

//     public static void main(String arg[]) {
//         int a = 9;
//         int b = 3;
//         double avg = Math.avg(a, b);
//         System.out.println(avg);
//         System.out.println(Math.min(a, b));
//         System.out.println(Math.max(a, b));
//         System.out.println((int) Math.sqrt(a));
//         System.out.println((int) Math.pow(2, 2));
//         System.out.println(Math.abs(a));

//     }
// }

// >>>>>>________BRUTE FORCE
// ____________________________________________________________________________
// public static void subarraySum(int number[]){
// int currSum = 0;
// int maxSum = Integer.MIN_VALUE;
// int i, j, k;
// for(i=0; i<number.length; i++){
// int start = i;
// for(j=i; j<number.length; j++){
// int end = j;
// currSum = 0;
// //print subarraySum
// for(k=start; k<=end; k++){
// currSum+=number[k];
// } System.out.println(currSum);
// if(maxSum<currSum){
// maxSum = currSum;
// }
// }
// }
// System.out.println("max sum is ----> "+maxSum);
// }
// public static void main(String[] args) {
// int number[]= {2, 4, 6, 8, 10};
// subarraySum(number);

// }
// }
// >>>>>> _________PREFIX SUM
// ____________________________________________________________________________
// public static void SubarraySum(int number[]) {
// int currSum = 0;
// int maxSum = Integer.MIN_VALUE;
// int prefix[] = new int[number.length];
// prefix[0] = number[0];
// for (int i = 1; i < prefix.length; i++) {
// prefix[i] = prefix[i - 1] + number[i];
// }
// for (int i = 0; i < number.length; i++) {
// int start = i;
// for (int j = i; j < number.length; j++) {
// int end = j;
// currSum = start == 0 ? prefix[end] :prefix[end] - prefix[start - 1] ;
// }
// if (maxSum < currSum) {
// maxSum = currSum;
// }
// }
// System.out.println("Max Sum is ---> " + maxSum);
// }

// public static void main(String[] args) {
// int number[] = { 2, 4, 6, 8, 10 };
// SubarraySum(number);
// }
// }
// BRUTE FORCE
// public static void SubarraySum(int number[]) {
// int currSum = 0;
// int maxSum = Integer.MIN_VALUE;
// int i, j, k;
// for (i = 0; i < number.length; i++) {
// for (j = i; j < number.length; j++) {
// currSum = 0;
// for (k = i; k <= j; k++) {
// currSum += number[k];
// }
// System.out.println(currSum);
// if (maxSum < currSum) {
// maxSum = currSum;
// }
// }
// }
// System.out.println("max sub array sum ---> " + maxSum);
// }

// public static void Printpairs(int number[]) {

// int tp = 0;
// for (int i = 0; i < number.length; i++) {
// int curr = i;
// for (int j = i + 1; j < number.length; j++) {
// System.out.print("(" + curr + "," + number[j] + ")");
// tp++;
// }
// System.out.println();
// }
// System.out.println("total Subarray Sum --> " + tp);
// }

// public static void printSubarray(int number[]) {
// int ts = 0;
// int i, j, k;
// for (i = 0; i < number.length; i++) {
// for (j = i; j < number.length; j++) {
// for (k = i; k <= j; k++) {
// System.out.print(number[k] + " ");
// ts++;
// }

// System.out.println();
// }
// System.out.println();
// }
// System.out.println("total subarray => " + ts);
// }

// public static void BruteForce(int number[]) {
// int currsum = 0;
// int maxSum = Integer.MIN_VALUE;
// int i, j, k;
// for (i = 0; i < number.length; i++) {
// for (j = i; j < number.length; j++) {
// currsum = 0;
// for (k = i; k <= j; k++) {
// currsum += number[k];
// }
// System.out.println(currsum);

// if (maxSum < currsum) {
// maxSum = currsum;
// }
// }
// }
// System.out.println("max sum ==> " + maxSum);
// }

// // Prefix Sum
// public static void PrefixSum(int number[]) {
// int currSum = 0;
// int maxSum = Integer.MIN_VALUE;
// int prefix[] = new int[number.length];
// prefix[0] = number[0];
// for (int i = 1; i < prefix.length; i++) {
// prefix[i] = prefix[i - 1] + number[i];
// }
// int i, j;
// for (i = 0; i < number.length; i++) {
// for (j = i; j < number.length; j++) {
// currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];

// if (maxSum < currSum) {
// maxSum = currSum;
// }
// }
// }
// System.out.println("max Subarray sum ==>" + maxSum);
// }
// public static void Kadance(int number[]){
// int cs = 0;
// int ms = Integer.MIN_VALUE;
// for(int i=0; i<number.length; i++){
// cs +=number[i];
// if(cs<0){
// cs = 0;
// }
// ms = Math.max(cs,ms);
// }
// System.out.println("max sum==> " + ms );

// }
// public static void BruteForce(int number[]) {
//     int cs = 0;
//     int ms = Integer.MIN_VALUE;
//     int i, j, k;
//     for (i = 0; i < number.length; i++) {
//         for (j = i; j < number.length; j++) {
//             cs = 0;
//             for (k = i; k <= j; k++) {
//                 cs += number[k];
//             }
//             System.out.println(cs);
//             if (ms < cs) {
//                 ms = cs;
//             }
//         }
//     }
//     System.out.println("max Sum is ==> " + ms);

// }
// import java.util.*;

// public class Ruwf{

// public static void PrefixSum(int number[]) {
//    int ms = Integer.MIN_VALUE;
//    int cs = 0;
//   int prefix[] = new int [number.length];
//   prefix[0]=number[0];
//   for(int i=1; i<prefix.length; i++){
//     prefix[i] = prefix[i-1]+number[i];
//   }
//   int i,j;
//   for(i=0; i<number.length; i++){
//     for(j=i; j<number.length; j++){
//         cs = i==0?prefix[j]:prefix[j]-prefix[i-1];
//         if(ms<cs){
//             ms = cs;
//         }
//     }

//   }
//   System.out.println("max Subarray Sum => "+ms);
// }
// public static void Kadance(int number[]) {
//     int cs = 0;
//     int ms = Integer.MIN_VALUE;
//     for (int i = 0; i < number.length; i++) {
//         cs += number[i];
//         if (cs < 0) {
//             cs = 0;
//         }
//         ms = Math.max(cs, ms);
//     }
//     System.out.println("max Sum ===> " + ms);

// }

// public static void main(String arg[]) {
//     int number[] = {2, 4, 6, 8, 10};  
//      PrefixSum(number);
// Kadance(number);
// BruteForce(number);
// Kadance(number);
// PrefixSum(number);
// BruteForce(number); // printSubarray(number);
// Printpairs(number);
// SubarraySum(number);
// }
// }
// import java.util.*;

// public class Ruwf {
//   public static void main(String arg[]) {
//     // System.out.println("hello mahesh");
//     Scanner sc = new Scanner(System.in);
    // String name = sc.nextLine();
    // float pi = 30.1234f;
    // int b = (int)pi;
    // byte a = 5;
    // a = (byte)a*2;
    // System.out.println(a);
    // }
    // }

    // System.out.println((2<5)&&(5>7));
    // System.out.println((2<5)&&(5<7));
    // System.out.println((2<5)||(5>7));
    // int num = sc.nextInt();
    // if(num%2==0){
    // System.out.println("EVEN");
    // } else{
    // System.out.println("ODD");
    // }
    // int income = sc.nextInt();
    // int tax ;
    // if(income<=500000){
    // tax = 0;
    // }
    // else if (income>=500000&&income<=1000000){
    // tax = (int)(income*0.2);
    // }
    // else{
    // tax = (int)(income*0.3);
    // }
    // System.out.println("your tax = "+ tax);
    // int age = sc.nextInt();
    // String type = (age>=18)?"ADULT":"NOT ADULT";
    // System.out.println(type);
    // int a = sc.nextInt();
    // int b = sc.nextInt();
    // char operator = sc.next().charAt(0);

    // }
    // }
    // int number = 1;
    // int n= sc.nextInt();
    // int sum = 0;
    // while(number<=n){
    // sum+=number;
    // number++; rev= (rev*10)+lasdigit
    // }
    // System.out.println(sum);
    // }
    // }
    // int num = 123456;
    // int rev = 0;
    // while(num>0){
    // int lastdigit = num%10;
    // rev = (rev*10)+lastdigit;
    // num=num/10;
    // }
    // System.out.println(rev);
    // }
    // }
    // int n= 10;
    // for(int i=1; i<=n; i++ ){
    // if(i==5){
    // continue;
    // }
    // System.out.println(i);
    // }
    // }
    // }
    // do{
    // System.out.println("enter a number>>>");
    // int num =sc.nextInt();

    // if(num%10==0){
    // continue;
    // }
    // System.out.println(num);

    // num++;
    // }while(true);
    // }
    // }
    // print the reverse of number
    // int num = sc.nextInt();
    // int rev =0 ;
    // while (num>0) {
    // int lastdigit = num%10;
    // rev = (rev*10)+lastdigit;
    // num = num/10; // for remove
    // }
    // System.out.println(rev+" ");
    // }
    // }

    // do{
    // System.out.println("enter number");
    // int num = sc.nextInt();
    // if(num%10==0){
    // break;
    // }
    // System.out.println(num);
    // }while(true);
    // }
    // }
    // System.out.println("enter number");
    // int num = sc.nextInt();
    // if (num == 2) {
    // System.out.println("is prime number");
    // } else {
    // boolean isprime = true;
    // for (int i = 2; i < Math.sqrt(num); i++) {
    // if (num % i == 0) {
    // isprime = false;
    // }
    // }
    // if (isprime == true) {
    // System.out.println("IS A PRIME NUMBER");
    // } else {
    // System.out.println("IS NOT A PRIME NUMBER");
    // }
    // }
    // }
    // }
//     System.out.println("enter a number thats you got factorial");
//     int n = sc.nextInt();
//     int fact = 1;
//     for (int i = 1; i <= n; i++) {
//       fact = fact * i;

//     }
//     System.out.println(fact);
//   }
// }
// System.out.println("enter a number");
// int n = sc.nextInt();
// for(int i=1; i<=10; i++){
//   System.out.println(n+"X"+i+"="+n*i);
// }
//   }
// }



// public static void main(String arg[]){
       
//     Studt s1 =Studt();
//     s1.name = "Mahesh";
//     s1.roll = 231;
//     s1.password = "hema";
//     s1.marks[0]=100;
//     s1.marks[1]=90;
//     s1.marks[2]=70;
//     Studt s2=new Studt(s1);
//     s2.password = "hema11";
//     for(int i=0; i<=3; i++){
//         System.out.println(s2.marks[i]);
//     }
// }


// class Studt{
//     String name ;
//     String password;
//     int roll;
//     int marks[];
//     //copy constructor
//     Studt(Studt s1){
//         marks = new int[3];
//          this.roll = s1.roll;
//        this.name = s1.name;
//         this.marks = s1.marks;
//     }
   
//     Studt (int roll){
//         marks = new int [3];
//         this.roll=roll;
//     }
//     Studt(String newname){
//         marks = new int [3];
//         this.name=newname;
//   //System.out.println("where are you....");
//     }
// }
//ChatGPT

// public class Ruwf{
// public static void main(String arg[]) {
//     Studt s1 = new Studt();
//     s1.name = "Mahesh";
//     s1.roll = 231;
//     s1.password = "hema";
//     s1.marks[0] = 100;
//     s1.marks[1] = 90;
//     s1.marks[2] = 70;
//     Studt s2 = new Studt(s1);
//     s2.password = "hema11";
//     for (int i = 0; i < 3; i++) {
//         System.out.println(s2.marks[i]);
//     }
// }
// }

// class Studt {
//     String name;
//     String password;
//     int roll;
//     int marks[];

//     // Default constructor
//     Studt() {
//         marks = new int[3];
//     }

//     // Copy constructor
//     Studt(Studt s1) {
//         this.name = s1.name;
//         this.password = s1.password;
//         this.roll = s1.roll;
//         this.marks = new int[3]; // Create a new array for marks
//         System.arraycopy(s1.marks, 0, this.marks, 0, 3); // Copy marks from s1 to this.marks
//     }
// }
// import java.util.*;
// public class Ruwf{
//     public static int Sum(int a, int b ,int c ){
//         return a+b+c;
//        }
//        public static float Sum(float a, float b){
//          return a+b;
//        }
//           public static void main(String arg[]) {
//            // printHello();
//            Scanner sc = new Scanner(System.in);
//            System.out.println(Sum(5.0f, 5.0f ));
//            System.out.println(Sum(3, 4, 3));
//           }
//         }
// //     public static void main(String arg[]){
//         Scanner sc = new Scanner (System.in);
//         int num = sc.nextInt();
//         String type = (num%2==0)?"odd number":"even number";
//         System.out.println(type);
//     }
// }
