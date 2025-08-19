package Inheritance;
import java.util.*;

class rect
{
    public int length;
    public int breadth;
    rect()
    {
        this(10,20);               //constructor chaining
    }
    rect(int length,int breadth)
    {
        this.length=length;
        this.breadth=breadth;
    }
    rect setLength(int length) {
        this.length = length;
        return this;                   //returns the current instance
    }

    rect setBreadth(int breadth) {
        this.breadth = breadth;
        return this;                     //returns the current instance
    }
    public void display()
    {
        System.out.println(this.length*this.breadth);
    }
}
public class thiskeyword {
    public static void main(String[] args) {
       rect obj1=new rect();
       obj1.display();
       obj1.setLength(50);
       obj1.setBreadth(50);
       obj1.display();

    }
}