package FERP.pojos;
public class ManufacturingComponentData {

    private final String componentItem;
    private final String unit;
    private final double quantity;
    private final double costPercentage;

    public ManufacturingComponentData(
            String componentItem,
            String unit,
            double quantity,
            double costPercentage) {

        this.componentItem = componentItem;
        this.unit = unit;
        this.quantity = quantity;
        this.costPercentage = costPercentage;
    }

    public String getComponentItem() {
        return componentItem;
    }

    public String getUnit() {
        return unit;
    }

    public double getQuantity() {
        return quantity;
    }

    public double getCostPercentage() {
        return costPercentage;
    }
}