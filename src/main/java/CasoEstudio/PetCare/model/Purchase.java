package CasoEstudio.PetCare.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Purchase {
    private Long id;
    private Client client;
    private LocalDateTime date;
    private List<Product> products = new ArrayList<>();

    public Purchase() {}
    public Purchase(Long id, Client client, LocalDateTime date) {
        this.id = id;
        this.client = client;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public List<Product> getProducts() { return products; }
    public void addProduct(Product p) { this.products.add(p); }
    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
}
