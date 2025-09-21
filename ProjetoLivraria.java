public class ProjetoLivraria {
    public static void main(String[] args) {
  
        Livro livro1 = new Livro("Harry Potter e o Prisioneiro de Azkaban", "J. K. Rowling", 44.04);
        Livro livro2 = new Livro("O ladrão de raios", "Rick Riordan", 25.00);

        livro1.setPreco(44.04);
        livro2.setTitulo("O ladrão de raios - capas novas");

        System.out.println("Dados do Livro 1:");
        livro1.exibirInfo();

        System.out.println("Dados do Livro 2:");
        livro2.exibirInfo();

        System.out.println("Preço do livro 1:" + livro1.getPreco());
        System.out.println("Autor do livro 2:" + livro2.getAutor());
    }
}
