package org.example;

import java.util.Scanner;

//public class HomeWork {
//	public static void main() {
//		Scanner scanner = new Scanner(System.in);
//
//		System.out.print("Длина: ");
//		double length = scanner.nextDouble();
//
//		System.out.print("Ширина: ");
//		double width = scanner.nextDouble();
//
//		if (length < 0 || width < 0) {
//			System.out.println("Ошибка!Отрицательное значение.");
//		} else {
//			double perimeter = 2 * (length + width);
//			double area = length * width;
//
//			System.out.println("Периметр прямоугольника = " + perimeter);
//			System.out.println("Площадь прямоугольника = " + area);
//		}
//		scanner.close();
//	}
//}

//public class HomeWork {
//	public static void main() {
//		Scanner scanner = new Scanner(System.in);
//
//		System.out.print("Введите баллы: ");
//		int score = scanner.nextInt();
//
//		if (score >= 90 && score <= 100) {
//			System.out.println("Оценка A");
//		} else if (score >= 75) {
//			System.out.println("Оценка B");
//		} else if (score >= 50) {
//			System.out.println("Оценка C");
//		} else if (score >= 30) {
//			System.out.println("Оценка D");
//		} else if (score >= 0) {
//			System.out.println("Оценка F");
//		} else {
//			System.out.println("Некорректное количество баллов");
//		}
//
//		scanner.close();
//	}
//}

//	public class HomeWork {
//		public static void main(String[] args) {
//			Scanner scanner = new Scanner(System.in);
//
//			System.out.print("Введите число n: ");
//			int n = scanner.nextInt();
//
//			for (int i = 1; i <= 10; i++) {
//				System.out.println(n + " * " + i + " = " + (n * i));
//			}
//
//			scanner.close();
//		}
//	}
//
//}
//
//public class HomeWork {
//	public static String uppercase(String input) {
//		StringBuilder stringBuilder = new StringBuilder();
//		for (int i = 0; i < input.length(); i++) {
//			char c = input.charAt(i);
//			if(c >= 'a' && c <= 'z') {
//				stringBuilder.append((char)(c - 32));
//			}else{
//				stringBuilder.append(c);
//			}
//		}
//		return stringBuilder.toString();
//	}
//}

public class HomeWork {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		char c = scanner.nextLine().charAt(0);
		System.out.println((int)c);
		scanner.close();
	}
}
