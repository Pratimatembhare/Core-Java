abstract class Animal{
    abstract void makeSound();
    void sleep(){
        System.out.println("Sleeping...");
    }
}
class dog extends Animal{
    @Override
    void makeSound(){
        System.out.println("Dog barks");
    }
}

public class abstraction {
    public static void main(String[]args){
        Animal a = new dog();
        a.makeSound();
        a.sleep();
    }
}

// interface example 
// interface Vehicle{
//     void start();

// }
// class Car implements Vehicle{
//     public void start(){
//         System.out.println("car start with key");
//     }
// }
// public class abstraction2{
//     public static void main(String[]args){
//         Vehicle v = new Car();
//         v.start();
//     }
// }