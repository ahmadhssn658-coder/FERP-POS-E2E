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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class IISManager {

    private static final String IIS_APP_POOL_NAME = "FERP";
    private static final String APPCMD_PATH = System.getenv("WINDIR") + "\\System32\\inetsrv\\appcmd.exe";
    private static final String WEB_CONFIG_DIR = PropertyReader.getPropertyOrDefault("webConfigDirectory", "D:\\FERP_30-07-2026");
    private static final Path WEB_CONFIG_PATH = Paths.get(WEB_CONFIG_DIR, "Web.config");
    private static final Path WEB_CONFIG_BACKUP_PATH = Paths.get(WEB_CONFIG_DIR, "Web.config.PRODUCTION_BACKUP");

    private static final int FIXED_DB_PORT = 14330;
    private static final String DB_PASSWORD = PropertyReader.getPropertyOrDefault("db.password", "YourStrong@Passw0rd");
    private static final String TEST_DB_NAME = "FERP_TestDB";
    private static final String MASTER_DB_NAME = "HashediDB";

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
            ProcessBuilder pb = new ProcessBuilder(APPCMD_PATH, "recycle", "apppool", "/apppool.name:" + IIS_APP_POOL_NAME);
            pb.redirectErrorStream(true);
            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode != 0) {
                LogsManager.fatal("❌ IIS App Pool recycle failed.");
                return false;
            }
            LogsManager.info("✅ IIS App Pool '" + IIS_APP_POOL_NAME + "' recycled successfully.");
            Thread.sleep(3000);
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