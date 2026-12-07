
class Student{
    private String name;
    // getter 
    public String getName(){
        return name;

    }
    // setter;
    public void setName(String newName){
        this.name = newName;
    }
}
public class encapsulationExample{
    public static void main(String[]args){
        Student s1 = new Student();
        s1.setName("Pratima");
        System.out.println(s1.getName());
    }
}