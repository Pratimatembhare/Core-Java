public class multipleObject {
    String name;
    int age;
    public static void  main(String[]args){
        multipleObject s1 = new multipleObject();
        s1.name = "Pratima";
        s1.age = 20;

        s1.name = "Pratima";
        s1.age = 20;


        multipleObject s2 = new multipleObject();


        s2.name = "Rahul";
        s2.age = 21;

        System.out.println(s1.name);
        System.out.println(s2.name);
    }
}
