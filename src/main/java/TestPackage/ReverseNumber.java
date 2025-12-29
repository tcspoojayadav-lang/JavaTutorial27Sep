package TestPackage;

import java.sql.SQLOutput;

public class ReverseNumber {

    public static void main(String[] args) {

        //For 2 digit number
        int num=34;
        int rev=0;
        rev=rev*10+(num%10);
        num=num/10;
        rev=rev*10 +(num%10);
        System.out.println(rev);



        //For more than 2 digit

        int number=34567;
        int reverse=0;
        while(number!=0)
        {
            int digit=number%10;
            reverse=reverse*10+digit;
            number=number/10;

        }
        System.out.println(reverse);

        int a=10;
        int b=a++ + a++ + ++a +a++ + ++a;// 10+11+13+13+15=62
        System.out.println(b);



    }
}
