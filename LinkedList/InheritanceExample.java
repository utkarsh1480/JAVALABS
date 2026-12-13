// Parent Class
class Human {
       String name;
      int age;
       void speak() {
             System.out.println(name + " says hello!");
    }
             void showAge() {
        System.out.println("Age: " + age);
    }
}
             class Student extends Human {
          String college;

    void study() {
               System.out.println(name + " " + college);
    }
}
class Employee extends Human {
    String company;

     void work() {
          System.out.println(name + "  " + company);
    }
}

// Main Class to test
public class InheritanceExample {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Utkarsh";
        s1.age = 21;
        s1.college = "ABES Engineering College";
        s1.speak();
        s1.showAge();
        s1.study();

        System.out.println();

        Employee e1 = new Employee();
        e1.name = "ABES";
        e1.age = 30;
        e1.company = "HypWeb";
        e1.speak();
        e1.showAge();
        e1.work();
    }
}
  