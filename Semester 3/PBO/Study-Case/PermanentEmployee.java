class PermanentEmployee extends Employee implements Taxable{
    private double allowance;

    public PermanentEmployee(String name, String id, double baseSalary, double allowance) {
        super(name, id, baseSalary);
        this.allowance = allowance;
    }

    public double getAllowance() {return allowance;}

    @Override
    public double calculatePay() { //Diambil dari Payable lewat employee
        return getBaseSalary() + allowance;
    }

    @Override
    public double calculateTax() { //Diambil dari Implement Taxable
        return calculatePay() * TAX_RATE; //Implement dari Interface Taxable
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        IO.println("\nAllowance : " + allowance);
        IO.println("Total Pay : " + calculatePay());
    }
}