package CasoEstudio.PetCare.validator;

import java.time.LocalDateTime;

public interface AppointmentValidator {
    boolean validateAvailability(Long vetId, LocalDateTime dateTime);
}
