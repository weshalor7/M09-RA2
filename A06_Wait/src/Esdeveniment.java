package src;
import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private final List<Assistent> assistents;
    private int placesDisponibles;
    private final int placesMaximes;

    public Esdeveniment(int placesMaximes) {
        this.placesMaximes = placesMaximes;
        this.placesDisponibles = placesMaximes;
        this.assistents = new ArrayList<>();
    }

    public synchronized void ferReserva(Assistent assistent) {
        while (placesDisponibles == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(assistent.getName() + " interromput esperant plaça.");
                return;
            }
        }

        assistents.add(assistent);
        placesDisponibles--;
        System.out.println(assistent.getName() + " ha fet una reserva. Places disponibles: " + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        if (assistents.contains(assistent)) {
            assistents.remove(assistent);
            placesDisponibles++;
            System.out.println(assistent.getName() + " ha cancel·lat una reserva. Places disponibles: " + placesDisponibles);
            notifyAll();
        } else {
            System.out.println(assistent.getName() + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: " + placesDisponibles);
        }
    }
}