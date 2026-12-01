public class createObject {
    String name = "Pratima";
    int age = 20;
    void study(){
        System.out.println("Student is studing");

    }
    public static void main(String[]args){
        createObject s1 = new createObject();
        System.out.println(s1.name);
        System.out.println(s1.age);
        s1.study();

    }
}
