package FERP.pojos;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ManufacturingItem {
    private String name;
    private String itemCode;
    private String foreignName;
    private String groupName;
    private String unitCode;
    private String description;
    private String minQuantity;
    private String maxRequest;
    private String purchaseQuantity;
    private String gtin;
    private String hsn;
    private List<ManufacturingRecipe> recipe;
    private List<ComponentData> components;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getItemCode() { return itemCode; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public String getForeignName() { return foreignName; }
    public void setForeignName(String foreignName) { this.foreignName = foreignName; }
    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public String getUnitCode() { return unitCode; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getMinQuantity() { return minQuantity; }
    public void setMinQuantity(String minQuantity) { this.minQuantity = minQuantity; }
    public String getMaxRequest() { return maxRequest; }
    public void setMaxRequest(String maxRequest) { this.maxRequest = maxRequest; }
    public String getPurchaseQuantity() { return purchaseQuantity; }
    public void setPurchaseQuantity(String purchaseQuantity) { this.purchaseQuantity = purchaseQuantity; }
    public String getGtin() { return gtin; }
    public void setGtin(String gtin) { this.gtin = gtin; }
    public String getHsn() { return hsn; }
    public void setHsn(String hsn) { this.hsn = hsn; }
    public List<ManufacturingRecipe> getRecipe() { return recipe; }
    public void setRecipe(List<ManufacturingRecipe> recipe) { this.recipe = recipe; }
    public List<ComponentData> getComponents() { return components; }
    public void setComponents(List<ComponentData> components) { this.components = components; }
}