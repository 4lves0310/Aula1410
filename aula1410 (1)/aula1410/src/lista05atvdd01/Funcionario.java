package lista05atvdd01;

public class Funcionario {
	protected String nome;
	protected double salario;
	protected double bonus;
	public Funcionario(String nome, double salario) {
		this.nome = nome;
		this.salario = salario;
	}
	public double calcularBonus() {
		bonus = 10;
		salario = salario + (salario * (bonus/100));
		return salario;
	}
	public void dadosRH() {
		System.out.println("Nome: " + nome + "\nSalario: " + salario + "\nBonus: " + calcularBonus() );
	}
}
