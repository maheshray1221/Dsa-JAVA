// import java.util.*;
// public class arrays {
//     public static void main(String args[]){
//         int marks[]=new int[10];
//        Scanner sc =new Scanner(System.in);
//        marks[0]=sc.nextInt();
//        marks[1]=sc.nextInt();
//        marks[2]=sc.nextInt();
//         marks[3]=sc.nextInt();
//       System.out.println("phy"+marks[0]);
//       System.out.println("Math"+marks[1]);
//       System.out.println("Science"+marks[2]);
//       System.out.println("Chemistry"+marks[3]);
//     }

// }
// import java.util.*;
//  public class arrays {
//  public static void main(String args[]){
//     int num[] ={2,3,5,34,3,};
//     System.out.println(num.length);
//  }
// }
//    public static void updats(int marks[]){
//     for(int i=1; i<marks.length; i++){
//         marks[i] =marks[i]+1;
//     }
//    }
//    public static void main(String args[]){
//     int marks[] ={96,95,80};
//     updats(marks);
//      for(int i=1; i<marks.length; i++){
//         System.out.print(marks[i]+" ");
//    }
//    System.out.println();
// }
//  }
// import java.util.*;
// public class arrays{
//  public static void printsubarray(int number[]){
//    int ts=0;
//  for(int i=0; i<number.length; i++){//start
//    int start=i;
//     for(int j=i; j<number.length; j++){//end
//       int end=j;
//        for(int k=start; k<end; k++){
//          System.err.print(number[k]+" ");
//        }    
//        ts++;
//        System.out.println();
//  }
//  System.out.println("total subarray ="+ts);
//  }
// } 
// public static void main (String args[]){
//    int number[]={2,4,6,8,10};
//    printsubarray(number);
// }
// } 
// public static void main(String args[]){
//     int marks[]=new int[10];
//     //input
//     Scanner sc = new Scanner(System.in);

//     marks[0]=sc.nextInt();
//     marks[1]=sc.nextInt();
//     marks[2]=sc.nextInt();
//     marks[3]=sc.nextInt();
//     marks[4]=sc.nextInt();
//     //output
//     System.out.println("hindi="+marks[0]);
//     System.out.println("english="+marks[1]);
//     System.out.println("math="+marks[2]);
//     System.out.println("chemistry="+marks[3]);
//     System.out.println("physics="+marks[4]);
// }

// }
// public static void main(String arg[]){
//     int number[]={1,3,5,6};
//     System.out.println("length is ="+number.length);
// }
// }
// public static void update(int marks[],int change){
// for(int i=0; i<marks.length; i++){
// marks[i]=marks[i]+1;
// }
// change =4;
// }public static void main(String args[]){
//     int marks[]={97,98 ,99};
// int change =10;
// update(marks,change);
// for(int i=0; i<marks.length; i++){
//     System.out.print(marks[i]+" ");
// }
// System.out.println(change);
// System.out.println();
// } 
// }
// public static void update(int marks[],int change){
//     change =5;
//     for(int i=0; i<marks.length; i++){
//         marks[i]=marks[i]+1;
//     }
// }
// public static void main (String args[]){
//     int marks[]={23, 23, 33};
//     int change=10;
//     update(marks,change);
//     for(int i=0; i<marks.length; i++){

//     System.out.print(marks[i]+" ");

// }
// System.out.println();
// System.out.println(change);
// }
// }
// import java.util.*;
// public class arrays{
//LINEAR SEARCH
// public static int linearsearch(int number[],int key){
//  for(int i=0; i<number.length; i++){
//     if(number[i]==key){
//         return i;
//     }
//     }
//    return -1;
//  }

// public static void main(String arg[]){
//     int number[]={2,4,5,7,8,9,7,9,};
//     int key= 9;
//     int index= linearsearch(number,key);
//     if(index==-1){
//         System.out.println("NOT FOUND");
//     }else{
//         System.out.println("KEY IS AT INDEX="+index);
//     }
// }
// }
//FIND LARGEST NUMBER
// import java.util.*;
// public class arrays{
//  public static int getLargest(int number[]){
//     int largest=Integer.MIN_VALUE;
//     int lowest = Integer.MAX_VALUE;
//          for(int i=0;i<number.length; i++){
//        if(largest<number[i]){
//              largest=number[i];
//          }
//          if(lowest>number[i]){
//             lowest=number[i];
//          }
//      }
//      System.out.println("lowest number is="+lowest);
//      return largest;

//  }

// public static void main(String arg[]){
//     int number[]={2,3,4,5,8,10};
//   System.out.println("the largest number="+getLargest(number));

// }
// }
// import java.util.*;

// public class arrays{
//     public static void update(int marks[] ) {
//         for(int i = 0; i<marks.length; i++){
//             marks[i]= marks[i]+1;
//         }
//     }
//     public static void main(String arg[]){
//         Scanner sc= new Scanner (System.in);
//         int marks[] = {2, 3, 7, 4, 5, 6};

//        update(marks);
//        for(int i = 0; i<marks.length; i++){
//         System.out.print(marks[i]+" ");
//        }
//        System.out.println();
//     }
// }
//input
//         marks[0] = sc.nextInt();//math
//         marks[1] = sc.nextInt();//physics
//         marks[2] = sc.nextInt();//chem

// //output
//     System.out.println("math"+ marks[0] );
//     System.out.println("phy :"+marks[1]);
//      System.out.println(marks.length);

//  static void main(String arg[]){
//         int marks[] = new int[8];
//         Scanner sc =new Scanner (System.in);
//         System.out.println("enter marks");
//         System.out.println("length of array"+marks.length);
//    marks[0] = sc.nextInt();//science
//   marks[1] = sc.nextInt();//math
//   marks[2]= sc.nextInt();//english
//   System.out.println("science"+marks[0]+" ");
//   System.out.println("math"+marks[1]+" ");
//   System.out.println("english"+marks[2]+" ");

// LINEAR SEARCH
// import java.util.*;
// public class arrays{
// public static int linearSearch(int number[] , int key){
//     for(int i=0; i<number.length; i++){
//         if(number[i]==key){
//             return i;
//         }
//     }
//     return -1;     // -1 is a not exist number
// }
// public static int Getlargest(int number[]){
//     int largest =Integer.MIN_VALUE;
//     for(int i=0; i<number.length; i++){
//         if(largest<number[i]){
//             largest=number[i];
//         }
//     }
//     return largest;
// }
//    public static int getsmallest(int number[]){
//     int smallest = Integer.MAX_VALUE;
//     for(int i = 0; i<number.length; i++){
//         if(smallest > number[i]){
//             smallest = number[i];
//         }
//     }
//     return smallest;
// }
// public static int linearSearch(int number[] , int key){
//     for(int i =0; i<number.length; i++){
//         if(number[i]==key){
//             return i;
//         }
//     }
//     return -1;
// }
// public static int binerySearch(int number[],int key){
//     int start = 0; 
//     int end = number.length-1;
//     while(start<=end){
//         int mid = (start+end)/2;
//         //compersion
//         if (number[mid]==key) {
//             return mid;
//         }
//         if(number[mid]<key){//righit
//             start =mid+1;

//         }else{//left side
//             end = mid-1;

//         }

//         }
//         return -1;
//     }
//     //reverse of number
//     public static void reverseArray(int number[]){
//        int first = 0;
//        int last = number.length-1;
//        while(first<last){
//         int temp = number[last];
//         number[last] = number[first];
//         number[first] = temp;
//         first++;
//         last--; 
//        }

//    public static void pair(int number[]){
//       int tp=0; 
//       for(int i=0; i<number.length; i++ ){
//         int current = number[i];
//       for(int j=i+1; j<number.length; j++){
//         System.out.print("("+current+","+number[j]+")");
//       tp++;
//     }
//       System.out.println();
//     } 
//     System.out.println("total pair is ="+tp);
//    }
//   public static void Subarray(int number[]){
//     int ts= 0;
//     for(int i=0; i<=number.length; i++){
//         int start = i;
//         for(int j=i+1; j<=number.length; j++){
//             int end = j;
//             for(int k=start; k<=end; k++){
//                 System.out.print(number[k]+" ");
//             }
//             ts++;
//             System.out.println();
//         }
//        System.out.println();
//     }
//     System.out.println("total subarray = "+ ts);
//   }   

// public static void main(String arg[]){
//     int number [] = {2,  4, 6, 8, 10};
//     Subarray(number);
//  reverseArray(number);
// for(int i=0; i<number.length; i++){
//     System.out.print( number[i]+"  ");
// }
//int key = 6;
//System.out.println("index of key ="+binerySearch( number,key));
//         }
// }

//int index=linearSearch(number , key);
//if(index==-1){
//             System.out.println("its not exiest number");
//         }else{
//             System.out.println("its exist at index = "+index);
//         }
//        // System.out.println("largest nuber of array = "+Getlargest(number));
//         //System.out.println("smallst number of array"+ getsmallest(number));// int key = 10;
//         // int index = linearSearch(number, key);
//         // if(index==-1){
//         //     System.out.println(" not exist this number");
//         // }else{
//         //     System.out.println("number is exist at index = "+index);
//         // }
//     }
// }
// import java.util.*;
// public class arrays{
//   public static int linearSearch(int number[],int key ){
//     for(int i=0; i<number.length; i++){
//       if(number[i]==key){
//         return i;
//       }
//     }
//     return -1;
//   }
//   public static int largestNumber(int number[]){
//     int largest = Integer.MIN_VALUE;
//     for(int i=0; i<number.length; i++){
//       if(largest<number[i]){
//         largest= number[i];
//       }
//     } 
//     return largest;
//   }
//   public static int Getlargest(int number[]){
//         int largest =Integer.MIN_VALUE;
//         for(int i=0; i<number.length; i++){
//             if(largest<number[i]){
//                 largest=number[i];
//             }
//         }
//         return largest;
//     }
//   public static void main(String arg[]){
//     int number[] = {1, 13, 5, 6 , 3 ,4, 8, 7 };
//     System.out.println("largest number is = "+largestNumber(number));
//   }
// }
//int key = 3;
//     int index = linearSearch(number,key);
//     if(index==-1){
//       System.out.println(" not found");
//     }else{
//       System.out.println("its is avilable = "+index+"  index");
//     }
//   }
// }
//   public static void main(String arg[]){
//     int marks[] = {1, 3, 5, 8, 14, 11  , 1
//                6 };
//     System.out.println("length is "+marks.length);
//   }
// }

//   public static void main (String arg[]){
//     int number []=  new int [5];
//     int marks []={23, 32 , 2,  };
//    Scanner sc =new Scanner(System.in);  

//    number [0] = sc.nextInt();
//         number [1] = sc.nextInt();
//               number [2] = sc.nextInt();
//                     number [3] = sc.nextInt();

//    System.out.println("A ="+number[0]);
//        System.out.println("B ="+number [1]);
//              System.out.println("C ="+number [2]);
//                    System.out.println("D="+number [3]);

//   } 
// }
// {
//     public static void incressMarks(int marks[]){
//         int i;
//         for(i=0; i<marks.length; i++){
//            marks[i]=marks[i]-2;
//         }

//     }
//     public static void main (String arg[]){
//        int marks[]={89, 78, 88, 90};
//        incressMarks(marks);
//        int i;
//        for(i=0; i<marks.length; i++){
//         System.out.print(marks[i]+" ");
//        }
//        System.out.println();
//         // int bigNumber [] ={100, 200, 300, 400};
//         // System.out.println("length = "+bigNumber.length); 
//     }

//     public static int linearSearch(int number[], int key){
//         int i;
//         for(i=0; i<number.length; i++){
//             if(number[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     public static void main(String arg[]){
//         int number[] = {3, 5, 1, 7, 2, 6};
//         int key = 7;
//         int index=linearSearch(number,key);
//         if(index==-1){
//             System.out.println("not exiest the key");
//         }else{
//             System.out.println("index = "+index);
//         }
//     }
// }
// import java.util.*;
// public class arrays{
//     public static int getLargest(int number[]){
//         int largst= Integer.MIN_VALUE;
//         int i;

//         for(i=0; i<number.length; i++){
//             if(largst<number[i]){
//                largst=number[i];
//             }
//         }
//         return largst;
//     }
//     public static void main(String arg[]){
//         Scanner sc =new Scanner(System.in);
//         int number[] = {2, 3, 5, 7,1, 3, 4};

//         System.out.println("largext number = "+getLargest(number));
//     }
// }

// public static int getsmallest(int number[]){
//         int small= Integer.MAX_VALUE;
//         int i;

//         for(i=0; i<number.length; i++){
//             if(small>number[i]){
//               small=number[i];
//             }
//         }
//         return small;
//     }
//     public static void main(String arg[]){
//         Scanner sc =new Scanner(System.in);
//         int number[] = {2, 3, 5, 7,1, 3, 4};

//         System.out.println("smallest number = "+getsmallest(number));
//     }
// }
// import java.util.*;

// public class arrays{
//     public static void reverse(int number []){
//         int first = 0 ;
//         int last =number.length;
//         while(first<last){
//             int temp ;
//             temp = number[last];
//             number[last]=number[first];
//             number[first]= temp;
//             first++;
//             last--;
//         }

//     }
//     public static void main(String arg[]){
//         int number[] ={2, 4, 6, 7, 10};
//         reverse(number);
//         int i;
//         for(i=0; i<number.length; i++){
//             System.out.print(number[i]+" ");
//         }
//         System.out.println();
//     }
// }
// public static void reverse (int number[]){
//     int first = 0;
//     int last = number.length-1;
//     while(first<last){
//         int temp;
//         temp = number[last];
//         number[last]=number[first];
//         number[first]=temp;
//         first++;
//         last--;

//     }
// }
// public static void main(String arg[]){
//     int number []={9,3,5,1,2,7};
//     reverse(number);
//     int i;
//     for(i=0; i<number.length; i++){
//         System.out.print(number[i]+" ");
//     }
//     System.out.println();
// }
// }
// public static void reverse(int number[]){
//     int first=0; 
//     int last = number.length-1;
//    while(first<last){

//     int temp;
//     temp = number[last];
//     number[last] = number[first];
//     number[first] = temp;
//     first++;
//     last--;
//    }
// }
// public static void main(String arg[]){
//     int number[] = {2, 4, 5, 7, 9};
//     reverse(number);
//     int i;
//     for(i=0; i<number.length; i++){
//         System.out.print(number[i]+" ");
//     }
//     System.out.println();
//     }
// }
//                         <<<<<<<<    LINEAR SEARCH    >>>>>>>>
// public static int LinearSearch(int number[], int key){
//     int i;
//     for(i=0; i<number.length; i++){
//         if(number[i]==key){
//             return i;
//         }
//     }
//     return -1;          //for invaild number
// }
// public static void main(String arg[]){
//     int number[]={2, 4, 1, 6, 3, 9, 4};
//     int key = 3;
//     int index = LinearSearch(number,key);
//     if(index==-1){
//         System.out.println("there are not exist");
//     }else{
//         System.out.println("index is = "+index);
//     }
// }
// }

//                 <<<<<<   PAIRS IN ARRAY    >>>>>>
// public static void pairs(int number[]){
//     int tp = 0;
//     int i, j;
//     for(i=0; i<number.length; i++){
//         int curr = number[i];//2,4,5,7,9,3
//     for(j=i+1; j<number.length; j++){
//         System.out.print("("+curr+","+number[j]+")");
//         tp++;
//     }
//     System.out.println();
// }
// System.out.println("total of pairs = "+tp);
// }

// public static void main(String arg[]){
//  int number[]={2, 4, 5, 7, 9, 3};
//  pairs(number);
// }
// }

//     <<<<<<<<   SUBARRAYS   >>>>>>>>
//  public static void Subarray(int number[]){
//     int i, j, k;
//     int ts = 0;
//     for(i=0; i<number.length; i++){
//         int start = i;
//         for(j=i+1; j<number.length; j++){
//             int end = j;
//             for(k=start; k<=end; k++){
//                 System.out.print(number[k]+" ");
//             }
//             ts++;
//             System.out.println();
//         }

//     }
//     System.out.println("subarray is = "+ ts);
//  }
//     public static void main(String arg[]){
//     int number[] = {2, 4, 5, 6, 7};
//      Subarray(number);
//     }
// }
  import java.util.*;
  public class arrays{
    public static void maxSubarraySum(int number[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int i,j,k;
        for(i=0; i<number.length; i++){
            int start = i;
            for(j=i; j<number.length; j++){
                int end = j;
                currSum = 0;
                for(k=start; k<=end; k++){
                    currSum += number[k];
                }
                System.out.println(currSum);
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }

        }
        System.out.println("maxSum  = "+maxSum);
    }
    public static void main (String arg[]){
      int number[] = {2 , 4, 6, 8, 10};

    maxSubarraySum(number);
  }
  }
//   import java.util.*;
//    public class arrays{

//     public static void MaxSubarraySum(int number[]){
//         int currSum = 0;
//         int maxSum = Integer.MIN_VALUE;
//         int prefix [] = new int[number.length];
//         prefix[0] = number[0];
//         for(int i=1; i<number.length; i++){
//             prefix[i] = prefix[i-1]+number[i];
//         }
//         int i, j ;
//         for(i = 0; i<number.length; i++){
//             int start = i;
//             for(j=i; j<number.length; j++){
//                 int end = j;
//                 currSum = start==0?prefix[end]:prefix[end]-prefix[start-1];
//              if(maxSum<currSum){
//                 maxSum = currSum;
//              }
//             }
//         }
//         System.out.println(maxSum);
//     }
//     public static void kadance(int number[]){
//         int currSum = 0;
//         int maxSum = Integer.MIN_VALUE;
//         for(int i=0; i<number.length; i++){
//             currSum += number[i];
//             if(currSum<0){
//                 currSum = 0;
//             }
//             maxSum = Math.max(currSum, maxSum);

//     }
//     System.out.println("our max sum of subarray = "+ maxSum);

//     }
//         public static void main(String arg []){
//             int number []= {1, -2, 6, -1, 3};
//             kadance(number);
//             //MaxSubarraySum(number);
//         }

//         }

//     // LINEAR SEARCH
//     public static int LinearSearch(int number[], int key){
//         int i;
//         for(i=0; i<number.length; i++){
//             if(number[i]==key){
//                 return i;
//             }
//         }
//         return -1;
//     }
//     // REVERSE OF ARRARY
//     public static void ReverseArray(int number[]){
//         int first = 0;
//         int last = number.length-1;
//         while(first<last){
//             int temp;
//             temp = number[last];
//             number[last]=number[first];
//             number[first]=temp;
//         first++;
//         last--;
//         }
//     }
//     public static void main (String arg[]){
//         int number[] = {2 , 3, 5, 7, 9, 10};
//        ReverseArray(number);
//        int i;
//        for(i=0; i<number.length; i++){
//         System.out.print(number[i]+" ,");
//        }
//        System.out.println();
//         // int key = 7;
//         //System.out.println("index = "+LinearSearch(number,key));
//         //System.out.println("index = "+BinarySearch(number,key));
//     }
//  }
// import java.util.*;
//      public class arrays{
// public static int BinarySearch(int number[],int key){
//  int start = 0;
//  int end = number.length-1;
//  while(start<=end){
//    int mid = (start+end)/2;
//    if(number[mid]==key){
//     return mid;
//    } if(number[mid]<=key){
//     start=mid+1;
//    }else{
//     end=mid-1;
//    }
//  }
//  return -1;
// }

//     //     public static int BinarySearch(int number [] , int key){
//     //         int start =0; int end = number.length-1;
//     //         while(start<=end){
//     //             int mid = (start+end)/2;
//     //                if(number[mid]==key){
//     //                 return mid;
//     //                }if(number[mid]<=key){
//     //                     start = mid + 1;
//     //                }else{
//     //                    end = mid-1;
//     //                }
//     //         }
//     //              return -1;
//     //     }
//         public static void main(String arg[]){
//             int number[]={2, 4, 5, 7, 8, 10, 3};
//             int key = 7;
//            int index = BinarySearch(number,key);
//            System.out.println(index);
//         }

//     }
// import java.util.*;
// public class arrays{
// public static int LinearSearch(int number[], int key){
//  int i; 
//  for(i=0; i<number.length; i++){
//     if(number[i]==key){
//         return i;
//     }
//     }
//  return -1;     // not found
// }
// public static void ReverseArray(int number[]){
//     int first=0 , last=number.length-1;
//     while(first<=last){
//         int temp;
//         temp = number[last];
//         number[last] = number[first];
//         number[first]= temp;
//         first++;
//         last--;
//     }
// }

//         public static int BinarySearch(int number[],int key){
//      int start = 0;
//      int end = number.length-1;
//      while(start<=end){
//        int mid = (start+end)/2;
//        if(number[mid]==key){
//         return mid;
//        } if(number[mid]<=key){
//         start=mid+1;
//        }else{
//         end=mid-1;
//        }
//      }
//      return -1;
//     }
//    public static void main(String arg[]){

//    int number[] = {2, 4, 6, 7, 9, 10};
//    int key = 7;

//         int index = BinarySearch(number, key);
//         System.out.println(index);
//     ReverseArray(number);
//     int i;
//     for(i=0; i<number.length; i++){
//         System.out.print(number[i]+" ");
//     }
//     System.out.println();
//     // int key = 3;
//    // System.out.println(LinearSearch(number, key));
//     }
// }
// BINAERY SEARCH
// import java.util.*;
// public class arrays{
//     public static int BinearySearch(int number[], int key){
//       int start = 0; int end = number.length-1;
//       while(start<end){
//         int mid = (start+end)/2;
//         if(number[mid]==key){
//             return mid;
//         }
//         if(number[mid]<=key){
//             start = mid+1;
//         }else{
//             end = mid-1;
//         }
//       }
//       return -1; //not found
//     }
//     //Linear Search
//     public static int Linearsearch(int number[], int key){
//         int i;
//         for(i=0; i<number.length; i++){
//             if(number[i]==key){
//                 return i;
//             }  
//         }
//         return -1;
//     }
//     public static void Reverse(int number[]){        // sorted Array
//       int first = 0; 
//       int last = number.length-1;
//       while(first<=last){
//         int temp ;
//         temp = number[last];
//         number[last] = number[first];
//         number[first] = temp;

//       first++;
//       last--;
//       }
//     }
//     public static void main(String arg[]){
//         int number[] = { 2, 4, 7, 8, 10};
//         Reverse(number);
//         int i;
//         for(i=0; i<number.length; i++){
//             System.out.print(number[i]+",");
//         }   
//         System.out.println();     // int key = 7;
//         // System.out.println(Linearsearch(number,key));
//       //  System.out.println(BinearySearch(number,key));
//     }
// }
// import java.util.*;

// import javax.swing.SpringLayout;

// public class arrays {
//     public static void pairs(int number[]) {
//         int tp = 0;
//         int i, j;
//         for (i = 0; i < number.length; i++) {
//             int curr = number[i];
//             for (j = i + 1; j < number.length; j++) {
//                 System.out.print("(" + curr + "," + number[j] + ")");
//                 tp++;
               
//             }
//             System.out.println();
           
//         }
        
//         System.out.println("total pairs in array -> " + tp);
//     }
//     public static void Subarray(int number[]){
//         int ts =0; 
//         int i, j, k;
//         for(i=0; i<number.length; i++){
//             int start = i;
//             for(j=i; j<number.length; j++){
//                 int end = j;
//                 for(k=start; k<=end; k++){
//                    //Subarray
//                     System.out.print(number[k]+" ");
//                 }
//                 ts++;
//                 System.out.println();
//             }
//             System.out.println();
//         }
//         System.out.println("total subarrays --> "+ts);
//     }
//     //Binary Search
//    public static int BinarySearch(int number[] , int key){
//        int start = 0;
//        int end = number.length -1;
//       while(start<=end){
//         int mid;
//         mid=(start+end)/2;
//         if(number[mid]==key){
//             return mid;
//         }if(number[mid]<=key){
//            start = mid+1;
//         }else{
//             end = mid-1;
//         }
//       }
//       return -1;   //not found
//    }
    
//     public static void main(String arg[]) {
//         int number[] = { 2, 4, 6, 8, 10 };
//         int key = 8;
//        System.out.println(BinarySearch(number, key)); 
//      // Subarray(number);
//      //  pairs(number);
//     }`
// }
  // import java.util.*;
  // public class array{
  //    public static int duplicate(int number[]){
  //     int new_number;
  //     for(int i=0; i<number.length; i++){
  //       if(number[i]==number[i]){
  //           return i;
  //       }
         
  //       }
  //     return -1;
  //    }
  //    public static int  twoNumSum(int arr[], int target){
  //      for(int i=0; i<arr.length-1; i++){
  //       for(int j=i+1; j<arr.length-1; j++){
  //         if(arr[i]+arr[j]==target){
  //         System.out.println("("+i+","+j+")");
            
  //         }
  //       }
        
  //      }return -1;
  //    }
  //    public static void main(String[] args) {
  //     int arr[] = {4,5,6,3,2};
  //     int target = 11;
  //     twoNumSum(arr, target); 
  //     // int number[] = {0,0,1,1,1,2,2,3,3,4};
  //     // duplicate(number);
  //     // for(int i=0; i<=number.length; i++){
  //     //   System.out.print(number[i]+" ");
  //     // }
  //    // System.out.println();
  //    }
  // } 