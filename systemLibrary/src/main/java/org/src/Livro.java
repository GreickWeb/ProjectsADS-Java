package org.src;

public class Livro {

    private String titulo;
    private String autor;
    private boolean emprestado;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.emprestado = false;
    }

    public void emprestar() {
        emprestado = true;
    }

    public void devolver() {
        emprestado = false;
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);

        if (emprestado) {
            String status = "Emprestado";
            System.out.println("Status: " + status);
            System.out.println("------------------------------");

        }
        else{
            String status = "Disponivel";
            System.out.println("Status: " + status);
            System.out.println("------------------------------");


        }
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEmprestado() {
        return emprestado;
    }
}
