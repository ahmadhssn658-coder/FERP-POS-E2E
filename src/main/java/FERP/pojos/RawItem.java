package FERP.pojos;

public class RawItem {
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
    private String cost;

    // Getters
    public String getName() { return name; }
    public String getItemCode() { return itemCode; }
    public String getForeignName() { return foreignName; }
    public String getGroupName() { return groupName; }
    public String getUnitCode() { return unitCode; }
    public String getDescription() { return description; }
    public String getMinQuantity() { return minQuantity; }
    public String getMaxRequest() { return maxRequest; }
    public String getPurchaseQuantity() { return purchaseQuantity; }
    public String getGtin() { return gtin; }
    public String getHsn() { return hsn; }
    public String getCost() { return cost; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public void setForeignName(String foreignName) { this.foreignName = foreignName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
    public void setUnitCode(String unitCode) { this.unitCode = unitCode; }
    public void setDescription(String description) { this.description = description; }
    public void setMinQuantity(String minQuantity) { this.minQuantity = minQuantity; }
    public void setMaxRequest(String maxRequest) { this.maxRequest = maxRequest; }
    public void setPurchaseQuantity(String purchaseQuantity) { this.purchaseQuantity = purchaseQuantity; }
    public void setGtin(String gtin) { this.gtin = gtin; }
    public void setHsn(String hsn) { this.hsn = hsn; }
    public void setCost(String cost) { this.cost = cost; }
}