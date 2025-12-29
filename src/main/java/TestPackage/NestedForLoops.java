package TestPackage;

public class NestedForLoops {

    public static void main(String[] args) {
       /* for (int i = 1; i <= 2; i++)
        {
            System.out.println("Value of i is: " + i);//Executed 2 times
            for (int j = 1; j <= 3; j++)
            {
                System.out.println("Value of j is: " + j);//Executed 3*2 =6 times
            }
        }*/

        //Multiple of 1 to  3
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println("\n");
        }

       
        }
    }

