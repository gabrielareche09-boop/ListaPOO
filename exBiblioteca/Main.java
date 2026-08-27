package exBiblioteca;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
   Livro fisico = new Livro ("Peter Pan", "James Matthew Barrie", 1000);
		
        fisico.exibirInfo();
		
     LivroFisico localiza = new LivroFisico("Peter Pan", "James Matthew Barrie", 900, "patilheira1");
     localiza.exibirInfo();
     
    
	
     LivroDigital arqui = new LivroDigital("A culpa é das estrelas", "John", 500, 100);
     arqui.exibirInfo();
	}

}
