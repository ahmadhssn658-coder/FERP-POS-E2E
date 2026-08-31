package FERP.pojos;

public class ManufacturingItem {

    private final String name;
    private final String itemCode;
    private final String foreignName;
    private final String group;
    private final String unit;
    private final String description;
    private final String minQuantity;
    private final String maxRequest;
    private final String purchaseQuantity;
    private final String gtin;
    private final String hsn;

    public ManufacturingItem(
            String name,
            String itemCode,
            String foreignName,
            String group,
            String unit,
            String description,
            String minQuantity,
            String maxRequest,
            String purchaseQuantity,
            String gtin,
            String hsn) {

        this.name = name;
        this.itemCode = itemCode;
        this.foreignName = foreignName;
        this.group = group;
        this.unit = unit;
        this.description = description;
        this.minQuantity = minQuantity;
        this.maxRequest = maxRequest;
        this.purchaseQuantity = purchaseQuantity;
        this.gtin = gtin;
        this.hsn = hsn;
    }

    public String getName() {
        return name;
    }

    public String getItemCode() {
        return itemCode;
    }

    public String getForeignName() {
        return foreignName;
    }

    public String getGroup() {
        return group;
    }

    public String getUnit() {
        return unit;
    }

    public String getDescription() {
        return description;
    }

    public String getMinQuantity() {
        return minQuantity;
    }

    public String getMaxRequest() {
        return maxRequest;
    }

    public String getPurchaseQuantity() {
        return purchaseQuantity;
    }

    public String getGtin() {
        return gtin;
    }

    public String getHsn() {
        return hsn;
    }
}