public class SumNumbers {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java SumNumbers");
            return;
        }
        int n = Integer.parseInt(args[0]);
        int sum = 0;
        int i = 1;
        while (i <= n) {
            sum += i;
            i++;
        }
        System.out.println("Sum = " + sum);
    }
}
