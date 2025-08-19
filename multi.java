class multi
{
    public static void main(String args[])
    {
        int array[][] =new int[3][3];
        array[0][0]=21;
        array[0][1]=22;
        array[0][2]=23;
        array[1][0]=24;
        array[1][1]=25;
        array[1][2]=26;
        array[2][0]=27; 
        array[2][1]=27;
        array[2][2]=27;
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(array[i][j]+" ");
            }
            System.out.println(" ");
        }
    }
}