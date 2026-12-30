package FERP.pojos;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ItemUnitOption {
    private String code;
    private String equalizer;

    @JsonProperty("isPurchaseUnit")
    private boolean isPurchaseUnit;

    @JsonProperty("isTransferUnit")
    private boolean isTransferUnit;

    @JsonProperty("isRequestUnit")
    private boolean isRequestUnit;

    @JsonProperty("isMovementReportUnit")
    private boolean isMovementReportUnit;

    @JsonProperty("isInventoryUnit")
    private boolean isInventoryUnit;

    // Getters
    public String getCode() { return code; }
    public String getEqualizer() { return equalizer; }
    public boolean isPurchaseUnit() { return isPurchaseUnit; }
    public boolean isTransferUnit() { return isTransferUnit; }
    public boolean isRequestUnit() { return isRequestUnit; }
    public boolean isMovementReportUnit() { return isMovementReportUnit; }
    public boolean isInventoryUnit() { return isInventoryUnit; }

    // Setters (مهمة جداً لكي تستطيع Jackson تعبئة البيانات)
    public void setCode(String code) { this.code = code; }
    public void setEqualizer(String equalizer) { this.equalizer = equalizer; }
    public void setPurchaseUnit(boolean purchaseUnit) { isPurchaseUnit = purchaseUnit; }
    public void setTransferUnit(boolean transferUnit) { isTransferUnit = transferUnit; }
    public void setRequestUnit(boolean requestUnit) { isRequestUnit = requestUnit; }
    public void setMovementReportUnit(boolean movementReportUnit) { isMovementReportUnit = movementReportUnit; }
    public void setInventoryUnit(boolean inventoryUnit) { isInventoryUnit = inventoryUnit; }
}