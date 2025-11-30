package Classes.FichaOito;

/**
 *
 * @author ruben
 */
public class Carro implements Comparable<Carro> {
    
    private String plate;
    private String brand;
    private String model;
    
    public Carro(String plate, String brand, String model) {
        this.plate = plate;
        this.brand = brand;
        this.model = model;
    }
    
    public String getPlate() {
        return plate;
    }
    
    public void setPlate(String plate) {
        this.plate = plate;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getModel() {
        return model;
    }
    
    public void setModel(String model) {
        this.model = model;
    }
    
    @Override
    public int compareTo(Carro other) {
        return this.plate.compareTo(other.plate);
    }
    
    @Override
    public String toString(){
        return plate + " " + brand + " " + model;
    }
    
}
