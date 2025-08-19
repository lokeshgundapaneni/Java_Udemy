import java.util.*;
class RegularExpressions
{
    public static void main(String args[])
    {
        String str1="a";
        String str2="a1";
        String str3="l";
        String str4="a4";
        String str5="b";
        System.out.println(str1.matches("."));             //takes any type of characters
        System.out.println(str2.matches("[abc][123]"));    //takes the input as abc and 123
        System.out.println(str3.matches("[^abc]"));        //takes expect abc
        System.out.println(str4.matches("[a-z0-9]"));     //take a-z or 0-9
        System.out.println(str4.matches("[a-z][0-9]"));   //takes a-z and 0-9 
        System.out.println(str5.matches("a|b"));        //only a or b


        //meta characters
        String s1="2";
        System.out.println(s1.matches("\\d"));
        String s2="a";
        System.out.println(s2.matches("\\D"));
        String s3=" ";
        System.out.println(s3.matches("\\s"));
        String s4="2";
        System.out.println(s4.matches("\\S"));
        String s5="2";
        System.out.println(s5.matches("\\W"));
        System.out.println(s5.matches("\\w"));


        //using quantifiers
        String S1="abcdefghijklmno";
        System.out.println(S1.matches("[a-z]*"));
        String S2="a";
        System.out.println(s2.matches("[a-z]+"));
        String S3="1235";
        System.out.println(S3.matches("[1-9]{3,5}"));
        String mail="akkati1@gmail.com";
        System.out.println(mail.matches("\\w*@gmail.*"));



        //student challenge
        String gmail="programmer.@gmail.com";
        int i=gmail.indexOf("@");
        String username=gmail.substring(0,i-1);
        String domainName=gmail.substring(i+1,gmail.length());
        System.out.println("username :"+username);
        System.out.println("domainName :"+domainName);

        System.out.println(domainName.startsWith("gmail"));



        //finfd the given number is a binary or not
        String bool="0100101";
        System.out.println(bool.matches("[01]*"));
        //find the given number is a hexadecimal or not
        String hexa="25EB5D";
        System.out.println(hexa.matches("[0-9A-f]*"));
        //find the given string is in a date format or not
        String date="01/03/2008";
        System.out.println(date.matches("[0-3][0-9]/[01][1-9]/[0-9]{4}"));

        //remove the special characters from the string
        String sp="vM#J$K@B%K@K^L$";
        System.out.println(sp.replaceAll("[\\W]",""));

        //remove all the unwanted extra spaces
        String s="lokesh   gundapaneni   is   a   good  boy";
        s=s.replaceAll("[\\s]+"," ");
        String words[]=s.split("\\s");
        System.out.println(words.length);

    }
}