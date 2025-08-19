package OOPS;

class stu
{
    private String SubId;
    private String name;
    private int maxMarks;
    private int MarksObtain;
    public stu(String SubId,String name,int maxMarks,int MarksObtain)
    {
        this.SubId=SubId;
        this.name=name;
        this.maxMarks=maxMarks;
        this.MarksObtain=MarksObtain;
    }
    public stu(String SubId,String name,int maxMarks)
    {
        this.SubId=SubId;
        this.name=name;
        this.maxMarks=maxMarks;
    }
    public stu(String SubId,String name)
    {
        this.SubId=SubId;
        this.name=name;
    }
    public stu(String name)
    {
        this.name=name;
    }

    //getting the information
    public String getSubId()
    {
        return SubId;
    }
    public String getname()
    {
        return name;
    }
    public int  getmaxMarks()
    {
        return maxMarks;
    }
    public int getMarksObtain()
    {
        return MarksObtain;
    }

    //setting the information
    public void SetmaxMarks(int maxMarks )
    {
        this.maxMarks=maxMarks;
    }
    public void setMarksObtain(int MarksObtain)
    {
        this.MarksObtain=MarksObtain;
    }
    public String toString()
    {
        return"\n SubjectID: "+getSubId()+"\n Name "+getname()+"\n MarksObtained "+getMarksObtain();
    }


}
public class student {
    public static void main(String[] args) {
        stu s[] = new stu[3];
        s[0] = new stu("A101", "Biology", 100, 85);
        s[1] = new stu("A102", "Chemistry", 100, 90);
        s[2] = new stu("A103", "Physics", 100, 88);
        for (stu student : s) {
            System.out.println(student);
        }
    }

}
