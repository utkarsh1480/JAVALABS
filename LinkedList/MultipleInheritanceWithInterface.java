interface Father {
    void show();
}

interface Mother {
    void display();
}

class Child implements Father, Mother {

    public void show() {
        System.out.println("Child's version of show()");
    }

   public void display() {
        System.out.println("This is the Child class");
    }
}
public class MultipleInheritanceWithInterface {
    public static void main(String[] args) {
        Child c = new Child();
        c.show();       
        c.display(); 
    }
}
