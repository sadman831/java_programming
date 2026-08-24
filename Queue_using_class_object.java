class Queue{
    int front=-1,rear=-1;
    int[] arr=new int[10];
    
    void enqueue(int x)
    {
        if(front==0 && rear==9)
        {
            System.out.println("fully reserved/overflow");
            return;
        }
        if(rear==0)
        {
            front=rear;
        }
        arr[++rear]=x;
    }

    void dequeue()
    {
        if(front==-1 && rear==-1)
        {
            System.out.println("intact fully/underflow");
            return;
        }
        front++;
    }

    void display()
    {
        for(int i=front;i<=rear;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}

public class Queue_using_class_object {
    public static void main(String[] args) {
        Queue q1=new Queue();
        q1.enqueue(100);
        q1.enqueue(101);
        q1.enqueue(102);
        q1.enqueue(103);
        q1.enqueue(104);
        q1.enqueue(105);
        System.out.println("after enqueue");
        q1.display();
        q1.dequeue();
        q1.dequeue();
        q1.dequeue();
        System.out.println("after dequeue");
        q1.display();
    }
}
