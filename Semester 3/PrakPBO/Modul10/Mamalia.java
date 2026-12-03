interface activityAnimal {
    public void makan();

    public void travel();
	
}

public class Mamalia implements activityAnimal {
    public void makan() {
        IO.println("Mammals Eat");
    }

    public void travel() {
        IO.println("Mammals Travel");
    }

    public int noOfLegs() {
        return 0;
    }

    void main() {
        Mamalia mamalia = new Mamalia();

        mamalia.makan();
        mamalia.travel();
    }
}