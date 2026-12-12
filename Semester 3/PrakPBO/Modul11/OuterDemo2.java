public class OuterDemo2 {
    private int num = 175;
    public class Inner_Demo {
        public int getNum() {
            IO.println("Ini adalah nilai dari varriable private outerDemo");
            return num;
        }
    }
}