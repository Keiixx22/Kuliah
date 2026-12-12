public class OuterDemoMain {
    void main() {
        OuterDemo2 outer = new OuterDemo2();

        OuterDemo2.Inner_Demo inner = outer.new Inner_Demo();

        IO.println(inner.getNum());
    }
}