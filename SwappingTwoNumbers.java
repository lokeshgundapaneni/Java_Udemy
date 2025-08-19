
public class SwappingTwoNumbers {
    static int a =10;
    static int b=20;
    public static void swap(SwappingTwoNumbers obj,int num1,int num2){
        obj.a=num2;
        obj.b=num1;
    }
    public static void main(String[] args) {
        SwappingTwoNumbers obj = new SwappingTwoNumbers();
        System.out.println(a+" "+b);
        swap(obj,a,b);
        System.out.println(a+" "+b);
    }
}
