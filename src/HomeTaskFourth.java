import java.util.function.Consumer;

public class HomeTaskFourth {
    public static void main(String[] args) {
        double excCourse = 0.29;
        Consumer<String> convertToDollars = s -> {
            String[] part = s.trim().split(" ");

            double valueOfBYN = Double.parseDouble(part[0]);
            double valueOfDollars = valueOfBYN * excCourse;
            System.out.println("Сумма в долларах: " + valueOfDollars + " " + "$");
        };
        String sum = "250 BYN";
        convertToDollars.accept(sum);
    }
}
