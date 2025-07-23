package javainterview_prepartion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Array_programs {

	static int[] a = { 2, 1, 4, 3, 6, 5, 7, 7, 1 };
	static int[] b = { 2, 1, 4, 3, 6, 5, 7, 7, 1, -1, -2, -5 };

	private static void find_second_largest_number() {
		int firstlargest = 0;
		int secondlargest = 0;
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			sum+=a[i];
			if (a[i] > firstlargest) {	
				secondlargest = firstlargest;
				firstlargest = a[i];
			}
//			else if (a[i]>secondlargest && a[i] < firstlargest) {
//				secondlargest = a[i];
//			}
		}
		System.out.println(secondlargest);
		System.out.println("sum of the array  "+sum);
	}

	private static void min_max_numbers() {

		int min = a[0];
		int max = a[0];

		for (int i = 0; i < a.length; i++) {
			if (a[i] < min) {
				min = a[i];
			} else if (a[i] > max) {
				max = a[i];
			}
		}
		System.out
				.println("minimum number of the give array " + min + "  " + " maximum number in the given arry " + max);
	}

	private static void negative_positive_number() {
		int count = 0;

		for (int i = 0; i < b.length; i++) {
			if (b[i] > 0) {
				count++;
			}
			if (count == 2) {
				System.out.println(b[i]);
				break;
			}
		}
	}

	private static void uniquie_number() {
		for (int i = 0; i < a.length; i++) {
			if (a[i] == 0)
				continue;
			boolean isunique = true;
			int count = 1;
			for (int j = 0; j < a.length; j++) {
				if (i != j && a[i] == a[j]) {
					isunique = false;
					count++;
					a[j] = 0;
				}

			}
			if (count == 1) {
				System.out.println("Unique numbers " + count);
			}
		}

	}

	private static void remove_duplicate() {
		int[] a = { 2, 1, 1, 4, 3, 2, };

		Set<Integer> set = new HashSet<>();
		Set<Integer> duplicate = new HashSet<>();

		for (int num : a) {

			if (!set.add(num)) {
				duplicate.add(num);
			}
		}
		set.removeAll(duplicate);
		System.out.println("Duplicate numbers  " + duplicate);
		System.out.println("Duplicate remove numbers  " + set);
	}

	private static void arraylist() {
		ArrayList<Integer> a = new ArrayList<Integer>();
		a.add(2);
		a.add(1);
		a.add(4);
		a.add(1);

		int min = a.get(0);

		for (int i = 0; i < a.size(); i++) {
			if (a.get(i) < min) {
				min = a.get(i);
			}

		}
		System.out.println(min);

	}

	private static void reverse_int() {
		int a = 54321;
		int rev = 0;
		while (a != 0) {
			int digit = a % 10;
			rev = rev * 10 + digit;
			a = a / 10;

		}
		System.out.println(rev);
	}

	private static void count_odd_even() {
		int[] a = { 1, 2, 3, 4, 6, 5, 7, 24 };

		for (int i = 0; i < a.length; i++) {

			if (a[i] % 2 == 0) {

				System.out.println("Even number" + a[i]);
			} else {
				System.out.println("odd number " + a[i]);

			}

		}

	}

	private static void primenumber() {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the num");
		int num = input.nextInt();
		boolean isprime = true;
		for (int i = 2; i < num; i++) {

			if (num % i == 0) {
				isprime = false;
				break;
			}

		}

		if (isprime) {
			System.out.println(num + "  Yess its a prime number");
		} else {
			System.out.println(num + "  Sorry its a prime number");
		}
	}

	
	private static void fibinoanci() {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the num");
		int num = input.nextInt();
		int a =0 ,b= 1;
		System.out.print(a+" "+b);
		for (int i =2 ; i <= num; i++) {
			
		int	next = a+b;
		System.out.print("  "+next);
		a=b;
		b = next;
			
		}	
		
	}
	private static void factorial() {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the num");
		int num = input.nextInt();
		int fact = 1;
	for (int i = 1; i <=num; i++) {
		fact = fact*i;	
	}
System.out.println("Factorial number for "+num+" is "+fact);	
	}
	
	private  static void missingnumber() {
		
	int[] a = {1,2,3,4};
	int n = a.length+1;
	int b = n*(n+1)/2;
	int c = 0;
	
	for (int num : a) {
		c+=num;
	}
	int missing = b-c;
	System.out.println("Missing number is  " +" "+ missing);
	
	}
	private static void patt() {
		for (int i = 1; i <= 5; i++) {
		    for (int j = 5 +1; j > 0; j++) System.out.print(" ");
		    for (int k = 1; k <= i; k++) System.out.print("*");
		    System.out.println();
		}
	}
	

	public static void main(String[] args) {
//		find_second_largest_number();
//		min_max_numbers();
//		negative_positive_number();
//		uniquie_number();
//		remove_duplicate();
//		arraylist();
//		reverse_int();
//		count_odd_even();
//		primenumber();
//		fibinoanci();
//		factorial();
//		missingnumber();
//		patt();

		

	}
}
