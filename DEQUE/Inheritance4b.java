package DEQUE;

class Animal { void eat() {
    System.out.println("This animal eats food.");
    }
    }
    class Dog extends Animal { void bark() {
    System.out.println("The dog barks.");
    }
    }
    public class Inheritance4b {
    public static void main(String[] args) { Dog d = new Dog();
    d.eat();
    d.bark();
    }
    }
    
