package FERP.pojos;

public class Warehouse {
    private String name;
    private String foreignName;
    private String warehouseType;
    private String branchName;
    private String empData;

    // Getters
    public String getName() { return name; }
    public String getForeignName() { return foreignName; }
    public String getWarehouseType() { return warehouseType; }
    public String getBranchName() { return branchName; }
    public String getEmpData() { return empData; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setForeignName(String foreignName) { this.foreignName = foreignName; }
    public void setWarehouseType(String warehouseType) { this.warehouseType = warehouseType; }
    public void setBranchName(String branchName) { this.branchName = branchName; }
    public void setEmpData(String empData) { this.empData = empData; }
}