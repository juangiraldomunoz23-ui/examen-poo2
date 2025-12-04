public class Gestorreservas {
     public static final String Gestor = null;
     private reserva[] reservas;
     private int contador;
    public Gestorreservas(int capacidad) {
        reservas = new reserva[capacidad];
        contador = 0;   
    }
    public void agregarReserva(reserva nuevaReserva) {
        if (contador < reservas.length) {
            reservas[contador] = nuevaReserva;
            contador++;
        } else {
            System.out.println("No se pueden agregar más reservas. Capacidad máxima alcanzada.");
        }
    }
    public void mostrarTodasLasReservas() {
        for (int i = 0; i < contador; i++) {
            System.out.println("Detalles de la Reserva " + (i + 1) + ":");
            reservas[i].mostrarDetalles();
            System.out.println("---------------------------");
        }
    }
    public String getGestor() {
        return Gestor;
    }
    public reserva[] getReservas() {
        return reservas;
    }
    public void setReservas(reserva[] reservas) {
        this.reservas = reservas;
    }
    public int getContador() {
        return contador;
    }
    public void setContador(int contador) {
        this.contador = contador;
    }
    


    
}