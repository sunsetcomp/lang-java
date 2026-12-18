import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class SunsetCli {
    static final String VERSION = "1.0.0";
    static final String NAME = "lang-java";

    static List<Long> fib(int n) {
        int count = Math.max(0, Math.min(n, 50));
        List<Long> out = new ArrayList<>(count);
        long a = 0;
        long b = 1;
        for (int i = 0; i < count; i++) {
            out.add(a);
            long next = a + b;
            a = b;
            b = next;
        }
        return out;
    }

    static List<Integer> primes(int rawLimit) {
        int limit = Math.max(2, Math.min(rawLimit, 200));
        boolean[] sieve = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) sieve[i] = true;
        for (int p = 2; p * p <= limit; p++) {
            if (!sieve[p]) continue;
            for (int m = p * p; m <= limit; m += p) sieve[m] = false;
        }
        List<Integer> out = new ArrayList<>();
        for (int i = 2; i <= limit; i++) {
            if (sieve[i]) out.add(i);
        }
        return out;
    }

    static int parseIntOr(String value, int fallback) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    static String join(List<?> values, String separator) {
        StringJoiner joiner = new StringJoiner(separator);
        for (Object value : values) joiner.add(String.valueOf(value));
        return joiner.toString();
    }

    static String usage() {
        return String.join("\n",
            "Sunset Polyglot - Java CLI v" + VERSION,
            "Usage: java SunsetCli.java <command> [arg]",
            "Commands:",
            "  hello [name]    Greet someone",
            "  fib [n]         First n Fibonacci numbers (default 10)",
            "  primes [limit]  Primes up to limit (default 30)",
            "  version         Show CLI version");
    }

    public static void main(String[] args) {
        String cmd = args.length > 0 ? args[0] : "help";
        String arg = args.length > 1 ? args[1] : "";

        switch (cmd) {
            case "hello" -> System.out.println("Hello, " + (arg.isEmpty() ? "world" : arg) + "! Welcome to Java x Sunset Polyglot.");
            case "fib" -> System.out.println(join(fib(parseIntOr(arg, 10)), " "));
            case "primes" -> System.out.println(join(primes(parseIntOr(arg, 30)), " "));
            case "version" -> System.out.println(NAME + " v" + VERSION + " - sunsetcomp");
            default -> System.out.println(usage());
        }
    }
}
