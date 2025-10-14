package CasoEstudio.PetCare.factory;

import CasoEstudio.PetCare.model.Appointment;
import CasoEstudio.PetCare.model.Receipt;
import org.springframework.stereotype.Component;

@Component
public class AppointmentReceiptFactory implements ReceiptFactory {
    @Override
    public Receipt generateReceiptFromPurchase(CasoEstudio.PetCare.model.Purchase purchase) {
        // aun no se ha implementado
        return null;
    }

    @Override
    public Receipt generateReceiptFromAppointment(Appointment appointment) {
        String id = "APT-" + System.currentTimeMillis();
        double total = appointment.getService() != null ? appointment.getService().getPrice() : 0.0;
        String summary = "Appointment for pet " + (appointment.getPet() != null ? appointment.getPet().getName() : "unknown") +
                " with Dr. " + (appointment.getVeterinarian() != null ? appointment.getVeterinarian().getName() : "unknown");
        return new Receipt(id, total, "APPOINTMENT", summary);
    }
}
