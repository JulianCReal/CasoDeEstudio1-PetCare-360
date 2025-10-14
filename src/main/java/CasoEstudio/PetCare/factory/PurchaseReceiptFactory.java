package CasoEstudio.PetCare.factory;

import CasoEstudio.PetCare.model.Purchase;
import CasoEstudio.PetCare.model.Receipt;
import org.springframework.stereotype.Component;

@Component
public class PurchaseReceiptFactory implements ReceiptFactory {
    @Override
    public Receipt generateReceiptFromPurchase(Purchase purchase) {
        String id = "PUR-" + System.currentTimeMillis();
        double total = purchase.calculateTotal();
        String summary = "Purchase for client " + (purchase.getClient() != null ? purchase.getClient().getName() : "unknown");
        return new Receipt(id, total, "PURCHASE", summary);
    }

    @Override
    public Receipt generateReceiptFromAppointment(CasoEstudio.PetCare.model.Appointment appointment) {
        // aun no se ha implementado
        return null;
    }
}
