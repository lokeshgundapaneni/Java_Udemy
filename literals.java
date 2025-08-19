class literals
{
    public static void main(String args[])
    {
        //****INTEGRAL LITERALS****//
        //decimal literals
        int x=101;
        System.out.println("decimal literal is:"+x);
        //octal literals
        int y=0136;  //strts with 0 and numbers b/w(0-7)
        System.out.println("octal literals is:"+y);
        //hexa-decimal literals 
        int a =0x127abc;  //starts with 0x or 0X,numbers b/w(0-9) and alphabets(a-f)
        System.out.println("hexa-decimal literal is :"+a);
        //binary literals 
        int b=0b0101; //strts with 0b or 0B and 0's or 1's
        System.out.println("binary literal is:"+b);
        //****FLOATING POINT LITERALS****//
        //decimal literals
        double d=123.789; //allow the digits from 0-9
        System.out.println("floatin decimal is :"+d);
        //****CHAR LITERALS****//
        //single quote literals
        char ch='a';
        System.out.println("single quoted is:"+ch);
        //unicode representation
        char p='\u0061'; //char literals in Unicode representation
        System.out.println("unicode representation is:"+p);
        //escape sequence
        char q='\n'; //escape character is specified as the char
        System.out.println("escape chracter is:"+q);
        //**** STRING LITERALS****//
        String name="LOKI";  //sequence of characters within a double quote is string literal
        System.out.println("string literal is :"+name);
        //**** BOOLEAN LITERALS****//
        boolean boo=true;    //it accepts only true and false values
        System.out.println("boolean value is:"+boo);

    }
}