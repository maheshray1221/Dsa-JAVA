// import java.util.*;

// public class sorting {

    // public static void incres(int num[]){
    //     for(int i=0; i<num.length; i++){
    //         System.out.print(num[i]+" ");
    //     }
    //     System.out.println();
    // }
    // decresing order
//     public static void decress(Integer num[]){
//         for(int i=0; i<num.length; i++){
//                     System.out.print(num[i]+" ");
//                 }
//                 System.out.println();
//             }
    
//     public static void main(String[] args) {
//       Integer num [] = {12, 32, 11, 2, 3};
//         Arrays.sort(num,0,3,Collections.reverseOrder());
//        decress(num);
//     }
// }
//     public static void bubbleSort(int arr[]) {
//         int swap = 0;
//         for (int turn = 0; turn <= arr.length - 2; turn++) {
//             for (int j = 0; j <= arr.length - 2 - turn; j++) {
//                 if (arr[j] > arr[j + 1]) {
//                     int temp = arr[j];
//                     arr[j] = arr[j + 1];
//                     arr[j + 1] = temp;
//                     swap++;
//                 }
//             }
//         }
//         System.out.println("the loop was run only --> "+swap+"th time");
//     }

//     public static void printarr(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i] + " ");
//         }
//         System.out.println();
//     }
//     public static void SelectionSort(int arr[]){
//         //cout turn
//         for(int i=0; i<=arr.length-2; i++){
//             int minpos = i;
//             for(int j=i+1; j<=arr.length-1; j++){
//                 if(arr[minpos]>arr[j]){
//                     minpos= j;
//                 }
//             }
//             //swap
//             int temp = arr[minpos];
//             arr[minpos]= arr[i];
//             arr[i]=temp;
//         }
//     }

//     public static void main(String arg[]) {
//         int arr[] = { 5, 4, 1, 3, 2 };
//         SelectionSort(arr);
//         //bubbleSort(arr);
//         printarr(arr);
//     }
// }
// import java.util.*;
// public class Sort{
//     // BUBBLE SORT
//     public static void bubble(int arr[]){
//         int n= arr.length;
//         for(int i=0; i<n-1; i++){
//             for(int j=0; j<n-1-i; j++){
          
//              if(arr[j]>arr[j+1]){
//                     int temp = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = temp;
//                 }
          
//             }
//         }
//     }
//     //selecion sort
//     public static void selection(int arr[]){
//         int n=arr.length;
//         for(int i=0; i<n-1; i++){
//             int minpos = i;
//             for(int j=i+1; j<n-1; j++){
//                 if(arr[minpos]>arr[j]){
//                     minpos = j;
//                 }
//             }
//             int temp = arr[minpos];
//             arr[minpos] = arr[i];
//             arr[i] = temp;

//         }
//     }
//     public static void main(String arg[]){
//         int arr[] = {23, 43, 12, 65, 17, 77};
//         selection(arr);
//         //bubble(arr);
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
// }
//     public static void bubble(int arr[]){
//         for(int i=0; i<arr.length-1; i++){ // turn = i
//             for(int j=0; j<arr.length-1-i; j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = temp;
//                 }
//             }
//         }
//     }
//     public static void main(String arg[]){
//         int arr[]={5, 4, 2, 3, 1};
//         bubble(arr);
//         for(int i=1; i<=arr.length; i++){
//             System.out.print(i+" ");
//         }
//         System.out.println();
//     }
// }
//     public static void Sorting(int arr[]){
//         int turn , j;
//         int swap = 0;
//         for(turn=0; turn<=arr.length-2; turn++){
//             for(j=0; j<=arr.length-2-turn; j++){
//                 if(arr[j]>arr[j+1]){
//                     //swapin
//                     int temp = arr[j];
//                     arr[j]=arr[j+1];
//                     arr[j+1] = temp;
//                swap++; 
//             }
                
//             }
//         }
//         System.out.println(swap);
//     }

//     public static void main(String[] args) {
//         int arr[] = {5, 4, 1, 3, 2};
//         Sorting(arr);
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
// }   
    // }
    // public static void selection(int arr[]){
    //     int n= arr.length;
    //     for(int i=0; i<n-1; i++){
    //         int smallest = i;
    //         for(int j=i+1; j<n; j++){
    //             if(arr[smallest]<arr[j]){
    //                smallest=j;
    //             }
    //         }
    //         int temp = arr[smallest];
    //         arr[smallest] = arr[i];
    //         arr[i] = temp;
    //     }
    // }

//     public static void bubble(int arr[]){
//         for(int i=0; i<arr.length-1; i++){
//             for(int j=0; i<arr.length-1-i; j++){
//                 if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                 }
//             }
//         }
//     }
//import java.util.*;
 
    //  public static void Bubble(int arr[]){
        
    //     for(int i=0; i<arr.length-1; i++){
    //         for(int j=0; j<arr.length-1-i; j++){
    //             if(arr[j]>arr[j+1]){
    //                 int temp = arr[j];
    //                 arr[j] = arr[j+1];
    //                 arr[j+1] = temp;
    //             }
    //         }
    //     }
    // }
    // bubble sort
//     public static void bubble(int arr[]){
//         for(int i=0; i<arr.length-1; i++){
//             for(int j=0; j<arr.length-1-i; j++){
//                 if(arr[j]>arr[j+1]){
//                     int temp = arr[j];
//                     arr[j]= arr[j+1];
//                     arr[j+1] = temp;
//                 }
//             }
//         }
//     }
//     // selection sort
//     public static void selection(int arr[]){
//     for(int i=0; i<arr.length- 1; i++){
//         int minpos = i;
//         for(int j=i+1; j<arr.length; j++){
//              if(arr[minpos]>arr[j]){
//                 minpos = j;
//              }
//         }
//         int temp = arr[minpos];
//         arr[minpos] = arr[i];
//         arr[i] = temp;
//     }
//     } 
//     // insertion sort
//     public static void insertion(int arr[]) {
//         for(int i=1; i<arr.length; i++){
//             int curr = arr[i];
//             int prev= i-1;
//             while(prev>=0 &&  arr[prev]> curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//                 // insertion
//              arr[prev+1] = curr;
            
//         }
//     }
//     public static void main(String[] args) {
//         int arr[] = {1, 3, 2, 5, 11, 4};
//         insertion(arr);
        
//         //selection(arr);
//         //bubble(arr);
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
// }
// public static void bubbleSort(int num[]){
//     for(int i=0; i<num.length-1; i++){
//         for(int j=0; j<num.length-1-i; j++){
//             if(num[j]<num[j+1]){
//                 int temp = num[j];
//                 num[j] = num[j+1];
//                 num[j+1] = temp;
//             }
//         }
//     }
// }
// public static void selecion(int num[]){
//     for(int i=0; i<num.length-1; i++){
//         int minpos = i;
//         for(int j=i+1; j<num.length; j++){
//             if(num[minpos]<num[j]){
//                 minpos = j;
//             }
//         }
//         int temp = num[minpos];
//         num[minpos] = num[i];
//         num[i] = temp;
//     }
// }
// public static void insertion(int num[]){
//     for(int i=1; i<num.length; i++){
//         int curr = num[i];
//         int prev = i-1;
//         while(prev >= 0 && num[prev]<=curr){
//             num[prev+1] = num[prev];
//             prev--;
//         } 
//         num[prev+1] = curr;
//     }
// }
// // inbilt sort
// public static void sort(int num[]){

// }
// public static void main(String arg[]){
//     int num [] = {3,4,6,1,9,2};
// //    selecion(num);
//        insertion(num); 
// // bubbleSort(num);
//     for(int i=0; i<num.length; i++){
//         System.out.print(num[i]+" ");
//     }
//     System.out.println();
// }
// }
// import java.util.Arrays;
// import java.util.Collections;
// import java.util.*;
// public class Sort{
//     //for decresing order
//     public static void decress(Integer arr[]){
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     // for incresing order
//     public static void inbilt(int arr[]){
//         for(int i=0; i<arr.length; i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//        Integer arr[] = {3,4,6,1,9,2};
//         Arrays.sort(arr,0,4,Collections.reverseOrder());
//       decress(arr);
//     }
// }
