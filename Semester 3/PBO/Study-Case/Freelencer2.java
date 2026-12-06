class Freelancer implements Payable, Taxable {      // G
    private double rate;                            // E
    private int hours;

    public Freelancer(double rate, int hours) {     // C
        this.rate = rate;
        this.hours = hours;
    }

    @Override                                       // H
    public double calculatePay() {
        return rate * hours;
    }

    @Override                                       // F
    public double getTaxRate() {
        return 0.025;
    }

    @Override                                       // A
    public double calculateTax() {
        return calculatePay() * getTaxRate();
    }
}                                                   // D