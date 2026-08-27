package exBiblioteca;

public class Livro {
	
	private String titulo;
	private String autor;
	private int quantidadeDisponivel;
	
	public Livro(String titulo, String autor, int quantidadeDisponivel) {
		this.titulo = titulo;
		this.autor = autor;
		this.quantidadeDisponivel = quantidadeDisponivel;
	}
	public String getTitulo() {
		return titulo;
	}
	public String autor() {
		return autor;
	}
	public int getquantidadeDisponivel() {
		return quantidadeDisponivel;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public void setautor(String autor) {
		this.autor = autor;
	}
	public void setsaldo(int quantidadeDisponivel) {
		this.quantidadeDisponivel = quantidadeDisponivel;
	}
	public void exibirInfo() {
		System.out.println("Titulo: " +titulo);
		System.out.println("Autor: "+autor);
		System.out.println("Quantidade Disponível: " +quantidadeDisponivel);
	}
	public void emprestimo(int valor) {
		if(valor <= quantidadeDisponivel) {
			quantidadeDisponivel-=valor;
		}else {
			System.out.println("Livro Indisponível" );
		}
		System.out.println("O livro: "+ titulo +"tem"+ quantidadeDisponivel+ "para emprestimo" );
	
	}
}
