class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class singlyll {
    Node head;
    public void add(int data){
        Node newNode= new Node(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node current=head;
        while(current.next!=null){
            current=current.next;
        }
        current.next=newNode;
    }
    public void print(){
        if(head==null){
            System.out.println("list is empty");
        }
        Node current=head;
        while(current!=null){
            System.out.print( current.data +"->");
            current=current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        singlyll list=new singlyll();
        list.add(1);
        list.add(2);
        list.add(3);
        list.print();
    }
    
}
