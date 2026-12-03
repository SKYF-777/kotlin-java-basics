package lesson02.task2;
import java.util.Scanner;

public class task2 {
	public static void main() {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Введите баллы: ");
		int score = scanner.nextInt();

		if (score >= 90 && score <= 100) {
			System.out.println("Оценка A");
		} else if (score >= 75) {
			System.out.println("Оценка B");
		} else if (score >= 50) {
			System.out.println("Оценка C");
		} else if (score >= 30) {
			System.out.println("Оценка D");
		} else if (score >= 0) {
			System.out.println("Оценка F");
		} else {
			System.out.println("Некорректное количество баллов");
		}

		scanner.close();
	}
}