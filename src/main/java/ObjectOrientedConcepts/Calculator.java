package ObjectOrientedConcepts;

import TestPackage.MethodDemo;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Calculator
{
    //Method is like Service
    //input(parameters)->action->Output(return type)
    //Method overloading- Same method name with different parameters type and count- is an example of compile time polymorphism

    int add(int a,int b)
    {
        int c;
        c=a+b;
        return c;
    }
    double add(double a,double b)
    {
        double c;
        c=a+b;
        return c;
    }


    static int sub(int x,int y)
    {
        int z;
        z=x-y;
        return z;
    }
}

class CalculatorDemo {
    public static void main(String[] args) {
        int r = Calculator.sub(15, 10);
        System.out.println(r);

        Calculator obj = new Calculator();
        int result = obj.add(15, 10);
        System.out.println(result);


//https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html\
       // File f =new File("C:\\Users\\Lenovo Ideapad\\IdeaProjects\\JavaTutorial27Sep\\Pooja");
       // f.mkdir();
        Date now=new Date();
        System.out.println(now);

        SimpleDateFormat d=new SimpleDateFormat("dd-MMMM-yyyy");
        String datetoday=d.format(now);
        System.out.println(datetoday);
        File f =new File("C:\\Users\\Lenovo Ideapad\\IdeaProjects\\JavaTutorial27Sep\\Pooja\\" +datetoday);
        f.mkdir();


    }
}