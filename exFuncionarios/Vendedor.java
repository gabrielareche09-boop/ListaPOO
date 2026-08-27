package exFuncionarios;

public class Vendedor extends Funcionarios1 {
	
	 private double comissao;

	    public Vendedor(String nome, String matricula, double salario, double comissao) {
	        super(nome, matricula, salario);
	        this.comissao = comissao;
	    }

	    public double getComissao() {
	        return comissao;
	    }

	    public void setComissao(double comissao) {
	        this.comissao = comissao;
	    }

	    @Override
	    public double calcularSalario() {
	        return getSalario() + comissao;
	    }
	}


