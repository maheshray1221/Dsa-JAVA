import java.util.*;
   public class Divid{
      // MERGESORT
     public static void print(int arr[]){
      for(int i=0; i<arr.length; i++){
         System.out.print(arr[i]+" ");
      }
      System.out.println();
     }
     // 1. Devide
     public static void mergeSort(int arr[], int si , int ei){
         // base case
         while(si>=ei){
            return;
         }
         int mid = si + (ei-si)/2;
         // left part
         mergeSort(arr, si, mid);
         // right part
         mergeSort(arr, mid+1, ei);
         // merge
         merge(arr,si, mid, ei);
     }
      // 2. merge function
     public static void merge(int arr[], int si, int mid, int ei){
      // merge --> temprery array
      int temp[] = new int [ei-si+1];
      // left part itrator 
      int i = si;
      // right part itrator
      int j = mid+1;
      // temp arr itrator
      int k = 0;
       //compare
       while(i<=mid && j<=ei){
       if(arr[i]<arr[j]){
         temp[k] = arr[i];
         i++;
       }else{
         temp[k] = arr[j];
         j++;
       }
       k++;
      }
   // left bacha hua 
   while(i<=mid){
      temp[k++] = arr[i++];
   }
   // right part bacha hua
   while(j<=ei){
      temp[k++] = arr[j++];
   }
   // temp arr copy in orginal arr
   for( k=0 ,i=si; k<temp.length-1; k++, i++){
      arr[i] = temp [k];
   }
}

// Quick sort (Pivot and Partition)
public static void Quicksort(int arr[], int si, int ei){
   // base case 
   while(si>=ei){
      return ;
   }
   int pIdx = partition(arr,si,ei);
   // left part 
   Quicksort(arr, si, pIdx-1);
   // right part
   Quicksort(arr, pIdx+1, ei);
}
public static int partition(int arr[], int si, int ei){
   int pivot = arr[ei];
   int i = si-1;
   for(int j = si ; j<ei; j++){
      if(arr[j]<=pivot){
         i++;
         // swap
         int temp  = arr[j];
         arr[j] = arr[i];
          arr[i] = temp;
      }
   }
      i++;
          int temp  = pivot;
         arr[ei] = arr[i];
          arr[i] = temp;
          return i;
}
// search in sorted rotated
public static int Search(int arr[], int tar ,int si, int ei){
   /// basse case
   if(si>ei){
      return -1;
   }
   // kaam
   int mid = si+(ei-si)/2;
   if(arr[mid]==tar){
      return mid;
   }
   
      // mid on L1
      if(arr[si]<=arr[mid]){
    // case 1  --> Left part
     if(arr[si]<=tar && tar<=arr[mid] ){
      return Search(arr, tar, si, mid-1);
     }
     // case 2 --> Right part
     else{
      return  Search(arr, tar, mid+1, ei);
     }
      
   }else{
     // case 3 -->Right
     if(arr[mid+1]<=tar && tar<= arr[ei]){
     return Search(arr, tar, mid+1, ei);
     }
     // case 4  --> left
     else{
     return Search(arr, tar, si, mid-1);
     }
   }
}
    public static void main(String arg[]){
    int arr[] = {6,3,9,5,2,8};
    int index = Search(arr, 2, 0, arr.length-1);
    System.out.println(index);
    
   // Quicksort(arr, 0, arr.length-1);
   // print(arr);
   
   // mergeSort(arr, 0, arr.length-1); 
   // print(arr);
}
   }