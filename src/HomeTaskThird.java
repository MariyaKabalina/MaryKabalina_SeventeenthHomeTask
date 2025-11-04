import java.util.function.Function;

public class HomeTaskThird {
    public static void main(String[] args) {
        double excCourse = 0.29;
        Function<String, Double> convertToDollars = s -> {
            String[] part = s.trim().split(" ");

            double valueOfBIN = Double.parseDouble(part[0]);
            return valueOfBIN * excCourse;
        };
        String sum = "25 BYN";
        Double sumOfDollars = convertToDollars.apply(sum);
        System.out.println(sumOfDollars);
    }
}
