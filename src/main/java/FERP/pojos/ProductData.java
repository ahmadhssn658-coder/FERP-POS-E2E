package FERP.pojos; // تأكد من اسم الباكدج الخاص بك

import java.util.List;

public class ProductData {
    public String name;
    public Double basePrice;
    public List<VolumeData> volumes;


    public ProductData(String name, Double basePrice, List<VolumeData> volumes) {
        this.name = name;
        this.basePrice = basePrice;
        this.volumes = volumes;
    }

    public static class VolumeData {
        public String volumeId;
        public Double price;

        public VolumeData(String volumeId, Double price) {
            this.volumeId = volumeId;
            this.price = price;
        }
    }

}