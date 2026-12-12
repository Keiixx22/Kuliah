public class Outer_Demo {
    int num;
    private class InnerDemo {
        private void print() {
            IO.println("Ini merupakan method inner class");
        }
    }
    void displayInner() {
        InnerDemo inner = new InnerDemo();
        inner.print();
    }
}