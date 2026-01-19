public class circularqueue {

    static class CircularQueue {
        int SIZE = 5;
        int[] queue = new int[SIZE];
        protected int front = -1;
        protected int rear = -1;

        boolean isFull() {
            return front == (rear + 1) % SIZE;
        }

        boolean isEmpty() {
            return front==-1;
        }

        public void enqueue(int item) {
           if(isFull()) return;
           if(isEmpty()) front=rear=0;
           else{
            rear=(rear+1)%SIZE;
           }
           queue[rear]=item;
        }

        public void dequeue() {
            if(isEmpty()) return;
            if(front==rear) front=rear=-1;
            else front=(front+1)%SIZE;
        }

        public void display() {
            if (isEmpty()) {
                System.out.println("Queue is Empty");
                return;
            }

            int i = front;
            while (true) {
                System.out.print(queue[i] + " ");
                if (i == rear)
                    break;
                i = (i + 1) % SIZE;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.display();   // 10 20 30 40

        q.dequeue();
        q.enqueue(50);
        q.enqueue(60);
        q.display();   // 20 30 40 50 60
    }
}
