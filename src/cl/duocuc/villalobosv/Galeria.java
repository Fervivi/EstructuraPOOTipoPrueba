package cl.duocuc.villalobosv;

public class Galeria {
    private int numeroUnicoGaleria;
    private String nombre;
    private String comuna;


    public Galeria(int numeroUnicoGaleria, String nombre, String comuna){
        this.numeroUnicoGaleria = numeroUnicoGaleria;
        this.nombre = nombre;
        this.comuna = comuna;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public int getNumeroUnicoGaleria() {
        return numeroUnicoGaleria;
    }

    public void setNumeroUnicoGaleria(int numeroUnicoGaleria) {
        this.numeroUnicoGaleria = numeroUnicoGaleria;
    }
}
