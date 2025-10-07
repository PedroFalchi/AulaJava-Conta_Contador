package Aula02_10;

import java.util.Scanner;

public class Contador {

	private int valor;
	
	public Contador(int valorInicial) {
		this.valor = valorInicial;
	}
	
	public void zerar() {
		this.valor = 0;
	}
	
	public void incrementar() {
		this.valor++;
	}
	
	public void decrementar() {
		this.valor--;
	}
	
	public int getValor() {
		return this.valor;
	}
	
	public void mostrarContador() {
		System.out.println("Quantidade: " + getValor());
	}
	

	
	
	
	//teste
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		Contador cont = new Contador(0);
		
		boolean flag = true;
		
		while(flag) {
			
			System.out.println("\n--- Menu ---\n");
			System.out.println("1. Zerar o contador");
			System.out.println("2. Incrementa o contador");
			System.out.println("3. Decrementa o contador");
			System.out.println("4. Mostrar o valor atual do contador");
			System.out.println("5. Sair");
			System.out.println("Escolha uma opção");
			
			int opcao = input.nextInt();
		
			switch(opcao) {
			case 1:
				cont.zerar();
				break;
			case 2: cont.incrementar();
			break;
			case 3:
				cont.decrementar();
				break;
			case 4:
				System.out.println("Quantidade: " + cont.getValor());
				cont.mostrarContador();
				break;
			case 5:
				flag = false;
				System.out.println("Finalizando o programa");
				break;
				default:
					System.out.println("Opção inválida! Escolha uma opção (1-5)");
			}
		}
		
		
		
		
		System.out.println("Quantidade: " + cont.getValor());
		cont.incrementar();
		cont.incrementar();
		cont.incrementar();
		System.out.println("Quantidade: " + cont.getValor());
		cont.decrementar();
		System.out.println("Quantidade: " + cont.getValor());
		cont.zerar();
		System.out.println("Quantidade: " + cont.getValor());
		
	}
	
	
	
	
	
	
}
