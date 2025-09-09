public class Ficha {

    private final String simbolo;
    private String estado; 

    public Ficha(String simbolo) {
        this.simbolo = simbolo;
        this.estado = "OCULTA";
    }

    public String getSimbolo() {
        return this.simbolo;
    }

    public String getEstado() {
        return this.estado;
    }

    public void revelar() {
        if (this.estado.equals("OCULTA")) {
            this.estado = "VISIBLE";
        }
    }

    public void ocultar() {
        if (this.estado.equals("VISIBLE")) {
            this.estado = "OCULTA";
        }
    }

    public void emparejar() {
        this.estado = "EMPAREJADA";
    }
}