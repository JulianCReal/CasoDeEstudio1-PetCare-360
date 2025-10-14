package CasoEstudio.PetCare.model;

public class ServiceType {
    private Long id;
    private String type;
    private String description;
    private double price;

    public ServiceType() {}
    public ServiceType(Long id, String type, String description, double price) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}