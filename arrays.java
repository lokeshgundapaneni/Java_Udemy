class arrays
{
    public static void main(String args[])
    {
    int nums[]={1,2,3,4,5};     //intialization of the arrays
    System.out.println(nums[0]);   //printing the arrays
    int num1[]=new int[5];
    num1[0]=50;      //initializingthe arrays dynamically
    num1[1]=60;
    num1[2]=70;
    num1[3]=80;
    num1[4]=60;
    for(int i=0;i<=4;i++)
    {
        System.out.println(num1[i]);
    }
    }
}