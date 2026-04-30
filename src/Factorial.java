public class Factorial {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Factorial N");
            return;
        }
        int n = Integer.parseInt(args[0]);
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        System.out.println(n + "! = " + fact);
    }
}
