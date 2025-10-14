package CasoEstudio.PetCare.factory;

import CasoEstudio.PetCare.model.Appointment;
import CasoEstudio.PetCare.model.Purchase;
import CasoEstudio.PetCare.model.Receipt;

public interface ReceiptFactory {
    Receipt generateReceiptFromPurchase(Purchase purchase);
    Receipt generateReceiptFromAppointment(Appointment appointment);
}
