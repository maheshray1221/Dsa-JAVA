// import java.util.*;
// public class Strings {
  
//     // function
//     public static String uppercase(String str){
//         // String builder
//         StringBuilder sb = new StringBuilder("");
//         char ch = Character.toUpperCase(str.charAt(0));
//         // first charcter to add
//         sb.append(ch);
//         for(int i = 1; i<str.length(); i++){
//             if(str.charAt(i)== ' ' && i<str.length()-1){
//                 sb.append(str.charAt(i));
//                 i++;
//                 sb.append(Character.toUpperCase(str.charAt(i)));//this is function

//             }else{
//                 sb.append(str.charAt(i));
//             }
//         }
//     return sb.toString();
//     }
//     public static String compress(String str){
//         //String builder
//         StringBuilder newstr = new StringBuilder("");
//         for(int i=0; i<str.length(); i++){
//             Integer count = 1;
//             while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
//                 count++;
//                 i++;
//             }
//             newstr.append(str.charAt(i));
//             if(count>1){
//                 newstr.append(count.toString());
//             }
//         }
//         return newstr.toString();
//     }
//     public static void LowerCaseVoble(String str){
//         int count = 0;
//         for(int i=0; i<str.length(); i++){
//             char ch = str.charAt(i);
//             if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
//                 count++;
//             }
//         }
//         System.out.println("Lower case vobels = "+count);
//     }
//     public static void anagrams(String str1,String str2){
//        if(str1.length()!=str2.length()){
//          System.out.println(false);;
//        }else{
//         // change to lower case
//        str1 = str1.toLowerCase();
//         str2 = str2.toLowerCase();
//         // to change String character to charcter array 
//         char str1array [] = str1.toCharArray();
//         char str2array [] = str2.toCharArray();
//         // sort the Character array
//         Arrays.sort(str1array);
//         Arrays.sort(str2array);
//        int flag = 0;
//         for(int i=0; i<str1.length(); i++){
           
//             if(str1array[i]!=str2array[i]){
//                 flag=1;
//                 break;
//             } 
//         } 
        
//         if(flag==1){
//             System.out.println(false);
//         }else{
//             System.out.println(true);
//         }
//        }
//        return ;
//     }
//     public static void main (String arg[]){
//         String str = "mahesh";
//         int i = 2 ;
//         System.out.println(str.substring(0,i)+str.substring(i+1));



        // Scanner sc = new Scanner (System.in);
        // String str1 = sc.nextLine();
        // String str2 = sc.nextLine();
        // anagrams(str1, str2);
        // LowerCaseVoble(str);
        //System.out.println(compress(str));
        // StringBuilder sc = new StringBuilder("mahesh");
        // for(char i='a'; i<='z'; i++){
        //     sc.append(i);
        // }
        // System.out.println(sc.length());
        // String str = "hi, i am mahesh ray";
        // System.out.println(uppercase(str));
    //}
    // public static void printChar(String str){
    //     for(int i=0; i<str.length(); i++){
    //         System.out.print(str.charAt(i)+" ");
    //     }
    //     System.out.println();
    // }
    // // palindrom
    // public static boolean isPalindrom(String str){
    //     for(int i=0; i<str.length()/2; i++){
    //         int n = str.length();
    //         if(str.charAt(i)!=str.charAt(n-1-i)){
    //             return false;
    //         }
    //     }
    //     return true;
    // }
    // public static float sortestpath(String path){
    //     int x =0, y=0;
    //     for(int i=0; i<path.length(); i++){
    //         char dir = path.charAt(i);
    //         // east
    //         if(dir=='E'){
    //             x++;
    //         }
    //         // west
    //         else if(dir=='W'){
    //             x--;
    //         }
    //         // north
    //         else if(dir=='N'){
    //             y++;
    //         }
    //         //south
    //         else{
    //             y--;
    //         }
    //     }
    //     int x2 = x*x;
    //     int y2 = y*y;
    //     return (float)Math.sqrt(x2+y2);
    // }
    // public static void main(String arg[]){
    //     String furits[] = {"mango" , "apple" , "banana"};
    //     String largest = furits[0];
    //     for(int i=0; i<furits.length; i++){
    //         if(largest.compareTo(furits[i])<0){
    //             largest = furits[i];
    //         }
    //     }
    //     System.out.println(largest);

    //     String str = "asdsdhy";
    //     String str2 = "asd";
    //     String str3 = new String("asd");
    //    System.out.println(str.substring(0,4));
        //System.out.println(sortestpath(str));
        // printChar(str);
        // System.out.println(str.length());
   //}
    // public static void print(String str){
    //     for(int i=0; i<str.length(); i++){
    //         System.out.print(str.charAt(i)+" ");
    //     }
    //     System.out.println();
    // }
    // public static void main(String arg[]){
    //     Scanner sc = new Scanner(System.in);
    //     String first = sc.nextLine();
        
    //     String name = "hema ray";
    //     String name2 = new String("mahesh ray");
    //    String fullname = first+" "+name+" "+name2;
    //     print(fullname);
    //     System.out.println(fullname.length());
    // }
    //  public static boolean isPalindrom(String str){
    //     for(int i=0; i<str.length()/2; i++){
    //         int n = str.length();
    //         if(str.charAt(i)  != str.charAt(n-1-i)){
    //             // not a palindrom condition
    //             return false;
    //         }
    //     }
    //     return true;
    //  }
    //  public static float sortestpath(String path){
    //     int x= 0 , y = 0;
    //     for(int i=0; i<path.length(); i++){
    //         char dir = path.charAt(i);
    //         //east
    //         if(dir=='E'){
    //             x++;
    //         }
    //         //west
    //         else if(dir=='W'){
    //             x--;
    //         }
    //         //north
    //         else if(dir=='N'){
    //             y++;
    //         }
    //         //south
    //         else{
    //             y--;
    //         }
    //     }      
    //     int x2 = x*x;   /// x^2 
    //     int y2 = y*y;    // y^2
    //     return (float)Math.sqrt(x2+y2);
    // }
    // public static void main(String arg[]){
    //   String fruits[] = {"apple","mango","banana"};
    //   String largest = fruits[0];
    //   for(int i=0; i<fruits.length; i++){
    //       if(largest.compareTo(fruits[i])<0){
    //         largest = fruits[i];
    //       }
    //   }
    //   System.out.println(largest);
        //   String n = "mahesh";
    //   System.out.println(n.substring(0,6));
      //   String n2 = "mahesh";
    //   String n3 = new String("mahesh");
    //   if(n.equals(n3)){
    //     System.out.println("hero");
    //   }else{
    //     System.out.println("zero");
    //   }
        // String path = "WNEENESENNN";
        // System.out.println(sortestpath(path));
    // String str = "noon";
    // System.out.println(isPalindrom(str));
//   }

