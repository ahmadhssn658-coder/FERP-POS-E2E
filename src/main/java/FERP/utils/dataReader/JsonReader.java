package FERP.utils.dataReader;

import FERP.pojos.*; // تم استيراد جميع الـ POJOs دفعة واحدة
import FERP.utils.logs.LogsManager;
import com.jayway.jsonpath.JsonPath;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class JsonReader {

    private String jsonString;
    private String jsonFile;
    private static final String TEST_DATA_PATH = "src/test/resources/test-data/";

    // ========================================================================
    // 1. Old Approach (JsonPath) - تم الإبقاء عليه لدعم الاختبارات القديمة
    // ========================================================================
    public JsonReader(String jsonFile) {
        this.jsonFile = jsonFile;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(TEST_DATA_PATH + jsonFile + ".json"));
            this.jsonString = data.toJSONString();
        } catch (Exception e) {
            LogsManager.error("Error reading json file: " + jsonFile + " - " + e.getMessage());
        }
    }

    public String getJsonreader(String jsonPath) {
        try {
            return JsonPath.read(jsonString, jsonPath);
        } catch (Exception e) {
            LogsManager.error("Error reading json path: " + jsonPath + " - " + e.getMessage());
            return "";
        }
    }

    // ========================================================================
    // 2. New Approach (Jackson ObjectMapper) - للـ POJOs والـ E2E
    // ========================================================================

    // دالة عامة (Generic) لتقليل تكرار الكود وقراءة أي ملف JSON
    private static <T> T parseJson(String fileName, TypeReference<T> typeReference) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(TEST_DATA_PATH + fileName), typeReference);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON file: " + fileName + " - " + e.getMessage());
        }
    }

    public static List<SemiFinishedItem> getSemiFinishedItems(String fileName) {
        return parseJson(fileName, new TypeReference<List<SemiFinishedItem>>() {});
    }

    public static List<EmpGroup> getEmpGroups(String fileName) {
        return parseJson(fileName, new TypeReference<List<EmpGroup>>() {});
    }

    public static List<WarehouseType> getWarehouseTypes(String fileName) {
        return parseJson(fileName, new TypeReference<List<WarehouseType>>() {});
    }

    public static List<ItemUnit> getItemUnits(String fileName) {
        return parseJson(fileName, new TypeReference<List<ItemUnit>>() {});
    }

    public static List<ItemGroup> getItemGroups(String fileName) {
        return parseJson(fileName, new TypeReference<List<ItemGroup>>() {});
    }

    public static List<RawItem> getRawItems(String fileName) {
        return parseJson(fileName, new TypeReference<List<RawItem>>() {});
    }

    public static List<ManufacturingItem> getManufacturingItems(String fileName) {
        return parseJson(fileName, new TypeReference<List<ManufacturingItem>>() {});
    }

    public static List<Employee> getEmployees(String fileName) {
        return parseJson(fileName, new TypeReference<List<Employee>>() {});
    }

    public static List<Warehouse> getWarehouses(String fileName) throws Exception {
        String jsonFilePath = System.getProperty("user.dir") + "/src/test/resources/test-data/" + fileName;
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(new File(jsonFilePath), new TypeReference<List<Warehouse>>(){});
    }
    public static <T> List<T> readList(String filePath, Class<T> clazz) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(new File(filePath), mapper.getTypeFactory().constructCollectionType(List.class, clazz));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to read JSON file from path: " + filePath);
        }
    }
}