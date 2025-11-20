package co.edu.poli.Parcial3;

import java.io.Serializable;

public abstract class Produccion implements Serializable {

    protected String codigo;
    protected String titulo;
    protected String fechaEstreno;
    protected int duracionMinutos;
    protected Director director;

    public Produccion(String codigo, String titulo, String fechaEstreno,
                      int duracionMinutos, Director director) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.fechaEstreno = fechaEstreno;
        this.duracionMinutos = duracionMinutos;
        this.director = director;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getFechaEstreno() {
        return fechaEstreno;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public Director getDirector() {
        return director;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public String toString() {
        return "codigo='" + codigo + '\'' +
                ", titulo='" + titulo + '\'' +
                ", fechaEstreno='" + fechaEstreno + '\'' +
                ", duracionMinutos=" + duracionMinutos +
                ", director=" + director;
    }
}
