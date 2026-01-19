public class customstack {
    public class Stack{
        private int arr[];
        private int top;
        private int capacity;
        Stack(int size){
            this.arr=new int[size];
            this.capacity=size;
            this.top=-1;
        }
        public void push(int x){
        if(top==capacity-1){
            System.out.println("Stack Overflow");
            return;
        }
        arr[++top]=x;
        System.out.println("Pushed"+x);
        }
        public int pop(){
            if(top==-1){
                System.out.println("Stack underflow");
                return -1;
            }
            System.out.println("Popped:"+arr[top]);
            return arr[top--];
        }

    }
        public static void main(String[] args) {
        customstack cs=new customstack();
        Stack stack=cs.new Stack(5);
        stack.push(1);
        stack.push(2);
        stack.pop();
    }
    
}
