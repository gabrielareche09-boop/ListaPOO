package exBiblioteca;

public class LivroFisico extends Livro {
private String local;
	public LivroFisico(String titulo, String autor, int quantidadeDisponivel, String local) {
		super(titulo, autor, quantidadeDisponivel);
		// TODO Auto-generated constructor stub
		this.local =local;
	}
		    @Override
			public void exibirInfo() {
			 super.exibirInfo();
			 System.out.println("Localização na prateleira:" +local);
			 
		 }
		
	


	
}
		


