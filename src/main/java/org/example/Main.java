package org.example;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите номер года: ");
        try {
            int year = scanner.nextInt();
            if (year < 1) {
                System.out.println("Ошибка: год не может быть отрицательным.");
                return;
            }
            System.out.println("\nКАЛЕНДАРЬ НА " + year + " ГОД");
            for (int month = 1; month <= 12; month++) {
                printMonthCalendar(year, month);
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Ошибка: введите корректный номер года.");
        } finally {
            scanner.close();
        }
    }
    private static void printMonthCalendar(int year, int month) {

        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate firstDay = yearMonth.atDay(1);
        int daysInMonth = yearMonth.lengthOfMonth();

        String monthName = firstDay.getMonth().getDisplayName(TextStyle.FULL, new Locale("ru"));
        System.out.println(monthName.toUpperCase());
        System.out.println("Пн Вт Ср Чт Пт Сб Вс");

        DayOfWeek firstDayOfWeek = firstDay.getDayOfWeek();
        int firstDayValue = firstDayOfWeek.getValue();
        for (int i = 1; i < firstDayValue; i++) {
            System.out.print("   ");
        }
        for (int day = 1; day <= daysInMonth; day++) {
            System.out.printf("%2d ", day);
            if ((firstDayValue + day - 1) % 7 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}