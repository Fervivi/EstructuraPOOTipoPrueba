package cl.duocuc.villalobosv;

public class Producto {
    private String codigoUnicoEscultura;
    private String nombre;
    private String material;
    private String tipo;
    private double precio;


    public Producto(String codigoUnicoEscultura, String nombre, String material, String tipo, double precio) {
        this.codigoUnicoEscultura = codigoUnicoEscultura;
        this.nombre = nombre;
        this.material = material;
        this.tipo = tipo;
        this.precio = precio;
    }

    public String getCodigoUnicoEscultura() {
        return codigoUnicoEscultura;
    }

    public void setCodigoUnicoEscultura(String codigoUnicoEscultura) {
        this.codigoUnicoEscultura = codigoUnicoEscultura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}


