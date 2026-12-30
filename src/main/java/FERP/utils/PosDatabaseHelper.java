package FERP.utils;

import FERP.utils.logs.LogsManager;
import io.qameta.allure.Step;
import org.testcontainers.containers.Container;

public class PosDatabaseHelper {

    private static final String POS_DB_NAME = "Automation";
    private static final String POS_APP_POOL = "Oldback"; // عدّله لاسم App Pool الفعلي في IIS

    @Step("Restore Clean POS MongoDB Database")
    public static void restorePosDatabase() {
        try {
            LogsManager.info("⏳ Restoring POS MongoDB database: " + POS_DB_NAME);

            Container.ExecResult result = EnvironmentManager.posMongoContainer.execInContainer(
                    "mongorestore",
                    "--gzip",            // 👈 هذا هو السطر المطلوب لفك ضغط ملفات .bson.gz
                    "--drop",
                    "--db", POS_DB_NAME,
                    "/tmp/Automation"
            );

            String output = result.getStderr() + "\n" + result.getStdout();
            LogsManager.info("📄 mongorestore output:\n" + output);

            if (result.getExitCode() != 0) {
                throw new RuntimeException("POS mongorestore failed with exit code: " + result.getExitCode());
            }

            if (output.matches("(?s).*\\b0 document\\(s\\) restored successfully.*")) {
                throw new RuntimeException("❌ لم يتم استعادة أي بيانات (0 documents)!");
            }

            LogsManager.info("✅ POS MongoDB restored successfully on port 27018.");
        } catch (Exception e) {
            LogsManager.error("❌ Failed to restore POS MongoDB: " + e.getMessage());
            throw new RuntimeException("POS Database Restore Failed!", e);
        }
    }

    @Step("Recycle POS_Back IIS App Pool")
    public static void recyclePosAppPool() {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "powershell.exe", "-Command",
                    "Import-Module WebAdministration; Restart-WebAppPool -Name '" + POS_APP_POOL + "'"
            );
            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode == 0) {
                LogsManager.info("🔄 IIS App Pool [" + POS_APP_POOL + "] recycled successfully.");
            } else {
                LogsManager.warn("⚠️ Could not recycle App Pool (تأكد من تشغيل IntelliJ كـ Administrator).");
            }
        } catch (Exception e) {
            LogsManager.warn("⚠️ Error recycling POS App Pool: " + e.getMessage());
        }
    }
}