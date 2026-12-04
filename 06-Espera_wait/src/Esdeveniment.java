import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Esdeveniment {

    private final List<Assistent> assistents;
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        if (placesMaximes < 0) {
            throw new IllegalArgumentException("El nombre de places no pot ser negatiu.");
        }

        this.assistents = new ArrayList<>();
        this.placesDisponibles = placesMaximes;
    }

    public synchronized boolean Reserva(Assistent assistent) throws InterruptedException {
        Objects.requireNonNull(assistent, "L'assistent no pot ser null.");

        if (assistents.contains(assistent)) {
            return false;
        }

        while (placesDisponibles == 0) {
            wait();
        }

        assistents.add(assistent);
        placesDisponibles--;
        return true;
    }

    public synchronized boolean CancelaReserva(Assistent assistent) {
        if (assistents.remove(assistent)) {
            placesDisponibles++;
            notifyAll();
            return true;
        }

        return false;
    }

    public synchronized int getPlacesDisponibles() {
        return placesDisponibles;
    }
}
