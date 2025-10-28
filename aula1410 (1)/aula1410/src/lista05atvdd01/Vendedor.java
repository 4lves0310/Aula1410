package lista05atvdd01;

public class Vendedor extends Funcionario {
	private double totalDeVendas;
	public Vendedor(String nome, double salario, double totalDeVendas) {
		super(nome, salario);
		this.totalDeVendas = totalDeVendas;
	}
	public double calcularBonus() {
		return salario + (totalDeVendas * 0.05);
	}
}
