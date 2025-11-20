package co.edu.poli.Parcial3;

public class Pelicula extends Produccion {

    private String genero;

    public Pelicula(String codigo, String titulo, String fechaEstreno,
                    int duracionMinutos, Director director, String genero) {
        super(codigo, titulo, fechaEstreno, duracionMinutos, director);
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Pelicula{" + super.toString() +
                ", genero='" + genero + '\'' +
                '}';
    }
}
