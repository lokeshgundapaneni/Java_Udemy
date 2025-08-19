class printing
{
    public static void main (String args[])
    {
        int a=10;
        int b=20;
        float c=12.5625232255f;
        String s="loki";
        System.out.printf("%07.3f\n",c);
        System.out.printf("%1$d  %2$d  %3$f  \n", a, b, c);
        System.out.printf("%-20s",s);
    }
}