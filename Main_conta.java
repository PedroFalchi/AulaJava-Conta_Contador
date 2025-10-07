package Aula02_10;

public class Main_conta {

	public static void main(String[] args) {
		
		Conta c1 = new Conta("Alisson", 123);
		System.out.println("Titular: " + c1.getNome());
		System.out.println("Conta: " + c1.getNumeroConta());
		System.out.println("Saldo:" + c1.getSaldo());
		c1.depositar(1000);
		System.out.println("Saldo: " + c1.getSaldo());
		
		System.out.println("\n======================\n");
		
		Conta c2 = new Conta("Milena", 321);
		System.out.println("Titular: " + c2.getNome());
		System.out.println("Conta: " + c2.getNumeroConta());
		System.out.println("Saldo: " + c2.getSaldo());
		c2.depositar(500);
		System.out.println("\n===================\n");
	}
	
}
