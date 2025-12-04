public class Sala3D extends reserva {
   private int valorDeGafas;
   
   public Sala3D(String codigo, String nombrePelicula, double costoBase, int numeroDeGafas) {
       super(codigo, nombrePelicula, costoBase);
       this.valorDeGafas = numeroDeGafas;
   }
   public int getNumeroDeGafas() {
       return valorDeGafas;
   }
    @Override
     public String mostrarDetalles(){
        String detalles = super.mostrarDetalles();
        return detalles + "Número de Gafas 3D: " + valorDeGafas;
    }

}
