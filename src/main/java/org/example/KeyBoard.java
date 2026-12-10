package org.example;
import java.util.Scanner;
public class KeyBoard {
	public static int[] getKeyboard(Scanner scanner) {

		System.out.println("Enter the size of an array: "); // выводим в консоль
		int size = scanner.nextInt(); // объявляем и инициализируем переменную size значением из консоли

		int[] array = new int[size];

		System.out.println("Enter array values: ");
		for (int i = 0; i < array.length; i++) {
			array[i] = scanner.nextInt();
		}
		return array;
	}
}