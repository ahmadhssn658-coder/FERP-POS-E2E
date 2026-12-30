package FERP.pojos;
import java.util.List;

public class SemiFinishedItem {
    private String name;
    private String itemCode;
    private String foreignName;
    private String groupName;
    private String description;
    private String minQuantity;
    private String maxRequest;
    private String purchaseQuantity;
    private String unitCode;
    private String cost;
    private String gtin;
    private String hsn;
    private List<ItemUnitOption> units; // قائمة الوحدات

    private List<ComponentData> components;
    public List<ComponentData> getComponents() { return components; }
    public void setComponents(List<ComponentData> components) { this.components = components; }

    // قم بتوليد Getters and Setters هنا
    public String getName() { return name; }
    public String getItemCode() { return itemCode; }
    public String getForeignName() { return foreignName; }
    public String getGroupName() { return groupName; }
    public String getDescription() { return description; }
    public String getMinQuantity() { return minQuantity; }
    public String getMaxRequest() { return maxRequest; }
    public String getPurchaseQuantity() { return purchaseQuantity; }
    public String getGtin() { return gtin; }
    public String getHsn() { return hsn; }
    public List<ItemUnitOption> getUnits() { return units; }

    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }

    public String getCost() { return cost; }
    public void setCost(String cost) { this.cost = cost; }
}