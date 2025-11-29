import java.util.*;
public class HeapsPQ {
   // --------------->>MAXHeap - Incresing Order <<----------------
//    public static void heapify(int arr[] , int i, int size){
//       int left = 2*i+1;
//       int right = 2*i+2;
//       int MaxIdx = i;
//       if(left < size && arr[left]>arr[MaxIdx]){
//          MaxIdx = left;
//       }
//       if (right < size && arr[right]>arr[MaxIdx]) {
//          MaxIdx = right;
//       }
//       if (MaxIdx != i) {
//          // swap
//          int temp = arr[i];
//          arr[i] = arr[MaxIdx];
//          arr[MaxIdx] = temp;
//          heapify(arr, MaxIdx, size);
//       }
//    }
//    public static void HeapSort(int arr[]){
//        // crate a maxHeap
//       int n = arr.length;
//       for(int i=n/2; i>=0; i--){
//          heapify(arr,i,n);
//       }

//       // swap last to fisrt
//       for(int i=n-1; i>=0; i--){
//          //swap
//          int temp = arr[0];
//          arr[0] = arr[i];
//          arr[i] = temp;
//          heapify(arr,0,i);
//       }
//    }
//    public static void main(String arg[]){
//       int arr[] = {1,2,4,5,3};
//       HeapSort(arr);
//       // print 
//       for(int i=0; i<arr.length; i++){
//          System.out.print(arr[i]+" ");
//       }
//       System.out.println();
//    }
// }


 //---------------->>> MINHeap - Decresing Order <<<--------------
//  public static void heapify(int arr[] , int i, int size){
//    int left = 2*i+1;
//    int right = 2*i+2;
//    int MinIdx = i;
//    if(left < size && arr[left]<arr[MinIdx]){
//       MinIdx = left;
//    }
//    if (right < size && arr[right]<arr[MinIdx]) {
//       MinIdx = right;
//    }
//    if (MinIdx != i) {
//       // swap
//       int temp = arr[i];
//       arr[i] = arr[MinIdx];
//       arr[MinIdx] = temp;
//       heapify(arr, MinIdx, size);
//    }
// }
// public static void HeapSort(int arr[]){
//     // crate a maxHeap
//    int n = arr.length;
//    for(int i=n/2; i>=0; i--){
//       heapify(arr,i,n);
//    }

//    // swap last to fisrt
//    for(int i=n-1; i>=0; i--){
//       //swap
//       int temp = arr[0];
//       arr[0] = arr[i];
//       arr[i] = temp;
//       heapify(arr,0,i);
//    }
// }
// public static void main(String arg[]){
//    int arr[] = {1,2,4,5,3};
//    HeapSort(arr);
//    // print 
//    for(int i=0; i<arr.length; i++){
//       System.out.print(arr[i]+" ");
//    }
//    System.out.println();
// }
// }
   //  static class Heap{
   //    // -----------------------min heap ----------------------------
   //    ArrayList<Integer>arr = new ArrayList<>();
   //    public void add(int data){
   //       arr.add(data);
   //       int x = arr.size()-1;
   //       int par = (x-1)/2;
   //       while(arr.get(x)<arr.get(par)){
   //        // swap
   //        int temp = arr.get(x);
   //        arr.set(x, arr.get(par));
   //        arr.set(par, temp);
   //        x = par;
   //        par = (x-1)/2;
   //       }
        
   //    }
   //    public int peek(){
   //       return arr.get(0);
   //    } 
   //    private void heapify(int i){
   //     int left = 2*i+1;
   //     int right = 2*i+2;
   //     int minIdx = i;
   //     if (left<arr.size() && arr.get(minIdx)>arr.get(left)) {
   //        minIdx = left;
   //     }
   //     if (right < arr.size() && arr.get(minIdx)>arr.get(right)) {
   //       minIdx = right; 
   //     }
   //     if (minIdx != i) {
   //        int temp = arr.get(i);
   //        arr.set(i,arr.get(minIdx));
   //        arr.set(minIdx, temp);
   //        heapify(minIdx);
   //     }
   //    }
   //    public int remove(){
   //     int data = arr.get(0);
   //     // swap first to last
   //     int temp = arr.get(0);
   //     arr.set(0,arr.get(arr.size()-1) );
   //     arr.set(arr.size()-1, temp);
   //     // remove last node
   //     arr.remove(arr.size()-1);
   //     // fixed heapify
   //     heapify(0);
   //     return data;
   //    }
   //    public boolean isEmpty(){
   //     return arr.size()==0;
   //    }
//   }
  // -----------------------  max heap ----------------------------
   //      ArrayList<Integer>arr = new ArrayList<>();
   //      public void add(int data){
   //         arr.add(data);
   //         int x = arr.size()-1;
   //         int par = (x-1)/2;
   //         while(arr.get(x)>arr.get(par)){
   //          // swap
   //          int temp = arr.get(x);
   //          arr.set(x, arr.get(par));
   //          arr.set(par, temp);
   //          x = par;
   //          par = (x-1)/2;
   //         }
          
   //      }
   //      public int peek(){
   //         return arr.get(0);
   //      } 
   //      private void heapify(int i){
   //       int left = 2*i+1;
   //       int right = 2*i+2;
   //       int minIdx = i;
   //       if (left<arr.size() && arr.get(minIdx)<arr.get(left)) {
   //          minIdx = left;
   //       }
   //       if (right < arr.size() && arr.get(minIdx)<arr.get(right)) {
   //         minIdx = right; 
   //       }
   //       if (minIdx != i) {
   //          int temp = arr.get(i);
   //          arr.set(i,arr.get(minIdx));
   //          arr.set(minIdx, temp);
   //          heapify(minIdx);
   //       }
   //      }
   //      public int remove(){
   //       int data = arr.get(0);
   //       // swap first to last
   //       int temp = arr.get(0);
   //       arr.set(0,arr.get(arr.size()-1) );
   //       arr.set(arr.size()-1, temp);
   //       // remove last node
   //       arr.remove(arr.size()-1);
   //       // fixed heapify
   //       heapify(0);
   //       return data;
   //      }
   //      public boolean isEmpty(){
   //       return arr.size()==0;
   //      }
   //  }
//  static class Student implements Comparable<Student>{
//     String name;
//     int rank ;
//     public Student(String name, int rank){
//         this.name = name;
//         this.rank = rank;
//     }
//     @Override
//     public int compareTo(Student s2){
//         return this.rank - s2.rank;
//     }
//  }

// static class Point implements Comparable<Point>{
//   int x ;
//   int y ;
//   int disSQ;
//   int idx;
//   public Point(int x, int y, int disSQ, int idx){
//    this.x = x;
//    this.y = y;
//    this.disSQ = disSQ;
//    this.idx = idx;
//   }
//   @Override
//   public int compareTo(Point p2){
//    return this.disSQ - p2.disSQ;
//   }
// }
// public static void main(String[] args) {
//    PriorityQueue<Point>pq = new PriorityQueue<>();
//    int k = 2;
//    int arr[][] = {{3,3},{5,-1},{-2,4}};
//    for(int i = 0; i<arr.length; i++){
//       int disSQ = arr[i][0]*arr[i][0]+arr[i][1]*arr[i][1];
//       pq.add(new Point(arr[i][0], arr[i][1], disSQ, i));
//    }
//    // newarest k car
//    for(int i = 0; i<k; i++){
//       System.out.println("C"+pq.remove().idx);
//    }
// }
// }
// public static void main(String[] args) {
//    PriorityQueue<Integer>pq = new PriorityQueue<>();
//    int ropes [] = {4,3,2,6};
//    for(int i=0; i<ropes.length; i++){
//      pq.add(ropes[i]);
//    }   
//    int cost = 0;
//    while (pq.size()>1) {
//       int min = pq.remove();
//       int min2 = pq.remove();
//       cost+=min+min2;
//       pq.add(min+min2);
//    }
//    System.out.println("cost = " +cost );
// }
// }
// static class Row implements Comparable<Row>{
//    int soldiers;
//    int idx ;
//    public Row(int soldiers, int idx){
//       this.soldiers = soldiers;
//       this.idx = idx;

//    }
//    @Override
//    public int compareTo(Row r2){
//       if (this.soldiers == r2.soldiers) {
//          return this.idx - r2.idx;
//       }else{
//          return this.soldiers - r2.soldiers;
//       }
//    }
// }
// public static void main(String arg[]){
//    int arrmy[][] = {{1,0,0,0},
//                     {1,1,1,1},
//                     {1,0,0,0},
//                     {1,0,0,0}};
//    int k = 2;
//    PriorityQueue<Row>pq = new PriorityQueue<>();
//    for(int i=0; i<arrmy.length; i++){
//       int count = 0;
//       for(int j=0; j<arrmy[0].length; j++){
//          count+=arrmy[i][j] == 1?1:0;
//       }
//       pq.add(new Row(count,i));
//    }
//    for(int i=0; i<k; i++){
//       System.out.println("R"+pq.remove().idx);
//    }
// }
// }
static class Pair implements Comparable<Pair>{
   int val;
   int idx;
   public Pair(int val, int idx){
     this.val = val;
     this.idx = idx;
   }
   @Override
   public int compareTo(Pair p2){
      //accending order
      //return this.val - p2.val
      // decending order
      return p2.val - this.val;
   }
}
public static void main(String[] args) {
   int arr[] = {1,3,-1,-3,5,3,6,7};
   int k=3;
   int res [] = new int [arr.length-k+1];
   PriorityQueue<Pair>pq = new PriorityQueue<>();
   // 1st window
   for(int i=0; i<k; i++){
      pq.add(new Pair(arr[i], i));

   }
   res [0] = pq.peek().val;
   for(int i=k; i<arr.length; i++){
    while (pq.size()>0 && pq.peek().idx<=(i-k)) {
      pq.remove();
    }
    pq.add(new Pair(arr[i], i));
    res[i-k+1] = pq.peek().val;
   }
   // print 
   for(int i=0; i<res.length; i++){
      System.out.print(res[i]+" ");
   }
   System.out.println();
}
}