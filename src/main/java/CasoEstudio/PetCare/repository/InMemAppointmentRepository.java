package CasoEstudio.PetCare.repository;

import CasoEstudio.PetCare.model.Appointment;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemAppointmentRepository implements AppointmentRepository {
    private final Map<Integer, Appointment> store = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public Appointment save(Appointment appointment) {
        if (appointment.getId() == 0) {
            appointment.setId((int) idCounter.getAndIncrement());
        }
        store.put(appointment.getId(), appointment);
        return appointment;
    }

    @Override
    public Optional<Appointment> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public void deleteById(int id) {
        store.remove(id);
    }

    @Override
    public List<Appointment> findAll() {
        return new ArrayList<>(store.values());
    }
}
