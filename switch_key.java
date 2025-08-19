class switch_key       //should follow the identifiers rules
{
    public static void main(String args[])
    {
        int day=5;
        switch(day)
        {
            case 1:
                System.out.println("monday");
                break;                //to stop the execution we use the break statement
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
            default:            //if any case did't executed then default will be executed
                System.out.println("enter the valid number");
            
        }
    }
}