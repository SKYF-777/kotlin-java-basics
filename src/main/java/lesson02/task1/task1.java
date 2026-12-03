package lesson02.task1;

import java.util.Scanner;

public class task1 {
	public static void main() {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Длина: ");
		double length = scanner.nextDouble();

		System.out.print("Ширина: ");
		double width = scanner.nextDouble();

		if (length < 0 || width < 0) {
			System.out.println("Ошибка!Отрицательное значение.");
		} else {
			double perimeter = 2 * (length + width);
			double area = length * width;

			System.out.println("Периметр прямоугольника = " + perimeter);
			System.out.println("Площадь прямоугольника = " + area);
		}
		scanner.close();
	}
}