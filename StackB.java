import java.util.*;
 public class StackB {
    // ------------>>>>>>>>  S T A C K   ~   P A R T - 2    <<<<<----------------
    public static boolean isValid(String str){
    Stack<Character>s = new Stack<>();
    for(int i  = 0 ; i<str.length(); i++){
        char ch = str.charAt(i);
        //opning
        if((ch == '(') || (ch == '{') || (ch == '[')){
            s.push(ch);
        }else{   //closing
           if(s.isEmpty()){
            return false;
           }
           if((s.peek() == '(') && (ch == ')') ||
            (s.peek() == '{') && (ch == '}') ||
            (s.peek() == '[') && (ch == ']') ){
                s.pop();
            }else{
                return false;
            }
        }
        
    }
    if(s.isEmpty()){
            return true;

        }else{
            return false;
        }
    }
    
    public static boolean isDuplicate(String str){
        Stack <Character> s = new Stack<>();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            // closing 
            if(ch == ')'){
                int count = 0; 
                while (s.peek() != '(') {
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true; // duplicate
                }else{
                    s.pop(); // opning pair
                }
            }else{
                s.push(ch);
            }
        }
        return false;
    }
    public static void histogram(int arr[]){
     int maxArea = 0;
     int nsl [] = new int [arr.length];
     int nsr [] = new int [arr.length];
     
     // next smaller right - nsr
     Stack<Integer> s = new Stack<>();
     for(int i=arr.length-1; i>=0; i--){
        while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
            s.pop();
        }
        if (s.isEmpty()) {
            nsr[i] = arr.length;
        }else{
            nsr[i] = s.peek();
        }
        s.push(i);
     }

     // next smaller left - nsl
      s = new Stack<>();
     for(int i=0; i<arr.length; i++){
        while (!s.isEmpty() && arr[s.peek()] >= arr[i]) {
            s.pop();
        }
        if (s.isEmpty()) {
            nsl[i] = -1;
        }else{
            nsl[i] = s.peek();
        }
        s.push(i);
     }

     // area = height * width-(nsr-nsl-1)
     for(int i = 0; i<arr.length; i++){
         int height = arr[i];
         int width = nsr[i]-nsl[i]-1;
         int currarea = height * width;
         maxArea = Math.max(currarea, maxArea);
     }
    System.out.println("max area of a histogram => " + maxArea);
    }
    // ------------->>  QUESTIONS   <<------------- 
    
    public static void main(String[] args) {
        
    }
}
//     static class Node{
//         char data ;
//         Node next;
//         Node(char data){
//             this.data = data;
//             this.next = null;
//         }
//     }  
//     public static boolean isPalindrom(Node head){
//        Stack<Character> s = new Stack<>();
//         Node temp = head;
//        boolean ispalin = true;
//        while (temp != null) {
//           s.push(temp.data);
//           temp = temp.next;
//        }
//        while (head != null) {
//           int top = s.pop();
//           if(head.data == top){
//             ispalin = true;
//           }else{
//             ispalin = false;
//             break;
//           }
//            head = head.next;
//        }
//        return ispalin;
//     }

//     public static void main(String[] args) {
//     Node newNode = new Node('A');
//      Node newNode2 = new Node ('B');
//      Node newNode3 = new Node('C');
//      Node newNode4 = new Node ('B');
//     Node newNode5 = new Node('A');
//      newNode.next = newNode2;
//      newNode2.next = newNode3;
//      newNode3.next = newNode4;
//      newNode4.next = newNode5;
//      System.out.println(isPalindrom(newNode));
//     }
// }
//     public static void pushAtBottom(Stack<Integer>s , int data){
//     // base case
//     if(s.isEmpty()){
//         s.push(data);
//         return;
//     }
//     // recursion
//      int top = s.pop();
//      pushAtBottom(s, data);
//      s.push(top);
//     }
//     public static String reverseString(String str){
//         Stack<Character> s = new Stack <>();
//          int idx = 0;
//         while (idx<str.length()) {
//             s.push(str.charAt(idx));
//             idx++;
//         }
//         StringBuilder result = new StringBuilder("");
//         while(!s.isEmpty()){
//             char curr = s.pop();
//             result.append(curr);
//         }
//         return result.toString();
//     }
//     public static void pushatBottom(Stack<Integer>s , int data){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushatBottom(s, data);
//         s.push(top);
//     }
//     public static void reversStack(Stack<Integer>s){
//         if(s.isEmpty()){
//             return;

//         }
//         int top = s.pop(); // go up 
//         reversStack(s);
//         pushatBottom(s, top); // go down
//     } 
//     public static void printStack(Stack<Integer>s){
//          while (!s.isEmpty()) {
//           System.out.println(s.pop());
//        }
//     }
  
//     public static void stockSpan(int stock[], int span[]){
//         Stack<Integer>s = new Stack<>();
//         span[0] = 1;  // 0 day
//         s.push(0);
//         // day 1 se
//         for(int i = 1; i<stock.length; i++){
//             int currPrice = stock[i];
//             while(!s.isEmpty() && currPrice>stock[s.peek()]){
//                 s.pop();
//             }
//             // Compresion
//             if(s.isEmpty()){
//                 span[i] = i+1;
//             }else{
//                 int prevHiggh = s.peek();
//                 span[i] = i-prevHiggh;
//             }
//             s.push(i);
//         }
//     }


//     public static void main(String arg[]){
//        int arr[] = {7, 2, 9, 5, 4};
//        Stack<Integer>s = new Stack<>();
//        int nextGreater [] = new int [arr.length];
//        for(int i = arr.length-1; i>=0; i--){
//         // 1 while
//         while (!s.isEmpty() && arr[s.peek()]<=arr[i]) {
//             s.pop();
//         }
//         // if-else
//         if(s.isEmpty()){
//             nextGreater [i] = -1;

//         }else{

//             nextGreater [i] = arr[s.peek()];
//         }
//         // 3 push
//         s.push(i);
//        }
//        for(int i = 0; i<arr.length; i++){
//         System.out.print(nextGreater[i]+" ");
//        }
//        System.out.println();
//     }
// }
