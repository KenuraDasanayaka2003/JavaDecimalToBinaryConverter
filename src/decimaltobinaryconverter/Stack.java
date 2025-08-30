package decimaltobinaryconverter;

public class Stack 
{
    private int[] stackArray; //array to hold the stack element
    private int top;          //index of the top element
    private int size;         //size of the stack array
    
    //constructor to create the empty stack array 
    public Stack(int s)
    {
        this.size=s;
        this.stackArray=new int[size];
        this.top=-1; //empty stack
    }
    
    //insert value as the last element of the stack
    public void push(int value)
    {
        if(isFull())
        {
            System.out.println("Stack is overflow. Cannot push "+value);
        }
        else
        {
            stackArray[++top] = value;
        }
    }
    
    //remove the last element of the stack array
    public int pop()
    {
        if(isEmpty())
        {
            return -1;
        }
        return stackArray[top--];
        
    }
    
    //check whether the stack is full
    public boolean isFull()
    {
        return top == size-1;
    }
    
    //check whether the stack is empty
    public boolean isEmpty()
    {
        return top == -1;
    }
}
