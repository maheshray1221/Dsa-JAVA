public class Doublell{
   public class Node{
    int data ;
    Node next;
    Node prev;
    // constructor
    public  Node(int data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }

   }
   public static Node head;
   public static Node tail;
   public static int size;
   /// addFirst  <---------
    public void addFirst(int data){
   // step1. create a Node
   Node newNode = new Node(data);
   size++;
   if(head==null){
    head = tail = newNode;
    return;
   }
   // step2. NewNode.next = head
   newNode.next = head;
   // step3. head.prev = newNode
    head.prev = newNode;
   // step4. head = newNode
   head = newNode;
  }
   // addLast  <-----------
  public void addLast(int data){
    Node newNode = new Node(data);
    size++;
     if(head == null ){
        head = tail = newNode;
        return;
     }
   
    tail.next = newNode;
    newNode.prev = tail;
    newNode.next = null;
    tail = newNode;
  }
   // remove First<--------
  public int removeFirst (){
    if(head==null){
       System.out.println("ll is empty");
       return Integer.MIN_VALUE;
    }
    if(size == 1){
        int val = head.data;
        head = tail =null;
        size--;
        return val;
    }
    int  val = head.data;
    head = head.next;
    head.prev = null;
    size--;
    return val;
  }
   // remove Last <--------
  public int removeLast(){
    if(head==null){
        System.out.println("ll is empty");
        return Integer.MIN_VALUE;
     }
     if(size == 1){
        int val = head.data;
        head = tail = null;
        size--;
        return val;
     }
     int val = tail.data;
     tail = tail.prev ;
     tail.next = null;

     size--;
     return val;
  }
  // addMiddle


// Reverse
public void reverse(){
    Node curr = head;
    Node prev = null;
    Node next ;
    while (curr != null) {
        next = curr.next;
        curr.next = prev;
        curr.prev = next;
        prev = curr;
        curr = next;
    }
    head = prev ;
}
   // print 
   public void print(){
    Node temp = head;
    while (temp != null) {
        System.out.print(temp.data+"<->");
         temp = temp.next;
    }
    System.out.println("null");
   }

   public static void main(String[] args) {
    Doublell Dll = new Doublell();
    Dll.addFirst(5);
    Dll.addFirst(4);
    Dll.addFirst(3);
    Dll.addFirst(2);
    Dll.addFirst(1);
    Dll.print();
   Dll.reverse();
   Dll.print();
   }
}