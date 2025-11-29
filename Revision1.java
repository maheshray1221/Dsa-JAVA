import java.util.*;
public class Revision1 {
    //--------------> Merge Sort  <---------------------------
    // public static void MergeSort(int arr[], int si, int ei){
    //     // Base
    //     if(si>=ei){
    //         return;
    //     }
    //     // kaam
    //     int mid = si+(ei-si)/2;
            
    //     MergeSort(arr,si,mid);   // left MS 
    //     MergeSort(arr,mid+1,ei);  // Right MS

    //     // merge - function
    //     Merge(arr,si,mid,ei);
    // }
    // public static void Merge(int arr[], int si, int mid, int ei){
    //     // temp Array
    //     int temp [] = new int [ei-si+1];
    //     // /intialige
    //     int i = si;
    //     int j = mid+1;
    //     int k = 0;

    //     // Merging
    //     while(i<=mid && j<=ei){
    //         if(arr[i] < arr[j]){
    //             temp[k] = arr[i];
    //             i++;
    //         }else{
    //             temp[k] = arr[j];
    //             j++;
    //         }
    //         k++;
    //     }
    //     // Bache hue part ke liye
    //     while(i<=mid){
    //         temp[k++] = arr[i++];
    //     }

    //     while(j<=ei){
    //         temp[k++] = arr[j++];
    //     }

    //     // Copy in orginal Array
    //     for( k=0, i=si;  k<temp.length; k++ , i++ ){
    //        arr[i] = temp[k];
    //     } 
    // }

    // // -----------------> Quick Sort  <--------------------------------

    // public static void QuickSort(int arr[], int si, int ei){
    //     // base
    //     if(si>=ei){
    //         return;
    //     }
    //     // kaam
    //     int pIdx = partition(arr,si,ei);
        
    //     QuickSort(arr,si,pIdx-1);  // leftside Sort
    //     QuickSort(arr,pIdx+1,ei);  // rightside sort

    // }
    // public static int partition(int arr[], int si, int ei){
    //     int pivot = arr[ei];
    //     int i = si-1;  // space for less value of pivot
    //     for(int j=si; j<ei; j++){
    //         if(arr[j] <= pivot){
    //             i++;
    //             //swap
    //             int temp = arr[j];
    //             arr[j] = arr[i];
    //             arr[i] = temp; 
    //         }
    //     }
    //     i++;
    //     int temp = pivot;
    //     arr[ei] = arr[i];
    //     arr[i] = temp;
    //     return i;
    // }
    // public static void PrintArr(int arr[]){
    //     for(int i=0; i<arr.length; i++){
    //         System.out.print(arr[i]+" ");
    //     }
    //     System.out.println();
    // }
    // // --------------------->  Roted & sorted Search in Array <-------------------

    // public static int Search(int arr[], int tar, int si, int ei){
    //     // base

    //     // kaam
    //     int mid = si+(ei-si)/2;
    //     if (arr[mid] == tar) {
    //         return mid;
    //     }
    //     //case 1 : mid lie b/W line 1 
    //     if(arr[si]<=arr[mid]){
    //       // case A: tarr line 1 ke left 
    //       if(arr[si]<=tar && tar<=arr[mid-1]){
    //         return Search(arr, tar, si, mid-1);
    //       }
    //       // Case B: tarr mid ke right side
    //       else{
    //         return Search(arr, tar, mid+1, ei);
    //       } 
    //     }  
    //     // case 2 : line 2
    //     else{
    //      // Case c: tarr line 2 ke right side
    //      if (arr[mid+1]<=arr[ei]) {
    //         return Search(arr, tar, mid+1, ei);
    //      }
    //      else{
    //         // Case d: tarr mid ke left side
    //         return Search(arr, tar, si, mid-1);
    //      }
    //     }
    //}
    public static void MergeSort(int arr[], int si, int ei){
        // base
        if (si>=ei) {
            return;
        }
        // kaam
        int mid = si+(ei-si)/2;

        //left side
        MergeSort(arr, si, mid);
        // right side
        MergeSort(arr, mid+1, ei);

        // function
        Merge(arr, si, mid, ei);
    }
    public static void Merge(int arr[], int si, int mid, int ei){
        int temp [] = new int [ei-si+1];
        // inetialize
        int i=si;
        int j = mid+1;
        int k=0;
        while (i<=mid && j<= ei) {
            if (arr[i]<arr[j]) {
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }   
            k++;
        }
        // bache hue part ke liye
        while (i<=mid) {
            temp[k++] = arr[i++];
        }
        while (j<=ei) {
            temp[k++] = arr[j++];
        }
        for(k=0,i=si; k<temp.length; k++,i++){
            arr[i] = temp[k];
        }
    }
    public static void QuickSort(int arr[], int si, int ei){
        // base 
        if(si>=ei){
            return;
        }
        // function
        int pIdx = partition(arr, si,  ei);
        // kaam
        // left side
        QuickSort(arr, si, pIdx-1);
        // right side
        QuickSort(arr, pIdx+1 ,ei);
    }
    public static int partition(int arr[], int si, int ei){
        int pivot = arr[ei];
        int i= si-1;
        for(int j=si; j<arr.length; j++){
            if (arr[j]< pivot) {
                //swap
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] =  temp;
        return i;
    }
    public static void PrintArr(int arr[]){
        for(int i=0; i<=arr.length-1; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    // roted & sorted arr search
    public static int Search(int arr[] , int si, int ei, int tar){
        // base
          if (si>ei) {
            return -1;
          }
        // kaam
        int mid = si+(ei-si)/2;
          if(arr[mid] == tar){
            return mid;
          }
          // target in line 1
          if(arr[si] <= arr[mid]){
            if(arr[si]<= tar && tar <= arr[mid]){
                return Search(arr, si, mid-1, tar);
            }else{
                return Search(arr, mid+1, ei, tar);
            }
          }
          else{
            if(arr[mid]<= tar && tar<= arr[ei]){
            return Search(arr, mid+1, ei, tar);
            }else{
                return Search(arr, si, mid-1, tar);
            }
          }
   }
   // Merge Sort for String
   public static void mergesort(String arr[], int si, int ei){
    if (si>=ei) {
        return;
    }
    int mid = si+(ei-si)/2;
    mergesort(arr, si, mid);
    mergesort(arr, mid+1, ei);
    merge(arr, si, mid, ei);
   }
   public static void merge(String arr[], int si, int mid, int ei){
    String temp [] = new String[ei-si+1];
    int i=si;
    int j=mid+1;
    int k=0;
    while (i<=mid && j<=ei) {
        if (arr[i]<=arr[j]) {
            temp[k] = arr[i];
        }
    }
   }
    public static void main(String arg[]){
       String arr [] = {"Mahesh","Heama","kalu","Bachaa"};
       mergesort(arr,0,arr.length-1);
       
    }
}