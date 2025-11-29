import java.util.*;


public class Hashing {
  //  public static boolean isAnagram(String s , String t){
  //   if (s.length() != t.length()) {
  //     return false;
  //   }
  //   HashMap<Character,Integer>map = new HashMap<>();
  //   for(int i=0; i<s.length(); i++){
  //     char ch = s.charAt(i);
  //     map.put(ch,map.getOrDefault(ch, 0) +1);
  //   }
  //   for(int i=0; i<t.length(); i++){
  //     char ch = t.charAt(i);
  //     if (map.get(ch) != null) {
  //       if (map.get(ch)==1) {
  //         map.remove(ch);
  //       }else{
  //         map.put(ch, map.get(ch) - 1);
  //       }
  //     }else{
  //       return false;
  //     }
  //   }
  //   return map.isEmpty();
   //}
 //public static void main(String arg[]){
  // Question - count Distinct element
  // int arr[] = {4,3,2,5,6,7,3,4,2,1};
  // HashSet<Integer>set = new HashSet<>();
  // for(int i=0; i<arr.length; i++){
  //    set.add(arr[i]);
  // }
  // System.out.println("total unique element = "+set.size());

  //**** Question - Union & Intersection of 2 array
//   int arr1[] = {7,3,9};
//   int arr2[] = {6,3,9,2,9,4};
//   HashSet<Integer>set = new HashSet<>();
//   // Union 
//   for(int i=0; i<arr1.length; i++){
//     set.add(arr1[i]);
//   }
//   for(int i=0; i<arr2.length; i++){
//     set.add(arr2[i]);
//   }
  
//   System.out.println("Total Union element = "+set.size());

// for (Integer s : set) {
//     System.out.print(s+" ");
//   }
//   System.out.println();

// // Intersection
// set.clear();
// for(int i=0; i<arr1.length; i++){
//   set.add(arr1[i]);
// }
// int Count = 0;
// for(int i=0; i<arr2.length; i++){
//   if (set.contains(arr2[i])) {
//     Count++;
//     System.out.print(arr2[i]+" ");
   
//     set.remove(arr2[i]);
//   }
   
// }
// System.out.println("Intersection total element = "+Count);

  // HashSet<String>cityes = new HashSet<>();
  // cityes.add("Mumbai");
  // cityes.add("Goa");
  // cityes.add("Dehli");
  // cityes.add("Jammu&Kashmir");
  // System.out.println(cityes);
  // LinkedHashSet<String>c = new LinkedHashSet<>();
  // c.add("Mumbai");
  // c.add("Goa");
  // c.add("Goa");
  // c.add("Dehli");
  // c.add("Jammu&Kashmir");
  // System.out.println(c);
  // TreeSet<String>city = new TreeSet<>();
  // city.add("Mumbai");
  // city.add("Goa");
  // city.add("Goa");
  // city.add("Dehli");
  // city.add("Jammu&Kashmir");
  // System.out.println(city);
  // // Iterator Approach
  // Iterator i = cityes.iterator();
  // while(i.hasNext()){
  //  System.out.println(i.next());
  // }
  // Ehanced for loop
  // for (String cityName : cityes) {
  //   System.out.println(cityName);
  // }
//   HashSet<Integer>hs = new HashSet<>();
//   hs.add(2);
//   hs.add(3);
//   hs.add(4);
//   hs.add(2);
//   System.out.println(hs);
//    hs.remove(3);
  
//  if(hs.contains(3)) {
//     System.out.println("yes - 3");
//   }
//   if (hs.contains(1)) {
//     System.out.println("yes - 1");
//   }
//    System.out.println(hs);
  // String s = "race";
  // String t = "cre";
  // System.out.println(isAnagram(s, t));
//     HashMap<String,Integer>map = new HashMap<>();
//     // add function
//     map.put("India",100);
//     map.put("china",120);
//     map.put("bhutan",30);
//     map.put("germany", 50);
//     map.put("UAE", 20);
//     // itreative
//     System.out.println(map.hashCode());

//         Set<String>keys = map.keySet();
//         for (String k : keys) {
//          System.out.println(k+"="+map.get(k));
//         }
//     System.out.println(map);
//    // get function
//     System.out.println(map.get("India"));
//     System.out.println(map.get("japan"));
//     // containsKey function
//     System.out.println(map.containsKey("India"));
//     System.out.println(map.containsKey("dehli"));
//     //remove function
//     System.out.println(map.remove("India"));
//     System.out.println(map);
//  LinkedHashMap<String, Integer>lhm = new LinkedHashMap<>();
//  lhm.put("India", 100);
//  lhm.put("pak", 150);
//  lhm.put("aus", 40);
//  System.out.println(lhm);
// TreeMap<String, Integer>tm = new TreeMap<>();
//  tm.put("India", 100);
//  tm.put("Pak", 150);
//  tm.put("Aus", 40);
//  System.out.println(tm);
// HashMap<Integer,Integer>map = new HashMap<>();
// int arr[] = {1,3,2,5,1,3,1,5,1};
//   for(int i=0; i<arr.length; i++){
//     if(map.containsKey(arr[i])){
//        map.put(arr[i], map.get(arr[i])+1);
//     }else{
//         map.put(arr[i],1);
//     }
//   }
//   Set<Integer>key = map. keySet();
//   for (Integer k : key) {
//     if (map.get(k) > arr.length/3) {
//         System.out.println(k);
//     }
//   }
// --------------------- FIND ITINERARY FROM TICKETS ---------------------------

// public static String getStart(HashMap<String,String>tickets){
// HashMap<String,String>revMap = new HashMap<>();

// for (String key : tickets.keySet()) {
//   revMap.put(tickets.get(key), key);
// }
// // find start
// for (String key : tickets.keySet()) {
//   if(!revMap.containsKey(key)){
//     return key;
//   }
// }
// return null;  // for error
// }
// public static void main(String arg[]){
//  HashMap<String,String >tickets = new HashMap<>();
//  tickets.put("Chennai","Bangaluru");
//  tickets.put("Mumbai","Dehli");
//  tickets.put("Goa","Chennai");
//  tickets.put("Dehli","Goa");
//  String start = getStart(tickets);
//  System.out.print(start);
//  for (String key : tickets.keySet()) {
//   System.out.print("->"+tickets.get(start));
//   start = tickets.get(start);
//  }
//  System.out.println();
// }   
// ===============>       Largest Subarray with 0 sum   <====================
// public static void main(String args[]){
//   int arr[] = {15,-2,2,-8,1,7,10,23};
//   HashMap<Integer,Integer>map = new HashMap<>();
//   int sum = 0;
//   int len = 0;
//   for(int j=0; j<arr.length; j++){
//     sum+=arr[j];
//     if (map.containsKey(sum)) {
//       len = Math.max(len, j-map.get(sum));//(length,j-i)
//     }else{
//       map.put(sum, j);
//     }
//   }
//   System.out.println("Largest Subarray with 0 sum => "+len);
// } 
// ============>     Find Subarray Sum equal to k    <=====================

public static void main(String[] args) {
  int arr[] = {10,2,-2,-20,10};
  int k = -10;
  HashMap<Integer,Integer>map = new HashMap<>();
  int sum = 0;
  int ans = 0;
  map.put(0,1 );
  for(int j=0; j<arr.length; j++){
    sum += arr[j]; // sum [j]
    if (map.containsKey(sum-k)) {
      ans += map.get(sum-k);
    }
    map.put(sum,map.getOrDefault(sum, 0)+1);
  }
  System.out.println(ans);
}
}
