
public class SalaTradicional extends reserva {

    private int  duracionMin;

    public SalaTradicional(String codigo, String nombrePelicula, double costoBase, int duracion) {
        super(codigo, nombrePelicula, costoBase);
        this.duracionMin = duracion;
    }
    public int getDuracion() {
        return duracionMin;
    }
    @Override
    public String mostrarDetalles(){
        return super.mostrarDetalles() + "Duración: " + duracionMin + " minutos";
        
    }
    
}