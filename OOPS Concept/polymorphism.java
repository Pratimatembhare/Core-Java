// class calculator{
//     int add (int a, int b){
//         return a+b;
//     }
//     double add(double a, double b){
//         return a +b;
//     }
//     public static  void main(String[]args){
//         calculator calc = new calculator();
//         System.out.println(calc.add(5, 3) );
//         System.out.println(calc.add(2.5, 3.7) );
//     }
// }

class animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class dog extends animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
public class polymorphism{
    public static void main(String[]args){
        animal obj = new dog();
        obj.sound();
    }
}
