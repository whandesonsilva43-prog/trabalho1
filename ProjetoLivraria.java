public class ProjetoLivraria {
    public static void main(String[] args) {
  
        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 89.90);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", 39.90);

        livro1.setPreco(79.90);
        livro2.setTitulo("Dom Casmurro - Edição Especial");

        System.out.println("Dados do Livro 1:");
        livro1.exibirInfo();

        System.out.println("Dados do Livro 2:");
        livro2.exibirInfo();

        System.out.println("Preço do livro 1: R$ " + livro1.getPreco());
        System.out.println("Autor do livro 2: " + livro2.getAutor());
    }
}
