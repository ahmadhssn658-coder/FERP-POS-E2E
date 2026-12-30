package FERP.utils;

import com.github.javafaker.Faker;
import java.util.Locale;

public class TestDataGenerator {
    // يمكنك تحديد اللغة لو أردت بيانات بالعربية Faker(new Locale("ar"))
    private static final Faker faker = new Faker(Locale.ENGLISH);

    // 1. توليد رقم فاتورة فريد في كل مرة (مثال: INV-839201)
    public static String getUniqueInvoiceNumber() {
        return "INV-" + faker.number().digits(6);
    }

    // 2. توليد كمية عشوائية (مثلاً بين 50 و 300)
    public static String getRandomQuantity(int min, int max) {
        return String.valueOf(faker.number().numberBetween(min, max));
    }

    // 3. توليد تكلفة عشوائية (مثلاً بين 10 و 99)
    public static String getRandomCost() {
        return String.valueOf(faker.number().randomDouble(2, 10, 99)); // رقمين عشريين
    }

    // 4. توليد اسم مورد أو عميل (إذا كنت تحتاجه في الفواتير)
    public static String getSupplierName() {
        return faker.company().name();
    }

    // 5. توليد ملاحظات (Notes) عشوائية لكتابتها في خانة الـ Description
    public static String getRandomNotes() {
        return faker.lorem().sentence();
    }
}