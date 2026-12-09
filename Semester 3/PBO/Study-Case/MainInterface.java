public class MainInterface {
    void main() {
        Payable budi  = new PermanentEmployee("Budi", "EMP001", 3500000, 500000);
        Payable citra = new ContractEmployee("Citra", "EMP002", 3000000, 10);
        Payable andi  = new Freelancer("Andi", 150000, 20);

        IO.println(String.format("Gaji Budi  : %.2f", budi.calculatePay()));
        IO.println(String.format("Gaji Citra : %.2f", citra.calculatePay()));
        IO.println(String.format("Gaji Andi  : %.2f", andi.calculatePay()));

        Payable[] daftarBayar = {budi, citra, andi};
        double total = 0;
        for (Payable p : daftarBayar) {
            total += p.calculatePay();
        }
        IO.println(String.format("Total gaji : %.2f", total));
    }
}