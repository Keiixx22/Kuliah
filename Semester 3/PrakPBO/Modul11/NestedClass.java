static class NestedClass {
    String nama = "Pandu";
    String nim = "L200250025";

    public void printNama() {
        IO.println(nama + " : " + nim);
    }

    static class StaticNestedClass {
        static String jurusan = "informatika";
        void aksesPrintNama() {
            var outer = new NestedClass();
            outer.printNama();
        }
    }

    class InnerClass {
        void aksesJurusan() {
            IO.println("Jurusan : " + StaticNestedClass.jurusan);
        }
    }
}
void main() {
    var staticNested = new NestedClass.StaticNestedClass();
    staticNested.aksesPrintNama();

    var outer = new NestedClass();
    var inner = outer.new InnerClass();
    inner.aksesJurusan();
}