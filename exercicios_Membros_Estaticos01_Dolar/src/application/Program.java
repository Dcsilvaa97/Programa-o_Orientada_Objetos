package application;

import java.util.Locale;
import java.util.Scanner;

import dolar.Product;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		Product p = new Product();
		System.out.println("What is the dollar price? ");
		p.dolar = sc.nextDouble();
		
		System.out.println();
		
		System.out.println("How many dollars will be boughr? ");
		p.quantity = sc.nextDouble();
		
		System.out.println("Amout to be paid in reais = " + p.currencyConverter());
		sc.close();

	}

}
