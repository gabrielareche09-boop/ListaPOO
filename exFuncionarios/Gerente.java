package exFuncionarios;

public class Gerente extends Funcionarios1 {
	 private double bonus;

	    public Gerente(String nome, String matricula, double salario, double bonus) {
	        super(nome, matricula, salario);
	        this.bonus = bonus;
	    }

	    public double getBonus() {
	        return bonus;
	    }

	    public void setBonus(double bonus) {
	        this.bonus = bonus;
	    }

	    @Override
	    public double calcularSalario() {
	        return getSalario() + bonus;
	    }
	}


