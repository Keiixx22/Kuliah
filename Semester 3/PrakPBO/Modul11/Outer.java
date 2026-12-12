public class Outer {
    static class NestedDemo {
        void myMethod() {
            IO.println("Ini adalah method" + "Static nested class");
        }
    }
    void main() {
        Outer.NestedDemo nested = new Outer.NestedDemo();
        nested.myMethod();
    }
}