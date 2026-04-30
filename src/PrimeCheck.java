public class PrimeCheck {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usage: java PrimeCheck");
            return;
        }

        int n = Integer.parseInt(args[0]);

        if (n < 2) {
            System.out.println(n + " is not prime");
            return;
        }

        int div = 0;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                div = i;
                break;
            }
        }

        if (div == 0) {
            System.out.println(n + " is prime");
        } else {
            System.out.println(n + " is not prime");
            System.out.println("Smallest divisor: " + div);
        }
    }
}