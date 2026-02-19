public class Bank {
    String bankName = "SBI";

    static class InterestCalculator {
        static double calculate(double p, double r, double t) {
            return (p * r * t) / 100;
        }
    }

    public static void main(String[] args) {
        double si = Bank.InterestCalculator.calculate(1000, 5, 2);
        System.out.println(si);
    }
}
