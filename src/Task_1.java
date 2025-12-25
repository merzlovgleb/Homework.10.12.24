import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите начальную сумму вклада: ");
        double initialAmount = scanner.nextDouble();


        System.out.print("Введите конечную сумму вклада: ");
        double finalAmount = scanner.nextDouble();


        double annualInterestRate = 0.05;


        if (initialAmount <= 0 || finalAmount <= initialAmount) {
            System.out.println("Ошибка: начальная сумма должна быть положительной, а конечная сумма должна быть больше начальной.");
            return;
        }


        int years = 0;
        double currentAmount = initialAmount;

        while (currentAmount < finalAmount) {
            currentAmount += currentAmount * annualInterestRate;
            years++;
        }


        System.out.println("Количество лет, необходимое для достижения конечной суммы: " + years);
    }
}