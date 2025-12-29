package TestPackage;

public class Array {

    public static void main(String[] args) {
        int[] student={10,15,20};
        System.out.println(student[1]);

        int[][] studentgroup={{10,15,20},{12,13,25},{20,15,30}};
        //System.out.println(studentgroup[0][0]);

        int[] array=new int[5];
        array[0]=4;
        System.out.println(student.length);
        //Iterating through for loop
        for(int i=0;i< student.length;i++)
        {
            System.out.println(student[i]);
        }
        //for each loop
        for(int mark : student)
        {
            System.out.println(mark);
        }




    }
}
