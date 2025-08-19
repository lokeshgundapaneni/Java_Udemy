class loops
{
    public static void main(String args[])
    {
        int n=100;
        int i=1;

        //while loop
        while(i<1000)
        {
            System.out.println(i);
            i=i*2;
        }


        //Do while loop
        do
        {
            System.out.println(i);
            i=i*2;
        }while(i<1000);
    }
}