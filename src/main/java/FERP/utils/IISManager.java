package FERP.utils;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class IISManager {

    private static final String IIS_APP_POOL_NAME = "OLDFERP";
    private static final String APPCMD_PATH = System.getenv("WINDIR") + "\\System32\\inetsrv\\appcmd.exe";
    private static final String WEB_CONFIG_DIR = PropertyReader.getPropertyOrDefault("webConfigDirectory", "D:\\Automation_Ferp\\Ferp 2026-09-13");
    private static final Path WEB_CONFIG_PATH = Paths.get(WEB_CONFIG_DIR, "Web.config");
    private static final Path WEB_CONFIG_BACKUP_PATH = Paths.get(WEB_CONFIG_DIR, "Web.config.PRODUCTION_BACKUP");

    private static final int FIXED_DB_PORT = 14330;
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");
    private static final String TEST_DB_NAME = "FERP_TestDB";
    private static final String MASTER_DB_NAME = "HashediDB";


    private static final String IIS_SITE_NAME = "OLDFERP";     // اسم الموقع كما في الصورة
    private static final String SITE_URL = "http://localhost:8091"; // رابط Browse *:8091

    public static boolean recycleAndRestartWebsite(int restartCount) {
        try {
            // 1. عمل Recycle للـ Application Pool
            LogsManager.info("🔄 Step 1: Recycling IIS App Pool '" + IIS_APP_POOL_NAME + "'...");
            if (!executeAppCmd("recycle", "apppool", "/apppool.name:" + IIS_APP_POOL_NAME)) {
                return false;
            }
            Thread.sleep(2000);

            // 2. عمل Restart للموقع (Stop ثم Start) لعدد المرات المطلوب (3 أو 4 مرات)
            for (int i = 1; i <= restartCount; i++) {
                LogsManager.info("🔄 Step 2 (" + i + "/" + restartCount + "): Restarting Website '" + IIS_SITE_NAME + "'...");

                // إيقاف الموقع (Stop)
                executeAppCmd("stop", "site", "/site.name:" + IIS_SITE_NAME);
                Thread.sleep(1000);

                // تشغيل الموقع (Start)
                if (!executeAppCmd("start", "site", "/site.name:" + IIS_SITE_NAME)) {
                    LogsManager.fatal("❌ Failed to start site '" + IIS_SITE_NAME + "' on attempt " + i);
                    return false;
                }
                Thread.sleep(1500);
            }

            // 3. محاكاة الضغط على Browse *:8091 (إرسال طلب لتنشيط السيرفر وبناء الكاش الجديد)
            LogsManager.info("🌐 Step 3: Browsing/Warming up URL: " + SITE_URL);
            warmUpWebsite(SITE_URL);

            LogsManager.info("✅ IIS Recycle, " + restartCount + "x Restarts, and Browse completed successfully!");
            return true;

        } catch (Exception e) {
            LogsManager.fatal("❌ Exception during IIS operations: " + e.getMessage());
            return false;
        }
    }

    // دالة مساعدة لتنفيذ أوامر appcmd وقراءة النتيجة
    private static boolean executeAppCmd(String... args) {
        try {
            String[] command = new String[args.length + 1];
            command[0] = APPCMD_PATH;
            System.arraycopy(args, 0, command, 1, args.length);

            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectErrorStream(true);
            Process process = pb.start();

            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append(" ");
                }
            }

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                LogsManager.fatal("❌ Command failed (Exit Code " + exitCode + "): " + output.toString().trim());
                return false;
            }
            return true;
        } catch (Exception e) {
            LogsManager.fatal("❌ Error executing appcmd: " + e.getMessage());
            return false;
        }
    }

    // دالة لمحاكاة الضغط على Browse *:8091 (تفتح اتصال بالموقع للتأكد من استجابته)
    private static void warmUpWebsite(String urlString) {
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            int responseCode = conn.getResponseCode();
            LogsManager.info("🌐 Site '" + urlString + "' responded with HTTP code: " + responseCode);
        } catch (Exception e) {
            LogsManager.info("⚠️ Warm-up request finished: " + e.getMessage());
        }
    }



    public static void validateEnvironment() {
        if (!Files.exists(WEB_CONFIG_PATH)) {
            throw new IllegalStateException("Web.config does not exist: " + WEB_CONFIG_PATH);
        }
        if (!Files.exists(Paths.get(APPCMD_PATH))) {
            throw new IllegalStateException("appcmd.exe not found: " + APPCMD_PATH);
        }
        LogsManager.info("✅ Environment validation passed.");
    }

    public static void backupWebConfig() throws IOException {
        if (!Files.exists(WEB_CONFIG_PATH)) {
            throw new FileNotFoundException("Web.config not found: " + WEB_CONFIG_PATH);
        }
        if (!Files.exists(WEB_CONFIG_BACKUP_PATH)) {
            Files.copy(WEB_CONFIG_PATH, WEB_CONFIG_BACKUP_PATH, StandardCopyOption.COPY_ATTRIBUTES);
            LogsManager.info("✅ Production web.config backed up.");
        }
    }

    public static void restoreWebConfig() {
        try {
            if (Files.exists(WEB_CONFIG_BACKUP_PATH)) {
                Files.copy(WEB_CONFIG_BACKUP_PATH, WEB_CONFIG_PATH, StandardCopyOption.REPLACE_EXISTING);
                LogsManager.info("✅ Production web.config restored.");
            }
        } catch (Exception e) {
            LogsManager.fatal("❌ Failed to restore web.config: " + e.getMessage());
        }
    }

    public static void updateWebConfig() throws Exception {
        LogsManager.info("Updating web.config...");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        Document document = factory.newDocumentBuilder().parse(WEB_CONFIG_BACKUP_PATH.toFile());

        setConnectionString(document, "RestaurantsConnection", buildRestaurantsConnection());
        setAppSetting(document, "MasterConnectionString", buildMasterConnection());
        setAppSetting(document, "RestaurantsConnectionString", buildRestaurantsAppSetting());

        TransformerFactory.newInstance().newTransformer().transform(
                new DOMSource(document), new StreamResult(WEB_CONFIG_PATH.toFile())
        );
        Runtime.getRuntime().exec("icacls \"" + WEB_CONFIG_PATH.toString() + "\" /grant Everyone:R").waitFor();
        LogsManager.info("✅ web.config updated and permissions granted successfully.");
    }

    public static boolean recycleIISAppPool() {
        try {
            // استخدام علامات التنصيص حول اسم الـ AppPool لدعم الأسماء التي تحتوي على مسافات
            ProcessBuilder pb = new ProcessBuilder(
                    APPCMD_PATH,
                    "recycle",
                    "apppool",
                    "/apppool.name:\"" + IIS_APP_POOL_NAME + "\""
            );
            pb.redirectErrorStream(true);
            Process process = pb.start();

            // قراءة المخرجات (Output) لمعرفة سبب الفشل الدقيق من أداة appcmd
            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append(" ");
                }
            }

            int exitCode = process.waitFor();

            if (exitCode != 0) {
                LogsManager.fatal("❌ IIS App Pool recycle failed. Exit Code: " + exitCode + " | Output: " + output.toString().trim());
                return false;
            }

            LogsManager.info("✅ IIS App Pool '" + IIS_APP_POOL_NAME + "' recycled successfully. Output: " + output.toString().trim());

            // انتظار 5 ثوانٍ لضمان استقرار الـ Worker Process الجديد وتفريغ الكاش
            Thread.sleep(5000);
            return true;

        } catch (Exception e) {
            LogsManager.fatal("❌ Exception while recycling IIS App Pool: " + e.getMessage());
            return false;
        }
    }

    private static String buildRestaurantsConnection() {
        return "data source=127.0.0.1," + FIXED_DB_PORT + ";initial catalog=" + TEST_DB_NAME + ";user id=sa;password=" + DB_PASSWORD + ";MultipleActiveResultSets=True;App=EntityFramework";
    }

    private static String buildMasterConnection() {
        return "data source=127.0.0.1," + FIXED_DB_PORT + ";initial catalog=" + MASTER_DB_NAME + ";user id=sa;password=" + DB_PASSWORD + ";MultipleActiveResultSets=True";
    }

    private static String buildRestaurantsAppSetting() {
        return "data source=127.0.0.1," + FIXED_DB_PORT + ";initial catalog={DatabaseName};MultipleActiveResultSets=True;user id=sa;password=" + DB_PASSWORD + ";";
    }

    private static void setConnectionString(Document document, String name, String connectionString) {
        NodeList nodes = document.getElementsByTagName("add");
        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);
            if (name.equals(element.getAttribute("name"))) {
                element.setAttribute("connectionString", connectionString);
                return;
            }
        }
    }

    private static void setAppSetting(Document document, String key, String value) {
        NodeList nodes = document.getElementsByTagName("add");
        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);
            if (key.equals(element.getAttribute("key"))) {
                element.setAttribute("value", value);
                return;
            }
        }
    }
}