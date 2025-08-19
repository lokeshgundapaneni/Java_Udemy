class student
{
    int roll_no;
    String name;
    int age;
}
class array_of_objects
{
    public static void main(String args[])
    {
        student s1= new student();
        s1.name="lokesh";
        s1.roll_no=63;
        s1.age=20;
         
        student s2= new student();
        s2.name="ramanaiah";
        s2.roll_no=64;
        s2.age=40;

        student s3= new student();
        s3.name="nagamani";
        s3.roll_no=65;
        s3.age=35;

        student students[] = new student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;
        //enhanced for loop
        for(student stud : students)
        {
            System.out.println(stud.name + " : " +stud.roll_no + " : " + stud.age);
        }

    }
}