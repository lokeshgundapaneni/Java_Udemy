import java.io.*;
class abc
{
    //declaring the instance variables
    public int num;
    public String name;
    public int abc()
    {   //default constructor
        //initializing the instance variables
        this.num=63;
        return num;
    }
    //main method
    public static void main(String args[])
    {
        //object creation
        abc naam =new abc();
        naam.abc();
        int a=naam.num;
        System.out.println("my num is:"+a);
    }

}