package exFuncionarios;

public class Funcionarios {
	public static void main(String[] args) {
	
	Gerente gerente = new Gerente("Ana Souza", "G001", 5000.0, 1500.0);
    Vendedor vendedor = new Vendedor("Bruno Lima", "V001", 2000.0, 800.0);

    System.out.println("Gerente");
    gerente.exibirDados();
    System.out.println("Salario final: " + gerente.calcularSalario());

    System.out.println("Vendedor");
    vendedor.exibirDados();
    System.out.println("Salario final: " + vendedor.calcularSalario());
}
}



