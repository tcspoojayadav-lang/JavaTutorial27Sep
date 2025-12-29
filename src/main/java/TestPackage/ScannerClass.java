package TestPackage;

import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter 2 digit number");
        int number=input.nextInt();
        int digit=number%10;
        int num=number/10;

        System.out.println(digit+num);

    }


}
