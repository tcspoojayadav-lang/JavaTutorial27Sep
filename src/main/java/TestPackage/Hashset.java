package TestPackage;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class Hashset {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       HashSet<Integer> hs=new HashSet<> ();
        int i=0;
        while(i<=5)
        {
            System.out.println("Enter number");
            int a= sc.nextInt();
            hs.add(a);
            System.out.println(hs);
            i++;
        }
        System.out.println(hs);


         LinkedHashSet<Integer> lhs=new LinkedHashSet<> ();
        int j=0;
        while(j<=5)
        {
            System.out.println("Enter number");
            int a= sc.nextInt();
            lhs.add(a);
            System.out.println(lhs);
            j++;
        }
        System.out.println(lhs);


    }
}
