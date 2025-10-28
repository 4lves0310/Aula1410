package lista05atvdd01;

public class Execut {

	public static void main(String[] args) {
		Funcionario gerente = new Gerente("Gabigol", 3567.50);
		Funcionario vendedor1 = new Vendedor("Messi", 2100.00, 4000);
		Funcionario vendedor2 = new Funcionario("Ronaldo", 1980.00);
		Funcionario firma[] = { gerente, vendedor1, vendedor2 };
		for(Funcionario f: firma) {
			f.calcularBonus();
			f.dadosRH();
		}
	}
}
