class logical_o
{
    public static void main(String args[])
    {
        int p=105;
        int q=205;
        int x=54;
        int y=73;
        boolean result=p<q && x<y;  //logical and //only true when both are true
        System.out.println(result);
        boolean a=p>q || y>x;//logical or //true if there exist atleast one true as input
        System.out.println(a);
        System.out.println(!a);
    }
}