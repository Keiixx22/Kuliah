interface Payable {
    double calculatePay();
}

interface Taxable {
    double TAX_RATE = 0.05;
    double getTaxRate(); //Latihan 4 nomor 5
    double calculateTax();
}

abstract class Employee implements Payable {
    private String name, id;
    private double baseSalary;

    public Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public String getName() {return name;}
    public String getId() {return id;}
    public double getBaseSalary() {return baseSalary;}

    public void displayInfo() {
        IO.println("ID : " + id);
        IO.println("Name : " + name);
        IO.print("Base : " + baseSalary);
    }

    // public abstract double calculatePay(); //Sudah tidak diperlukan, menjadi kewajiban subclass untuk meneruskan Payable
}

