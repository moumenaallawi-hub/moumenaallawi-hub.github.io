public class App {
    static void display(int n) {
        System.out.println(n + (n % 2 == 0 ? " is even number" : " is odd number"));
    }

    public static void main(String[] args) {
        var n = 7;
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {
                // keep default
            }
        }
        display(n);
    }
}