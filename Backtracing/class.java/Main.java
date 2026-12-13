// Person.java  
class Person {  
    // Private instance variables  
    private String name;  
    private int age;  
    private String country;  

    // Constructor to initialize the Person object  
    public Person(String name, int age, String country) {  
        this.name = name;  
        this.age = age;  
        this.country = country;  
    }  

    // Getter for name  
    public String getName() {  
        return name;  
    }  

    // Setter for name  
    public void setName(String name) {  
        this.name = name;  
    }  

    // Getter for age  
    public int getAge() {  
        return age;  
    }  

    // Setter for age  
    public void setAge(int age) {  
        if (age >= 0) { // Validating age  
            this.age = age;  
        }  
    }  

    // Getter for country  
    public String getCountry() {  
        return country;  
    }  

    // Setter for country  
    public void setCountry(String country) {  
        this.country = country;  
    }  
}  

// Main class to test the Person class  
public class Main {  
    public static void main(String[] args) {  
        // Create a Person instance  
        Person person = new Person("Alice", 30, "USA");  

        // Display initial values  
        System.out.println("Name: " + person.getName());  
        System.out.println("Age: " + person.getAge());  
        System.out.println("Country: " + person.getCountry());  

        // Modify the instance variables using setters  
        person.setName("Bob");  
        person.setAge(35);  
        person.setCountry("Canada");  

        // Display modified values  
        System.out.println("\nUpdated Information:");  
        System.out.println("Name: " + person.getName());  
        System.out.println("Age: " + person.getAge());  
        System.out.println("Country: " + person.getCountry());  
    }  
}  