class Stacks{
    int top=-1;
    int[] arr=new int[4];
    void push(int x)
    {
        if(top==4)
        {
            System.out.println("stacks overflow");
            return;
        }
        else arr[++top]=x;
    }
    
    void pop()
    {
        if(top==-1)
        {
            System.out.println("Stack underflow");
            return;
        }
        else top--;
    }

    void display()
    {
        for(int i=0;i<=top;i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println("");
    }
}

public class Stack_using_classobject {
    public static void main(String[] args) {
        Stacks stack=new Stacks();
        stack.push(40);
        stack.push(34);
        stack.display();
        stack.push(45);
        stack.push(90);
        stack.display();
        stack.pop();
        stack.pop();
        stack.pop();
        System.out.println("after pop");
       stack.display(); 
    }
}
