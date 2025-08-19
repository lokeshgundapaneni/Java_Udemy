class arthematic_o
{
    public static void main(String args[])
    {
        //arthematic operations
        int a=24;
        int b=13;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);
        System.out.println("\n");
        //assignment operator
        a+=1;
        System.out.println(a);
        a-=2;
        System.out.println(a);
        a*=3;
        System.out.println(a);
        a/=2;
        System.out.println(a);
        a%=3;
        System.out.println(a);

        System.out.println("\n");

        //increments
        int num=3;
        num++;//increment
        System.out.println(num);
        int result=++num ;  //pre increment
        System.out.println(result);
        int p=num++ ;  //post increment
        System.out.println(p);

        num--; //decrement
        System.out.println(num);
        int q=--num;  //pre decrement
        System.out.println(q);
        int k=num--; //post decrement
        System.out.println(k);
    }
}