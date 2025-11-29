import java.lang.reflect.Array;
import java.util.*;
public class arrlist {
    // public static int storeWater(ArrayList<Integer>height){
    //     int maxWater = 0;
    //     for(int i=0; i<height.size(); i++){
    //         for(int j=i+1; j<height.size(); j++){
    //             int ht = Math.min(height.get(i), height.get(j)); // i , j = value
    //             int width = j-i;   // index 
    //             int currwater = ht*width;
    //             maxWater = Math.max(maxWater,currwater);
    //         }
    //     }
    //     return maxWater;
    // }
    // 2 pointer approch
    // public static int StoreWater(ArrayList<Integer>height){
    //     int maxWater = 0;
    //     int lp = 0; 
    //     int rp = height.size()-1;
    //     while(lp<rp){
    //         int ht = Math.min(height.get(lp),height.get(rp));
    //         int width = rp - lp;
    //         int currWater = ht*width;
    //         maxWater = Math.max(maxWater,currWater);
    //         // update 
    //         if(height.get(lp)<height.get(rp)){
    //             lp++;
    //         }else{
    //             rp--;
    //         }
    //     }
    //     return maxWater;
    // }
    // ---------> PAIR SUM 1 <--------------
    // public static boolean pairSum1(ArrayList<Integer>list,int target){  //tc = O(n^2)
    //     int n=list.size();
    //     // brute force
    //     for(int i=0; i<n; i++){
    //         for(int j=i+1; j<n; j++){
    //             if(list.get(i)+list.get(j)==target){
    //                 return true;
    //             }
    //         }
    //     }
    //     return false;
    // } // 2 pointer approach
    // public static boolean PairSum1(ArrayList<Integer>list , int target){
    //     int n= list.size();
    //     int lp = 0; int rp = n-1;
    //     while(lp!=rp){
    //         // case 1
    //         if(list.get(lp)+list.get(rp)== target){
    //             return true;
    //         }
    //         // case 2
    //         if(list.get(lp)+list.get(rp)< target){
    //             lp++;
    //         } // case 3
    //         else{
    //             rp--;
    //         }
    //     }
    //     return false;

    // } 
    // ---------------> PAIR SUM 2 - sorted an roated <------------------
    // 2 pointer approach
    // public static boolean pairsum(ArrayList<Integer>list , int target){
    //     int n = list.size();
    //     int poivt = -1;
    //     for(int i=0; i<n; i++){
    //         if(list.get(i)>list.get(i+1)){
    //             poivt = i;
    //             break;
    //         }
    //     }
    //     int lp = poivt+1; // smallest
    //     int rp = poivt;  // largest

    //     while(lp!=rp){
    //         // case 1
    //         if(list.get(lp)+list.get(rp)== target){
    //             return true;
    //         }
    //         // case 2
    //         if(list.get(lp)+list.get(rp)< target){
    //             lp = (lp+1)%n;
    //         }
    //         //case 3
    //         else{
    //             rp = (n+rp-1)%n;
    //         }
    //     }
    //     return false;
    // }
    // ------------>>>> Question ------------>>>
    // --------->>>> monotonic
    public static boolean monotonic(ArrayList<Integer>list){
        boolean incressing  = false;
        boolean decressing = false;
        int n = list.size();
        for(int i  = 0; i<n-1; i++){
            if(list.get(i)<list.get(i+1)){
                incressing = true;
            }
            if(list.get(i)>list.get(i+1)){
                decressing = true;
            }
    }
    if(incressing==true && decressing==true){
        return false;
    }else{
        return true;
    }
}

    public static void main(String[] args) {
        ArrayList<Integer>list = new ArrayList<>();
       list.add(1);
       list.add(2);
       list.add(2);
       list.add(3);
    System.out.println(monotonic(list));
    }
    }
//     public static void teprr(ArrayList<Integer>list,int indx1 , int indx2){
//             int temp = list.get(indx1);
//             list.set(indx1, list.get(indx2));
//             list.set(indx2 , temp);
//     }
//     public static void main(String arg[]){
//        ArrayList<ArrayList<Integer>>mainList = new ArrayList<>();
//        // all List
//        ArrayList<Integer>list1 = new ArrayList<>();
//        ArrayList<Integer>list2 = new ArrayList<>();
//        ArrayList<Integer>list3 = new ArrayList<>();
//        for(int i = 1; i<=5; i++){
//         list1.add(i*1); // 1,2,3,4,5
//         list2.add(i*2); // 2,4,6,8,10
//         list3.add(i*3); // 3,6,9,12,15
//        }
//        mainList.add(list1);
//        mainList.add(list2);
//        mainList.add(list3);
//        System.out.println(mainList);
//        // print in nested loop
//        for(int i=0; i<mainList.size(); i++){
//         ArrayList<Integer>currList = mainList.get(i);
//         for(int j=0; j<currList.size(); j++){
//             System.out.print(currList.get(j)+" ");
//         }
//         System.out.println();
//        }
//     }
// }
    //     ArrayList<Integer>list = new ArrayList<>();
    //    // ------ add 
    //     list.add(1);
    //     list.add(22);
    //     list.add(13);
    //     list.add(4);
    //     list.add(15);
         
    //      Collections.sort(list , Collections.reverseOrder());
    //      System.out.println(list);
        // list.add(5,6);
        // System.out.println(list);
        // int indx1 = 1; int indx2 = 3;
        // teprr(list,indx1,indx2);
        // System.out.println(list);
       
        // int max = Integer.MIN_VALUE;
        // for(int i=0; i<list.size(); i++){
        //     // if(max<list.get(i)){
        //     //     max = list.get(i);
        //     // }
        //     max = Math.max(max,list.get(i));
        // }
        // System.out.println(max);
         //}
        // for(int i =list.size()-1 ; i>=0; i--){
        //     System.out.print(list.get(i)+" ");
        // }
        //    System.out.println();
        // }
          // }
        // System.out.println(list);
        // System.out.println("size = "+list.size());
        // System.out.println();
        // //------- get
        //  int num =  list.get(2);
        //  System.out.println(num);
         //   ------ remove
        // list.remove(3);
        // System.out.println(list);
        // --------- set 
        // list.set(3,10);
        // System.out.print(list);
        // ---------- contain element  ------ return true , false
        // System.out.println(list.contains(1));
        // System.out.println(list.contains(6));

    

