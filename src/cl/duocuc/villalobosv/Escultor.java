package cl.duocuc.villalobosv;

public class Escultor {

    private String rut;
    private int numeroEscultor;
    private String nombre;
    private String fechaIngreso;
    private String galeria;


    public Escultor(String rut,  int numeroEscultor, String nombre, String fechaIngreso, String galeria) {
        this.rut=rut;
        this.numeroEscultor = numeroEscultor;
        this.nombre = nombre;
        this.fechaIngreso = fechaIngreso;
        this.galeria = galeria;



    }

    public int getNumeroEscultor() {
        return numeroEscultor;
    }

    public void setNumeroEscultor(int numeroEscultor) {
        this.numeroEscultor = numeroEscultor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getGaleria() {
        return galeria;
    }

    public void setGaleria(String galeria) {
        this.galeria = galeria;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }
}
