package Aula02_10;

public class Conta {  //clase

	private String nome;
	private int numeroConta;  //atributos
	private double saldo;
	
	
	//construtor
	public Conta(String nome, int numeroConta) {
		this.nome = nome;
		this.numeroConta = numeroConta;
		this.saldo = 0;
	}


	public String getNome() {
		return nome;
	}


	public int getNumeroConta() {
		return numeroConta;
	}


	public double getSaldo() {
		return saldo;
	}

	/** Métodos operacionais
	* - depositar()
	* - sacar()
	* - transferir()
	*/
	
	public void depositar(double valor) {
		System.out.println(" *-* DEPOSITAR *-* ");
		if(valor > 0) {
			this.saldo += valor;
		}else {
			System.out.println("Nao foi possivel realizar o deposito - valor negativo");
		}
	}
	
	public void sacar(double valor) {
		System.out.println(" *-* SACAR *-* ");
		if(valor > 0 && valor <= saldo) {
			this.saldo -= valor;
		}else {
			System.out.println("Saldo indisponivel ou valor inválido");
		}
		
	}
	
	public void transferir(Conta contaDestino, double valor) {
		System.out.println("*-* TRANSFERIR *-* ");
		if(contaDestino != null && valor > 0) {
			this.sacar(valor);
			contaDestino.depositar(valor);
		}else {
			System.out.println("A transferencia NAO foi realizada");
		}
		
	}
	
}
