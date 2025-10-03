package TestPackage;

public class SwapTwoNumbers {

    public static void main(String[] args) {

        // Swapping of 2 numbers without using 3rd variable
        int x=15;
        int y=20;
        x=x+y;// x=35
        y=x-y; //y=15
        x=x-y; //x=20

        System.out.println("The value of x after swapping is: " +x+ "\n" + "The value of y after swapping is: " +y);

       // Swapping of 2 numbers using 3rd variable

        int a=50;
        int b= 20;
        int c;
        c=a; //c=50
        a=b; //a=20
        b=c; //b=50

        System.out.println("The value of a after swapping is " +a+ "\n" + "The value of b after swapping is " +b);





    }
}
