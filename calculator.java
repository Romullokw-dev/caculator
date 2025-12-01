package calculadora;

import java.util.Locale;
import java.util.Scanner;

import entities.Program;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Program pro = new Program();
		
		System.out.print("Digite o primeiro número: ");
		pro.num1 = sc.nextDouble();
		
		System.out.println("Digite um operador ( +, -, *, /): ");
		char operador = sc.next().charAt(0);
		
		System.out.print("Digite o segundo número: ");
		pro.num2 = sc.nextDouble();
		
		double resultado;
		
		if (operador == '+') {
			resultado = pro.soma();
			System.out.printf("Resultado: %.2f%n ", resultado);
		} else if (operador == '-') {
			resultado = pro.subtracao();
			System.out.printf("Resultado: %.2f%n ", resultado);
		} else if (operador == '*') {
			resultado = pro.multiplicacao();
			System.out.printf("Resultado: %.2f%n ", resultado);		
			} else if (operador == '/') {
			if (pro.divisao() == 0) {
				System.out.println("Erro: ");
			} else {
				resultado = pro.divisao();
				System.out.printf("Resultado: %.2f%n ", resultado);
			}
		} else {
			System.out.println("Operador invalido!");
		}
		sc.close();

	}

}