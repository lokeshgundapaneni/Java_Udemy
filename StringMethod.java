class StringMethod
{
    public static void main(String args[])
    {
        String a="  lokesh  ";
        System.out.println(a.length());
        System.out.println(a.toLowerCase());
        System.out.println(a.toUpperCase());
        System.out.println(a.trim());
        System.out.println(a.substring(5));
        System.out.println(a.substring(5,6));
        System.out.println(a.replace("k","c"));
        System.out.println(a.startsWith(" "));
        System.out.println(a.endsWith(" "));
        System.out.println(a.charAt(5));
        System.out.println(a.indexOf("ke"));
        System.out.println(a.indexOf("k",6));       //starts the searching from the given index
        System.out.println(a.indexOf("a"));         //if the given string or character is not found then returns -1
        System.out.println(a.lastIndexOf(" "));       //searching starts from the last
        String str1="java";
        String str2="JAVA";
        String str3="python";
        String str4="python";
        String str5=new String("python");
        System.out.println(str3.equals(str4));
        System.out.println(str1.equals(str2));                  //compares if equal it return "true"  if noequal then it return "false"
        System.out.println(str1.equalsIgnoreCase(str2));        //ignores the uppercase and the lowercase and compares
        System.out.println(str2.compareTo(str3));              //strings are compared lexographically
        System.out.println(str1.compareTo(str2));
        System.out.println(str3==str4);                   //==  :it compares the addresses of the object
        System.out.println(str3.equals(str4));           //equals:it checks the content
        System.out.println(str3==str5);             //it creates a new object in the heap so,both the addresses are not same 

        String str6="munna bhai";
        String str7="munna kaii";
        System.out.println(str6.compareTo(str7));    //it will returns the ascii value difference
    }
}