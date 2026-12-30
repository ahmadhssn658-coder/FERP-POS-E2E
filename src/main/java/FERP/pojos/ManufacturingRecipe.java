package FERP.pojos;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ManufacturingRecipe {
    private String semiFinishedItem;
    private String unit;
    private double quantity;
    private double costPercentage;

    public String getSemiFinishedItem() { return semiFinishedItem; }
    public void setSemiFinishedItem(String semiFinishedItem) { this.semiFinishedItem = semiFinishedItem; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) { this.quantity = quantity; }

    public double getCostPercentage() { return costPercentage; }
    public void setCostPercentage(double costPercentage) { this.costPercentage = costPercentage; }
}