abstract class Shape{

    abstract void area();

    void eat(){
        System.out.println("eat");
    }
}

class Circle extends Shape{

    int radius;

    void setradius(int radius){
        this.radius = radius;
    }
    void area(){
        System.out.println("area calculated");
    }
    void print(){
        System.out.println("Print");
    }

}

public class Abstraction {
    public static void main(String[] args) {
        Shape s1 = new Circle();
        s1.area();

    }
}
