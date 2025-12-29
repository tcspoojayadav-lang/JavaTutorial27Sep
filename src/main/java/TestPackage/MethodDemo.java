package TestPackage;

public class MethodDemo {

    int add(int a,int b)
    {
        int c=a+b;
        return c;
    }

   static int sub(int a,int b)
    {
        int c=a-b;
        return c;
    }
}
class CalculatorDemo
{
    public static void main(String[] args) {
        int r=MethodDemo.sub(15,10);
        System.out.println(r);

        MethodDemo obj=new MethodDemo();
        int result=obj.add(15,10);
        System.out.println(result);

    }

}