package TestPackage;

public class ForLoop {

    public static void main(String[] args) {

        //Print numbers from 1 to 10
        for (int i = 1; i <=10; i++) {
            System.out.println(i);
        }

        //Print even values from 0 to 10
        for(int i=0;i<=10;i=i+2)
        {
            System.out.println(i);
        }
        //sum of numbers from 1 to 5
        int sum=0;
        for(int i=1;i<=5;i++)
        {
         sum=sum+i;
        }
        System.out.println(sum);

        // prints a countdown from 5 to 1
        for(int i=5;i>=1;i--)
        {
            System.out.println(i);
        }

    }
}
