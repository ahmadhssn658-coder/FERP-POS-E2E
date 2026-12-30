package FERP.pages;

public class DataObject {
    public static class ItemCostData {
        public double availableQuantity;
        public double costAverage;
        public double conversionFactor; // تغيير المتغير ليصبح رقماً

        public ItemCostData(double availableQuantity, double costAverage, double conversionFactor) {
            this.availableQuantity = availableQuantity;
            this.costAverage = costAverage;
            this.conversionFactor = conversionFactor;
        }
    }
}
