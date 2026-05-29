package Biblioteca;
public class livro {
    private String titulo;
    private String autor;
    private int quantidadePaginas;
    private boolean emprestado;

    public livro(String titulo, String autor, int quantidadePaginas, boolean emprestado){

        this.titulo = titulo;
        this.autor = autor;
        this.quantidadePaginas = quantidadePaginas;
        this.emprestado = emprestado;
    } 

    public void emprestar(){
        if (emprestado){
            System.out.println("O livro ja esta emprestado.");
            return; 
        } else {
            emprestado = true;
            System.out.println("Livro emprestado com sucesso.");

        }
    }

    public void devolver(){
        if (!emprestado){
            System.out.println("O livro nao esta emprestado.");
            return; 
        } 
            emprestado = false;
            System.out.println("Livro devolvido com sucesso.");

    }

    public void exibirInformacoes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Quantidade de Paginas: " + quantidadePaginas);
        System.out.println("Emprestado: " + (emprestado ? "Sim" : "Não"));
    }


    public static void main(String[] args){
        livro livro1 = new livro("Senhor dos Anéis", "J.R.R. Tolkein", 300, false);
        livro1.exibirInformacoes();
        livro1.emprestar();
        livro1.exibirInformacoes(); 
        livro1.devolver();
        livro1.exibirInformacoes();
        

    }



}
