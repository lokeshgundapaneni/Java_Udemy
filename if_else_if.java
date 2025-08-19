//greatest of three numbers 
class if_else_if
{
    public static void main(String args[])
    {
        int x=7525;
        int y=60000;
        int z=200;
        if(x>y && x>z)   //if x is greater the below block will be executed
            System.out.printf("%d is greater",x);
        else if(y>z)    //if y is greater then below block will be executed
            System.out.printf("%d is greater",y);
        else            //if z is greater then below block will be executed 
            System.out.printf("%d is greater",z);
        
    }
}