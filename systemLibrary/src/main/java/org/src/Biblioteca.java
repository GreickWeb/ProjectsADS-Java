package org.src;



public class Biblioteca {

    private Livro[] livros;
    private int totalLivros;
    private int capacidadeMaxima;

    public Biblioteca(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
        this.livros = new Livro[capacidadeMaxima];
        this.totalLivros = 0;
    }

    public void cadastrarLivro(String titulo, String autor) {
        if (totalLivros >= capacidadeMaxima) {
            System.out.println("Erro: capacidade máxima atingida!");
            return;
        }

        livros[totalLivros] = new Livro(titulo, autor);
        totalLivros++;
        System.out.println("Livro \"" + titulo + "\" cadastrado com sucesso!");
    }

    public void listarLivros() {
        System.out.println("\n📚 Lista de livros disponíveis:");
        boolean encontrou = false;

        for (int i = 0; i < totalLivros; i++) {
            if (!livros[i].isEmprestado()) {
                System.out.println("- " + livros[i].getTitulo());
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < totalLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {

                if (livros[i].isEmprestado()) {
                    System.out.println("O livro \"" + titulo + "\" já está emprestado!");
                    return;
                }

                livros[i].emprestar();
                System.out.println("Você emprestou o livro \"" + titulo + "\" com sucesso!");
                return;
            }
        }

        System.out.println("Livro \"" + titulo + "\" não encontrado!");
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < totalLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {

                if (!livros[i].isEmprestado()) {
                    System.out.println("O livro \"" + titulo + "\" não está emprestado!");
                    return;
                }

                livros[i].devolver();
                System.out.println("Livro \"" + titulo + "\" devolvido com sucesso!");
                return;
            }
        }

        System.out.println("Livro \"" + titulo + "\" não encontrado!");
    }

    public void exibirInformacoesLivro(String titulo) {
        for (int i = 0; i < totalLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].exibirInformacoes();
                return;
            }
        }

        System.out.println("Livro \"" + titulo + "\" não encontrado!");
    }
}
