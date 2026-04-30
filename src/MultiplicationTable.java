public class MultiplicationTable {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java MultiplicationTable");
            return;
        }
        int n = Integer.parseInt(args[0]);
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.printf("%3d", i * j);
            }
            System.out.println();
        }
    }
}
