import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Esdeveniment {

    private static final int MAX_PLACES = 10;

    private final List<Assistent> assistents;
    private int placesDisponibles;

    public Esdeveniment(int placesMaximes) {
        if (placesMaximes < 0 || placesMaximes > MAX_PLACES) {
            throw new IllegalArgumentException("El nombre de places ha d'estar entre 0 i " + MAX_PLACES + ".");
        }

        this.assistents = new ArrayList<>();
        this.placesDisponibles = placesMaximes;
    }

    public synchronized void Reserva(Assistent assistent) throws InterruptedException {
        Objects.requireNonNull(assistent, "L'assistent no pot ser null.");

        while (placesDisponibles == 0) {
            wait();
        }

        assistents.add(assistent);
        placesDisponibles--;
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
