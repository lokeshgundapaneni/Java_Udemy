class buffer_builder
{
    public static void main(String args[])
    {
        StringBuffer sb =new StringBuffer("LOKI");    //stringBuffer object
        System.out.println(sb.capacity());     //methods of the string buffer
        System.out.println(sb.length());
        sb.append("  chowdary");
        System.out.println(sb);
        sb.insert(5 ,"  ramanaiah  ");
        System.out.println(sb);
        sb.setLength(20);
    }
}