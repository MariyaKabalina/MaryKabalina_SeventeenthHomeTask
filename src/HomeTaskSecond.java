import java.util.Arrays;
import java.util.function.Predicate;

public class HomeTaskSecond {
    public static void main(String[] args) {
        int[] numbers = {-6, 8, 19, 0, -9, -43, 7, 23};
        Predicate<Integer> posNumber = n -> n > 0;
        Arrays.stream(numbers).boxed().filter(posNumber).forEach(System.out :: println);
    }
}
