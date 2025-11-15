package MODELO;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private boolean destacado;

    public Libro() {}
    public Libro(int id, String titulo, String autor, boolean destacado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.destacado = destacado;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public boolean isDestacado() { return destacado; }
    public void setDestacado(boolean destacado) { this.destacado = destacado; }
}