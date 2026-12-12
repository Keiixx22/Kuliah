static class NestedClass {
    String nama = "Pandu";
    String nim = "L200250025";

    public void printNama() {
        IO.println(nama + " : " + nim);
    }

    static class StaticNestedClass {
        static String jurusan = "informatika";

        void aksesPrintNama() {
            NestedClass outer = new NestedClass();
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
    NestedClass.StaticNestedClass staticNested = new NestedClass.StaticNestedClass();
    staticNested.aksesPrintNama();

    NestedClass outer = new NestedClass();
    NestedClass.InnerClass inner = outer.new InnerClass();
    inner.aksesJurusan();
}