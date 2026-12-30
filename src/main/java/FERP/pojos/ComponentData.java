package FERP.pojos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ComponentData {

    private String componentItem;
    private String unit;
    private double quantity; // استخدمنا double لاحتمالية وجود كسور في الكميات

    // 1. المنشئ الافتراضي الفارغ (هذا هو السطر الذي سيحل المشكلة!)
    public ComponentData() {
    }

    // Getters
    public String getComponentItem() { return componentItem; }
    public String getUnit() { return unit; }
    public double getQuantity() { return quantity; }

    // Setters
    public void setComponentItem(String componentItem) { this.componentItem = componentItem; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setQuantity(double quantity) { this.quantity = quantity; }
}