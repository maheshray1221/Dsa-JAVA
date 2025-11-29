import java.util.*;
public class TCS {
    // add an Element in Array
    public static int []addElement(int arr[], int x){
      int n = arr.length;
      int newArr[] = new int[n+1];
      for(int i=0; i<arr.length; i++){
        newArr[i] = arr[i];
        newArr[n] = x;
      }
      return newArr;
      // kisi v array ko return krne ke liye function me "[]" dena parta hai.
    }
    public static void main(String arg[]){
    int arr[] = {2,4,2,5,6};
    int x = 8;
    int arrprint = addElement(arr, x);
    System.out.println(Arrays.toString(arrprint));
    }
}


