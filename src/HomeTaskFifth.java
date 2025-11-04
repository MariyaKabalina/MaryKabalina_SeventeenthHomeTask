import java.util.Scanner;
import java.util.function.Supplier;

public class HomeTaskFifth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Supplier<String> stringReverse = () -> {
           String s = scanner.nextLine();
           StringBuilder rev = new StringBuilder(s).reverse();
           return rev.toString();
        };
        String reversed = stringReverse.get();
        System.out.println(reversed);
        scanner.nextInt();
    }
}
