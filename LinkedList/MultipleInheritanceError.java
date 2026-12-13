// First parent class
class Father {
    void show() {
        System.out.println("Father's show()");
    }
}

// Second parent class
class Mother {
    void show() {
        System.out.println("Mother's show()");
    }
}
 class Child extends Father, Mother { 
    void display() {
        System.out.println("Child class");
    }
}
public class MultipleInheritanceError {
    public static void main(String[] args) {
        Child c = new Child();
        c.show(); // Ambiguous
        c.display();
    }
}
