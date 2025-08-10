package Inheritance;

class Parent {
    void show() {
        System.out.println("This is the parent class.");
    }
}

class Child1 extends Parent {
    void displayChild1() {
        System.out.println("This is Child 1.");
    }
}

class Child2 extends Parent {
    void displayChild2() {
        System.out.println("This is Child 2.");
    }
}

public class Hierarchical {
    public static void main(String[] args) {
        Child1 child1 = new Child1();
        Child2 child2 = new Child2();

        child1.show();
        child1.displayChild1();

        child2.show();
        child2.displayChild2();
    }
}