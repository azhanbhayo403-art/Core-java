public class linkedlist2 {
     public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
     public static Node head;
     //insert as start
     public static void insert_start(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
      }
            newNode.next = head;
            head = newNode;
            return;
    }


     public static void insert_last(int data){
        Node newNode = new Node(data);
        if(head == null){
            insert_start(data);
            return;
        } 
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
            temp.next = newNode;
            newNode.next = null;
            
        }
        public static void insert_after(int data, int item) {
        Node temp = head;

    // Traverse until we find the node with data == item
    while (temp != null) {
        if (temp.data == item) {
            Node newNode = new Node(data);
            newNode.next = temp.next;
            temp.next = newNode;
            return; // Done
        }
             temp = temp.next;
    }}

    public static void delete_first(){
        if(head != null && head.next != null){
        head = head.next; 
        return;
        }
        head = null;
    }
    public static void delete_last(){
        if(head == null){
            return;
        }
        if(head.next == null){
            head = null;
        }
        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        temp.next = null;}

        //delete after
        public static void delete_after(int data , int item){
            Node temp = head;
            while(temp!=null && temp.next !=null){
                if(temp.data == item){
                    temp.next = temp.next.next;
                }
                else{
                    temp = temp.next;
                }
                   
                }
            }

            
        public static void print_nodes(){
            Node temp = head;
                for(int i=1;i<=4;i++){
                  System.out.println(temp.data); 
                    temp = temp.next;
         }
        }
         public static void main(String[] args) {
            insert_start(5);
            insert_start(4);
            insert_start(3);
            print_nodes();
   
}
}