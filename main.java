public class main {
     public static void main(String[] args) {
        Gestorreservas gestor = new Gestorreservas(5);

        SalaTradicional reserva1 = new SalaTradicional("R001", "Inception",  10.0, 148);
        SalaTradicional reserva2 = new SalaTradicional("R002", "The Godfather",  12.0, 175);
        SalaTradicional reserva3 = new SalaTradicional("R005", "Pulp Fiction",  11.0, 154);
        

        Sala3D reserva4 = new Sala3D("R003", "Avatar", 15.0, 50);
        Sala3D reserva5 = new Sala3D("R004", "Gravity", 14.0, 40);
        
        gestor.agregarReserva(reserva1);
        gestor.agregarReserva(reserva2);
        gestor.agregarReserva(reserva3);
        gestor.agregarReserva(reserva4);
        
        
        double totalCostos = 0;
        for (int i = 0; i < 4; i++) {
            reserva r = gestor.getReservas()[i];
            System.out.println("Detalles de la Reserva " + (i + 1) + ":");
            
            if (r instanceof SalaTradicional) {
                SalaTradicional st = (SalaTradicional) r;
                System.out.println(st.mostrarDetalles());
                totalCostos += st.calcularCostoTotal();
            } 
        }
        System.out.println("Costo Total de todas las Reservas:" + totalCostos);
     }
    }   

    

