package ObjectOrientedConcepts;

public class Human {

    int height;
    String Name;
    static String country;

}

class HumanObjects
{
    public static void main(String[] args) {
        Human obj1=new Human();
        obj1.Name="Pooja";
        obj1.height=166;
        Human obj2=new Human();
        obj2.Name="Vaibhav";
        obj2=obj1;

        System.out.println(obj1.Name);
        System.out.println(obj2.Name);
        Human.country="India";
        System.out.println(Human.country);

    }
}
