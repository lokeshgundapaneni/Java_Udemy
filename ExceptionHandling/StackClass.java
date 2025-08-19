package ExceptionHandling;
class StackOverFlow extends Exception
{
    public String toString()
    {
        return "stack is full";
    }
}
class StackUnderFlow extends Exception
{
    public String toString()
    {
        return "stack is empty";
    }
}
class Stack
{
    private int s[];
    private int size;
    private int top=-1;
    public Stack(int sz)
    {
        size=sz;
        s=new int[sz];
    }
    public void push(int x) throws StackOverFlow
    {
        if(top==size-1)
            throw new StackOverFlow();
        top++;
        s[top]=x;
    }
    public int pop() throws StackUnderFlow
    {
        int x=-1;
        if(top==-1)
            throw new StackUnderFlow();
        x=s[top];
        top--;
        return x;
    }

}
public class StackClass {
    public static void main(String[] args) {
        Stack s=new Stack(5);
        try {
            s.push(25);
            s.push(30);
            s.push(25);
            s.push(30);
            s.push(25);
            s.push(30);
        } catch (StackOverFlow e)
        {
            System.out.println(e);
        }
    }
}
