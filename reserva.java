
public class reserva {
    private String codigo;
    private String nombrePelicula;
    private double costoBase;

    public reserva(String codigo, String nombrePelicula, double costoBase) {
        this.codigo = codigo;
        this.nombrePelicula = nombrePelicula;
        this.costoBase = costoBase;
    }
    public String getCodigo() {
        return codigo;
    }
    public String getNombrePelicula() {
        return nombrePelicula;
    }
    public void setNombrePelicula(String nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }
    public double getCostoBase() {
        return costoBase;
    }
    public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;
    }
    public double calcularCostoTotal() {
        return costoBase;
    }
    public String mostrarDetalles() {
       return "Código: " + codigo + "" + "Nombre de la Película: " + nombrePelicula + "" + "Costo Base: " + costoBase + "";
    }
    
}
