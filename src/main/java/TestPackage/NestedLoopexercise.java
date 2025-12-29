package TestPackage;

public class NestedLoopexercise {

    public static void main(String[] args) {
        //1. Print half pyramid
       /* int row=5;
        for(int i=1;i<=row;++i)
        {
            for(int j=1;j<=i;++j)
            {
                System.out.print("*");
            }
            System.out.println();
        }*/
        //2. Print inverted half pyramid
        /*for(int i=5;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

         */
        int rows=5;
        for (int i = 1; i <= rows; i++)
        {

            // Inner loop to print leading spaces
            // The number of spaces decreases with each row
           for (int j = 1; j <= rows - i; j++) {
                System.out.print(" ");
            }

            // Inner loop to print stars
            // The number of stars increases with each row (2*i - 1)
            for (int k = 1; k <= (2 * i-1 ); k++)
            {
                System.out.print("*");
            }

            // Move to the next line after completing a row
            System.out.println();
        }
    }
}
