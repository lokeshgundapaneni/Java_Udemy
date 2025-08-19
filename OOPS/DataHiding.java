package OOPS;

import javax.management.modelmbean.InvalidTargetObjectTypeException;
import java.util.Scanner;

class Data
{
    private int length;
    private int breadth;

    int Getlength()
    {
        return length;
    }
    void Setlength(int l)
    {
        length=l;
    }
    int Getbreadth()
    {
        return breadth;
    }
    void Setbreadth(int b)
    {
        breadth=b;
    }
    String display()
    {
        return "length is : "+length+" breadth is : "+breadth;
    }

}
public class DataHiding {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of length : ");
        int l= sc.nextInt();
        System.out.println("enter the valur of the breadth : ");
        int b=sc.nextInt();
        Data obj=new Data();
        obj.Getlength();
        obj.Setlength(l);
        obj.Getbreadth();
        obj.Setbreadth(b);
        System.out.println(obj.display());
    }
}
