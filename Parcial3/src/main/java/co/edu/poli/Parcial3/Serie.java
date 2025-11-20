package co.edu.poli.Parcial3;

public class Serie extends Produccion {

    private int numeroTemporadas;

    public Serie(String codigo, String titulo, String fechaEstreno,
                 int duracionMinutos, Director director, int numeroTemporadas) {
        super(codigo, titulo, fechaEstreno, duracionMinutos, director);
        this.numeroTemporadas = numeroTemporadas;
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        this.numeroTemporadas = numeroTemporadas;
    }

    @Override
    public String toString() {
        return "Serie{" + super.toString() +
                ", numeroTemporadas=" + numeroTemporadas +
                '}';
    }
}
