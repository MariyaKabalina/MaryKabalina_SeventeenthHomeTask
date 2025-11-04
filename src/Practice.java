import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {
        //1
        Scanner scanner = new Scanner(System.in);
        String inputDate = scanner.nextLine();
        LocalDate nameOfDay = LocalDate.parse(inputDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        System.out.println(nameOfDay.getDayOfWeek());

        //2
        LocalDate nextTuesday = LocalDate.of(2025, Month.NOVEMBER, 11);
        System.out.println(nextTuesday);

        //3

    }
}
