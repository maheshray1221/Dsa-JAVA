import java.util.*;
public class Divid {
    public static void mergesort(int arr[], int si, int ei ){
       // base case
       if(si<=ei){
        return;
       }
       int mid = si+(ei-si)/2;
        mergesort(arr, si,mid);// left part
        mergesort(arr , mid+1, ei); // right part
        merge(arr , si, mid, ei);

    }
    public static void merge(int arr[], int si, int mid, int ei){
     int temp[] = new int[ei-si+1];
     int i = si;// itration for left part
     int j = mid+1;// itration for right part
     int k = 0;// iteration for temp
     // compresion
     while(i<= mid && j<= ei){
        if(arr[i]<arr[j]){
            temp[k] = arr[i];
            i++;
        }else{
             temp [k] = arr[j];
             j++;
        }
        k++;
     }
     // bacha hua left part
     while(i<=mid){
        temp[k++] = arr[i++];
     }
     // bacha hua right part
     while(j<=ei){
        temp[k++] = arr [j++];
     } 
     // copy of temp to orginal arr 
     for(k=0 , i=si; k<=temp.length-1; k++,i++){
        arr[i] = temp[k];
     }
    }

    public static void main(String arg[]){
        int arr [] = {6, 3, 9, 5, 2, 8};
        mergesort(arr, 0,arr.length-1);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
