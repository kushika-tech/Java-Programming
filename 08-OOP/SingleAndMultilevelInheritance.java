class Animal { void eat() { System.out.println("Eating..."); } }
class Mammal extends Animal { void walk() { System.out.println("Walking..."); } }
public class SingleAndMultilevelInheritance extends Mammal {
    void bark() { System.out.println("Barking..."); }
    public static void main(String[] args) {
        SingleAndMultilevelInheritance dog = new SingleAndMultilevelInheritance();
        dog.eat(); dog.walk(); dog.bark();
    }
}
