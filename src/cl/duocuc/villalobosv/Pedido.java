package cl.duocuc.villalobosv;

public class Pedido {
    private String cliente;
    private String tipoEscultura;
    private String escultor;
    private int cantidad;
    private String fechaPedido;


    public Pedido(String cliente, String tipoEscultura, String escultor, int cantidad) {
        this.cliente = cliente;
        this.tipoEscultura = tipoEscultura;
        this.escultor = escultor;
        this.cantidad = cantidad;
        this.fechaPedido = "";
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getTipoEscultura() {
        return tipoEscultura;
    }

    public void setTipoEscultura(String tipoEscultura) {
        this.tipoEscultura = tipoEscultura;
    }

    public String getEscultor() {
        return escultor;
    }

    public void setEscultor(String escultor) {
        this.escultor = escultor;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFechaPedido() {
        return fechaPedido;
    }

    public void setFechaPedido(String fechaPedido) {
        this.fechaPedido = fechaPedido;
    }


}
