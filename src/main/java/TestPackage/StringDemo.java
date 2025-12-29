package TestPackage;
import  java.lang.String;


public class StringDemo {
    public static void main(String[] args) {
       String s1=new String("Pooja");
       String s2="Pooja";
       String s4="Pooja";
       String s3=new String("Pooja");
       System.out.println(s1==s2);//False
        System.out.println(s2==s3);//False
        System.out.println(s1==s3);//False
        System.out.println(s2==s4);//True
        System.out.println(s1.equals(s2));//True




    }

}
