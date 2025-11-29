import java .util.*;
public class LinkedList {
    public static class Node{
        // parameters
        int data;
        Node next;
        // constructor
        public Node(int data ){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size ;

    // function
    // add first
 
    public void addFirst(int data){
        // step 1- create new Node
        Node newNode = new Node(data);
        size++;
        if(head==null){
             head = tail = newNode;
             return;
        }
    // step 2 - new node.next = head
        newNode.next = head;
    // step 3 - head = newNode
        head = newNode; 
    }
    // add last
    public void addLast(int data){
        Node newNode = new Node(data);
        size++;
        if(head == null){
             head = tail= newNode;
             return;
        }
        tail.next = newNode;
        tail = newNode;
    }
    public  void add(int data , int index){
        if(index == 0){
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
       int  i = 0;
       while(i<index-1){
        temp = temp.next;
        i++;
       }
       newNode.next = temp.next;
       temp.next = newNode;

    }
    // print function
    public  void print(){
        Node temp = head;
        while(temp != null){
         System.out.print(temp.data+"->");
         temp = temp.next;
        }
        System.out.println("null");
    }
    public int removefirst(){
        // spical case
        if(size == 0){
            System.out.println("Linked List was empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;    // size 1-1 = 0
            return val;
        }
        int val = head.data;
        head = head.next;
        size--; 
        return val;
    }
    public int removeLast(){
        if(size == 0){
            System.out.println("ll is empty");
            return Integer.MIN_VALUE;
        }else if(size == 1){
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        Node prev = head;
        for(int i = 0; i<size-2; i++){
            prev = prev.next;
        }
       int val = prev.next.data;
       prev.next = null;
       tail = prev;
       size --;
       return val;
    }
    public int itrSearch(int key){
     int i=0; 
    Node temp = head;
    while(temp !=null){
        if(temp.data==key){
            return i;
        }
        temp = temp.next;
        i++;
    }
    return -1;
    }
    public int helper(Node head , int key){
        // base
        if(head == null){
            return -1;
        }
        if(head.data == key){
            return 0;
        }
        int indx = helper(head.next, key);
        if(indx == -1){
            return -1;
        }
      return indx+1;
    }
    public int recSearch(int key){
     return helper(head, key);
    }
    public void Reverse(){
        Node prev = null;
        Node curr = tail  = head;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }
    
     // -*-*-*-*--*-*-*-*--*-*-*-*{LIKED LIST PART 2}-*--*-*-*-*--*-*-*-*--*-*-
     public static boolean detectCycle(){
        // slow / fast approch -- floyed method
        Node slow = head;
        Node fast = head;
        while (fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return true;
            }
            
        }
        return false;
    }
    public static void removeCycle(){
      Node slow = head;
      Node fast = head;
      boolean cycle = false;
      while (fast!=null && fast.next!=null) {
         slow = slow.next;
         fast = fast.next.next;
         if(slow == fast){
            cycle = true;
            break;
         } 
        }
        if(cycle == false){
            return;
        }
        slow = head;
        Node prev = head;
        while (slow!=fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        prev.next = null;

    }
     // >>>>>>>>>>>>>>>>>>>>  merge sort------------ 
    private Node getmid(Node head){
        Node slow = head;
        Node fast = head.next;
        while (fast!= null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // mid
       }
       private Node merge(Node head1 , Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;
        while (head1 != null && head2 != null) {
            if(head1.data<=head2.data){
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            }else{
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }
        // bacheee hue case ke liye
        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }
        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergedLL.next;
       }
       public  Node mergeSort(Node head){
         // base case
          if(head == null || head.next == null){
            return head;
          }
         // recursion
         // find mid
        Node mid = getmid(head);
         // left half / right half merge
        Node rightHead = mid.next;
        mid.next = null; 
         //left half
         Node newleft = mergeSort(head);

         // right half
        Node newright = mergeSort(rightHead);
         // merge
        return merge(newleft, newright);
       }
    public void zigzag(){
        // find mid
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
             slow = slow.next;
             fast = fast.next.next;
        }
        Node mid = slow;
        // reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr; // head = prev
            curr = next;
        }
        Node left = head;
        Node right = prev;
        Node nextL , nextR;
        // zigzag step
        while (left!=null && right!=null) {
        //steps
        nextL = left.next;
        left.next = right;
        nextR = right.next;
        right.next = nextL;
        // update
        left = nextL;
        right = nextR;
        }   
    }
    // ------------- Questions ------------
    /*public static Node getIntersectionNode(Node head1 , Node head2){
        while (head2 != null) {
            Node temp = head1;
            while (temp != null) {
                if(temp == head2){
                    return head2;
                }
                temp = temp.next;
            }
            head2 = head2.next;
        }
        return null;
    }

    public static void main(String arg[]){
     LinkedList ll = new LinkedList();
     Node head1, head2;
     head1 = new Node(4);
     head2 = new Node(1);

     Node newNode = new Node(5);
     head1.next = newNode;
  
     newNode = new Node(2);
     head2.next = newNode;
     
     newNode = new Node(3);
     head2.next.next = newNode;

     newNode = new Node(6);
     head1.next.next = newNode;
     head2.next.next.next = newNode;

     newNode = new Node(7);
     head1.next.next.next = newNode;

     head1.next.next.next.next = null;

     Node Intersectionpoint = ll.getIntersectionNode(head1, head2);
     if(Intersectionpoint == null){
        System.out.println("there are no Intersection point");
     }else{
        System.out.println("Intersection point = " + Intersectionpoint.data);
     }


    }
}
*/
public static Node deletNode(Node head, int m , int n){
    if(head == null){
       return head;
    }
    Node temp1 = head;
    Node temp2 = head;
    int i=0; int j=0;
    while (i < m) {
        i++;
        temp1 = temp1.next;
    }
        for(i=0; i<m; i++){
           
        }
    } 
}
public static void main(String[] args) {
    
}