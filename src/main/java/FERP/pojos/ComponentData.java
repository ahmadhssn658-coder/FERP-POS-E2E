package FERP.pojos;
public class ComponentData {

    private final String componentItem;
    private final String unit;
    private final double quantity;

    public ComponentData(
            String componentItem,
            String unit,
            double quantity) {

        this.componentItem = componentItem;
        this.unit = unit;
        this.quantity = quantity;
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
}