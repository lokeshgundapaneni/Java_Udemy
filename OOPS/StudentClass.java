package OOPS;

import java.util.Scanner;
class Student
{
    public int roll;
    public String name;
    public String course;
    public int m1,m2,m3;
    public int total()
    {
        return m1+m2+m3;
    }
    public float average()
    {
        return (float)total()/3;
    }
    public char grade()
    {
        if(average()>90)
            return 'a';
        else
            return 'b';
    }
    public String details()
    {
        return "rollno :"+roll+"\n"+"Name"+name+"\n"+"course"+course+"\n";
    }
}
public class StudentClass {
    public static void main(String[] args) {
        Student obj=new Student();
        obj.m1=90;
        obj.m2=80;
        obj.m3=70;
        obj.roll=63;
        obj.name="lokesh";
        obj.course="csd";
        System.out.println("total is : "+obj.total()+" average is :"+obj.average()+" grade is : "+obj.grade());
    }
}
