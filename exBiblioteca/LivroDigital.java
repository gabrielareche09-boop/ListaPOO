package exBiblioteca;

public class LivroDigital extends Livro {
	private int tamanho;
	public LivroDigital(String titulo, String autor, int quantidadeDisponivel,int tamanho) {
		super(titulo, autor, quantidadeDisponivel);
		// TODO Auto-generated constructor stub
		this.tamanho = tamanho;
	}
	@Override
	public void exibirInfo() {
		super.exibirInfo();
		System.out.println("O tamanho do arquivo é: " + tamanho);
	}		 	 
}
