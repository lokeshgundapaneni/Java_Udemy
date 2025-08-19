class calculator
{
    public int add(int n1,int n2)  //method creation  //taking the values from the main method 
    {
        int r=n1+n2;    //doing some operations 
        return r;        //and returning the values
    }
}
class demo     //main class
{
    public static void main(String args[])
    {
        int num1=50;
        int num2=70;
        calculator calci=new calculator();    //object creation
        int result=calci.add(num1,num2);      //calling the method using the reference string[sending the values]
        System.out.println(result);           //printing the result
    }
}