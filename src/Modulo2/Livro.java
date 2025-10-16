package Modulo2;

public class Livro {

    private String title;
    private String autor;

    public String getTitle() {
        return title;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void exibitDetalhes(){
        System.out.println("Titulo: " + title);
        System.out.println("Autor: " + autor);
    }
}
