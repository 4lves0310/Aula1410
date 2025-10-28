package lista05atvdd02;

public class Calculadora {
	
	public Calculadora() {
	}

	public int somar(int a, int b) {
		System.out.println("Método chamado: somar(int, int)");
		System.out.println(a + " somado com " + b + " é igual a:");
		return a + b;
	}
	public double somar(double a, double b) {
		System.out.println("Método chamado: somar(double, double)");
		System.out.println(a + " somado com " + b + " é igual a:");
		return a + b;
	}
	public int somar(int a, int b, int c) {
		System.out.println("Método chamado: somar(int, int, int)");
		System.out.println(a + " somado com " + b + " e " + c + " é igual a:");
		return a + b + c;
	}
	public double somar(double a, double b, double c) {
		System.out.println("Método chamado: somar(double, double, double)");
		System.out.println(a + " somado com " + b + " e " + c + " é igual a:");
		return a + b + c;
	}
	
	
	public int subtrair(int a, int b) {
		System.out.println("Método chamado: subtrair(int, int)");
		System.out.println(a + " menos " + b + " é igual a:");
		return a - b;
	}
	public double subtrair(double a, double b) {
		System.out.println("Método chamado: subtrair(double, double)");
		System.out.println(a + " menos " + b + " é igual a:");
		return a - b;
	}
	public int subtrair(int a, int b, int c) {
		System.out.println("Método chamado: subtrair(int, int, int)");
		System.out.println(a + " menos " + b + "menos" + c + " é igual a:");
		return a - b - c;
	}
	public double subtrair(double a, double b, double c) {
		System.out.println("Método chamado: subtrair(double, double, double)");
		System.out.println(a + " menos " + b + "menos" + c + " é igual a:");
		return a - b - c;
	}
	
	
	
	public int multiplicar(int a, int b) {
		System.out.println("Método chamado: multiplicar(int, int)");
		System.out.println(a + " vezes " + b + " é igual a:");
		return a * b;
	}
	public double multiplicar(double a, double b) {
		System.out.println("Método chamado: multiplicar(double, double)");
		System.out.println(a + " vezes " + b + " é igual a:");
		return a * b;
	}
	public int multiplicar(int a, int b, int c) {
		System.out.println("Método chamado: multiplicar(int, int, int)");
		System.out.println(a + " vezes " + b + "vezes" + c + " é igual a:");
		return a * b * c;
	}
	public double multiplicar(double a, double b, double c) {
		System.out.println("Método chamado: multiplicar(int, int, int)");
		System.out.println(a + " vezes " + b + "vezes" + c + " é igual a:");
		return a * b * c;
	}
	
	
	public void dividir(int a, int b) {
		if(b != 0) {
		System.out.println("Método chamado: dividir(int, int)");
		System.out.println(a + " dividido por " + b + " é igual a:");
		System.out.println(a / b);
		}
		else {
			System.out.println("Não da");
		}
	}
	public void dividir(double a, double b) {
		if(b != 0) {
		System.out.println("Método chamado: dividir(int, int)");
		System.out.println(a + " dividido por " + b + " é igual a:");
		System.out.println(a / b);
	}
		else {
			System.out.println("Não da");
		}
	}
	public void dividir(int a, int b, int c) {
		if((b != 0) && (c != 0)) {
		System.out.println("Método chamado: dividir(int, int)");
		System.out.println(a + " dividido por " + b + "dividido por" + c +" é igual a:");
		System.out.println(a / b / c);
		}
		else {
			System.out.println("Não da");
		}
	}
	public void dividir(double a, double b, double c) {
		if((b != 0) && (c != 0)) {
		System.out.println("Método chamado: dividir(int, int)");
		System.out.println(a + " dividido por " + b + "dividido por" + c +" é igual a:");
		System.out.println(a / b / c);
	}
	else {
			System.out.println("Não da");
		}
	}
	
	
	public void exibirInformacoes() {
		System.out.println("Esta é uma calculadora padrão!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
	}
}

/* OpaaaaaaaaaaaaAAAAAAAAAAAAAAAaaaaaaaaaaaaaAAAAAAAA*/