import java.util.*;
class switchCase
{
    public static void main(String args[])
    {
        System.out.println("enter the day");
        Scanner sc=new Scanner(System.in);
        int day=sc.nextInt();
        switch(day)
        {
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("sunday");
                break;
        }
        //display type of website
       Scanner scan=new Scanner(System.in);
       System.out.println("Enter the domain:");
       String domain = scan.nextLine();
       String extend = domain.substring(domain.lastIndexOf(".") + 1);
switch (extend)
{
    case "com":
        System.out.println("Commercial website");
        break;
    case "org":
        System.out.println("Organizational website");
        break;
    case "net":
        System.out.println("Network website");
        break;
    case "gov":
        System.out.println("Government website");
        break;
    default:
        System.out.println("Unknown website type");
        break;
}





    //make a menu driven program for arthematic operations
    System.out.println("enter the two numbers :");
    Scanner t=new Scanner(System.in);
    int a=t.nextInt();
    int b=t.nextInt();
    System.out.println("enter the operation that should be perfromed:");
    Scanner Sc=new Scanner(System.in);
    String operation=Sc.nextLine();
    switch(operation)
    {
        case "add":
            System.out.println("result is :"+(a+b));
            break;
        case "sub":
            System.out.println("result is :"+ (a-b));
            break;
        case "multi":
            System.out.println("result is :" + (a*b));
            break;
        case "div":
            System.out.println("result is :"+ (a/b));
            break;
        default:
            System.out.println("enter the valid operation");
            break;
    }



    }
}