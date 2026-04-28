public class linkedlist {
    public static class Node{
        int data;
        Node next;

    Node(int data ){
        this.data = data;
    }
    }
    public static void main(String[] args) {
    
  
    Node a = new Node(1);
    Node b = new Node(5);
    Node c = new Node(3);
    Node d = new Node(4);
    Node e = new Node(2);

    a.next = b;   // a -> b  c  d  e
    b.next = c;   // a -> b ->  c  d  e
    c.next = d;   // a -> b -> c -> d  e
    d.next = e;   // a -> b -> c -> d -> e

    Node temp = a;

    for(int i=1;i<=4;i++){
        System.out.println(temp.data); 
        temp = temp.next;
         }
        
        
    }
    
}
