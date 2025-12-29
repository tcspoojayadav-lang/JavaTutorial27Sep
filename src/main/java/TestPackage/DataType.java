package TestPackage;

public class DataType {

    public static void main(String[] args) {
        short b=375;
        byte b1=(byte)b;
        //System.out.println(b1);

        int k=0xb7;//
       System.out.println(k);
// '+' operator will behave like addition until string is not available,once string is available it gets changed into append operator
     //   System.out.println("" + '\u092A' + '\u0942'+ '\u091C'+ '\u093E');


        int number=54;
        int sum=0;
        sum=sum+ (number%10);//5
        number=number/10;//3
       System.out.println(sum+number);
    }
}
