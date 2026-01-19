class CNode{
    int data;
    CNode next;
    CNode(int data){
        this.data=data;
        this.next=null;
    }
}
public class circularll {
    CNode head;
    public void add(int data){
        CNode newCNode=new CNode(data);
        if(head==null){
            head=newCNode;
            newCNode.next=head;
            return;
        }
        CNode current=head;
        while(current.next!=head){
            current=current.next;
        }
        current.next=newCNode;
        newCNode.next=head;
    }
    public void print(){
        CNode current=head;
        do{
            System.out.print(current.data+"--");
            current=current.next;
        }while(current!=head);
        System.out.println("repeated");
    }
    public static void main(String[] args) {
        circularll list=new circularll();
        list.add(1000);
        list.add(2);
        list.add(4);
        list.add(7);
        list.print();
    }
    
}
