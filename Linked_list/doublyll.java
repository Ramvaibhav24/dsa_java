class Node{
    int data;
    Node next;
    Node prev;
    Node(int data){
        this.data=data;
        this.next=null;
        this.prev=null;
    }
}
public class doublyll {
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
        newNode.prev=current;
    }
    public void print(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node current= head;
        while(current!=null){
            System.out.print(current.data+"<->");
            current=current.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args) {
        doublyll list = new doublyll();
        list.add(2);
        list.add(4);
        list.add(7);
        list.print();
    }
}
