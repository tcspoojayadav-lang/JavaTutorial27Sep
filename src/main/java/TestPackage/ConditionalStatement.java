package TestPackage;

import java.util.Scanner;

public class ConditionalStatement {

    /*Condition- if age
    1)<18-Sanwich
    2)18-30- Paratha
    3)31-45-Poha
    4)>45-Fruits
     */
    public static void main(String[] args) {
        // int age=60;
        Scanner ageValue=new Scanner(System.in);
        System.out.println("Enter age");
        int age = ageValue.nextInt();
        System.out.println("Provided age is :" +age);

        if(age<18){
            System.out.println("Distribute Sandwich");
        }else if(age>=18 && age<30)
        {
            System.out.println(" Distribute Paratha");
        }else if(age>=30 && age<45)
        {
            System.out.println(" Distribute Poha");
        }else if(age>=45)
        {
            System.out.println(" Distribute Fruits");
        }
    }


}
