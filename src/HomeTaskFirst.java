import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class HomeTaskFirst {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите дату своего рождения в формате: гггг-мм-дд");
        String inputDate = scanner.nextLine();
        LocalDate dayOfBirth = LocalDate.parse(inputDate, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        LocalDate hundredYears = dayOfBirth.plusYears(100);
        System.out.println("Вам исполнится 100 лет: " + hundredYears);
    }
}
