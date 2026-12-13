package DEQUE;

class Vehicle { void start() {
    System.out.println("Vehicle starts.");
    }
    }
    class Car extends Vehicle { void drive() {
    System.out.println("Car is driving.");
    }
    }
    class SportsCar extends Car { void speed() {
    System.out.println("Sports car is very fast.");
    }
    }
    public class Inheritance4b {
    public static void main(String[] args) { SportsCar sc = new SportsCar(); sc.start();
    sc.drive();
    sc.speed();
    }
    }
    