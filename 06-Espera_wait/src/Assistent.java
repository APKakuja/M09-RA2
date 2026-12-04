import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class Assistent extends Thread {

    private static final AtomicInteger SEGUENT_ID = new AtomicInteger();

    private final Esdeveniment esdeveniment;

    public Assistent(Esdeveniment esdeveniment) {
        this.esdeveniment = Objects.requireNonNull(esdeveniment, "L'esdeveniment no pot ser null.");
        setName("Assistent-" + SEGUENT_ID.getAndIncrement());
    }

    @Override
    public void run() {
        while (!isInterrupted()) {
            try {
                if (ThreadLocalRandom.current().nextBoolean()) {
                    if (esdeveniment.Reserva(this)) {
                        System.out.println(getName() + " ha fet una reserva. Places disponibles: "
                                + esdeveniment.getPlacesDisponibles());
                    } else {
                        System.out.println(getName() + " ja tenia una reserva. Places disponibles: "
                                + esdeveniment.getPlacesDisponibles());
                    }
                } else if (esdeveniment.CancelaReserva(this)) {
                    System.out.println(getName() + " ha cancel·lat una reserva. Places disponibles: "
                            + esdeveniment.getPlacesDisponibles());
                } else {
                    System.out.println(getName()
                            + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: "
                            + esdeveniment.getPlacesDisponibles());
                }

                Thread.sleep(ThreadLocalRandom.current().nextInt(1001));
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}
