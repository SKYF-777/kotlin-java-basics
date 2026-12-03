package lesson02.task3;
import java.util.Scanner;

public class task3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Введите число n: ");
		int n = scanner.nextInt();

		for (int i = 1; i <= 10; i++) {
			System.out.println(n + " * " + i + " = " + (n * i));
		}

		scanner.close();
	}
}
