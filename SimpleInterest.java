public class SimpleInterest {
    public void calculateInterest() {
        int P = 1000; // Principal
        int T = 2;    // Time
        int R = 5;    // Rate
        double SI = (P * T * R) / 100.0;
        System.out.println("Simple Interest: " + SI);
    }

    public static void main(String[] args) {
        SimpleInterest obj = new SimpleInterest();
        obj.calculateInterest();
    }
}
