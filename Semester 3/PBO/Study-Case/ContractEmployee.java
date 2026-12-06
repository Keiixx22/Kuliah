class ContractEmployee extends Employee {
    private int overtimeHours;

    public ContractEmployee(String name, String id, double baseSalary, int overtimeHours) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
    }

    public int getOvertimeHours() {return overtimeHours;}

    @Override
    public double calculatePay() {
        return getBaseSalary() + overtimeHours * 50000;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        IO.print("Overtime Hours : " + overtimeHours);
        IO.print("Total Pay : " + calculatePay());
    }
}