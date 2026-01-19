import java.util.Scanner;
// Other imports go here
// Do NOT change the class name
class Node
{
  int data;
  Node next;
  Node(int d)
  {
    data=d;
  }
}


public class testpad11{
    public static void main(String[] args)
  {
    int t,n,m;
    Scanner s = new Scanner(System.in);
    t=Integer.parseInt(s.nextLine().trim());
    while(t>0)
    {
      Node head = null;
      n=Integer.parseInt(s.nextLine().trim());
      while(n>0)
      {
        m=Integer.parseInt(s.nextLine().trim());
        head = insertEnd(head, m);
        n--;
      }
      head = shiftSmallLarge(head);
      forwardPrint(head);
      System.out.print("\n");
      t--;
    }
  }
}
