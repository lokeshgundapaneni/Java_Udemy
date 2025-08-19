//method overloading 
class calculator
{
    public int add(int n1,int n2)
    {
        return n1*n2;
    }
    public int add(int n1,int n2,int n3)   //method overloading -it has same method name but different parameters
    {
        return n1*n2*n3;
    }
    public double add(int n1,double n2)
    {
        return n1*n2;
    }
}
class demo
{
    public static void main(String args[])
    {
        calculator calc=new calculator();
        double result=calc.add(31,10.0);
        System.out.println(result);
    }
}