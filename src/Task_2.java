import java.util.Scanner;

public class Task_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Введите начальную сумму вклада: ");
        double initialAmount = scanner.nextDouble();


        System.out.print("Введите количество лет: ");
        int years = scanner.nextInt();


        double annualInterestRate = 0.05;


        if (initialAmount <= 0 || years <= 0) {
            System.out.println("Ошибка: начальная сумма и количество лет должны быть положительными.");
            return;
        }


        double finalAmount = initialAmount;
        for (int i = 0; i < years; i++) {
            finalAmount += finalAmount * annualInterestRate;
        }


        System.out.println("Конечная сумма вклада через " + years + " лет: " + finalAmount);
    }
}



