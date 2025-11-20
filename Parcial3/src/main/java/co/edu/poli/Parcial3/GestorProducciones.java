package co.edu.poli.Parcial3;

import java.io.*;

public class GestorProducciones {

    private Produccion[] producciones;
    private int contador;
    private Director directorPorDefecto;

    public GestorProducciones(int capacidad) {
        producciones = new Produccion[capacidad];
        contador = 0;

        // Director predefinido
        directorPorDefecto = new Director(1, "Christopher Nolan", "Británica");
    }

    // CREATE

    public boolean crearPelicula(String codigo, String titulo, String fechaEstreno,
                                 int duracionMinutos, String genero) {
        if (contador >= producciones.length) {
            return false;
        }
        Pelicula p = new Pelicula(codigo, titulo, fechaEstreno,
                duracionMinutos, directorPorDefecto, genero);
        producciones[contador] = p;
        contador++;
        return true;
    }

    public boolean crearSerie(String codigo, String titulo, String fechaEstreno,
                              int duracionMinutos, int numeroTemporadas) {
        if (contador >= producciones.length) {
            return false;
        }
        Serie s = new Serie(codigo, titulo, fechaEstreno,
                duracionMinutos, directorPorDefecto, numeroTemporadas);
        producciones[contador] = s;
        contador++;
        return true;
    }

    // READ

    private int buscarIndicePorCodigo(String codigo) {
        for (int i = 0; i < contador; i++) {
            if (producciones[i].getCodigo().equalsIgnoreCase(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Produccion buscarPorCodigo(String codigo) {
        int idx = buscarIndicePorCodigo(codigo);
        if (idx == -1) {
            return null;
        }
        return producciones[idx];
    }

    public Produccion[] getProducciones() {
        return producciones;
    }

    public int getContador() {
        return contador;
    }

    // UPDATE (serie)

    public boolean modificarSerie(String codigo, String nuevoTitulo,
                                  int nuevaDuracion, int nuevasTemporadas) {
        int idx = buscarIndicePorCodigo(codigo);
        if (idx == -1 || !(producciones[idx] instanceof Serie)) {
            return false;
        }

        Serie s = (Serie) producciones[idx];
        s.setTitulo(nuevoTitulo);
        s.setDuracionMinutos(nuevaDuracion);
        s.setNumeroTemporadas(nuevasTemporadas);
        return true;
    }

    // DELETE (película)

    public boolean eliminarPelicula(String codigo) {
        int idx = buscarIndicePorCodigo(codigo);
        if (idx == -1 || !(producciones[idx] instanceof Pelicula)) {
            return false;
        }

        for (int i = idx; i < contador - 1; i++) {
            producciones[i] = producciones[i + 1];
        }
        producciones[contador - 1] = null;
        contador--;
        return true;
    }

    // ARCHIVO

    public boolean guardarEnArchivo() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("producciones.dat"))) {
            oos.writeObject(producciones);
            oos.writeInt(contador);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public boolean leerDesdeArchivo() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("producciones.dat"))) {
            Produccion[] leidas = (Produccion[]) ois.readObject();
            int cont = ois.readInt();

            this.producciones = leidas;
            this.contador = cont;
            return true;
        } catch (IOException | ClassNotFoundException e) {
            return false;
        }
    }

    public String listarTodasComoTexto() {
        if (contador == 0) {
            return "No hay producciones registradas.\n";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < contador; i++) {
            sb.append(i + 1).append(". ").append(producciones[i]).append("\n");
        }
        return sb.toString();
    }
}
