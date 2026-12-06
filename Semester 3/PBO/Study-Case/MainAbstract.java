public class MainAbstract {
    void main() {
        Employee e1 = new PermanentEmployee("Budi", "EMP001", 3500000, 5000000);
        Employee e2 = new PermanentEmployee("Sinta", "EMP002", 4000000, 4000000);

        // Employee e3 = new Employee("Rina", "EMP0003", 3000000); //Percobaan 1 latihan 1

        IO.println("=== Employee 1 ===");
        e1.displayInfo();

        IO.println("=== Employee 2 ===");
        e2.displayInfo();
    }
}