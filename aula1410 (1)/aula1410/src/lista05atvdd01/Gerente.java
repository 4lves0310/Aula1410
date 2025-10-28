package lista05atvdd01;

public class Gerente extends Funcionario {

	public Gerente(String nome, double salario) {
		super(nome, salario);
		
	}
	public double calcularBonus() {
		salario = salario + (salario * 0.15);
		return salario;
	}
}
