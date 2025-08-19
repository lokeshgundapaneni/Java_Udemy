class ternary_o
{
    public static void main(String args[])
    {
        int a= 5;
        int b= 02;
        int c= 38; 
        int result= (a>b)?((a>c)?(a):(c)) : ((b>c)?(b):(c));   //ternary operator
        System.out.printf("%d is the greatest number",result);
    }
}