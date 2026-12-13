package DEQUE;
// Interface A
interface A {
    void showA();
}

// Interface B
interface B {
    void showB();
}

// Class C implements both A and B
class C implements A, B {
    public void showA() {
        System.out.println("This is method from Interface A");
    }

    public void showB() {
        System.out.println("This is method from Interface B");
    }
    
    public static void main(String[] args) {
        C obj = new C();
        obj.showA();
        obj.showB();
    }
}
