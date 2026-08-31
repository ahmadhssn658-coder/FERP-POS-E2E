package FERP.driver;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

public class ChromeFactory extends AbstractDriver {

    private static final String DEFAULT_EXECUTION = "local";

    static { PropertyReader.loadProperties(); }

    private ChromeOptions getChromeOptions(String executionType) {
        ChromeOptions options = new ChromeOptions();

        options.addArguments(
                "--remote-allow-origins=*",
                "--disable-notifications",
                "--window-size=1920,1080"
        );

        String exec = executionType == null ? DEFAULT_EXECUTION : executionType.trim().toLowerCase();

        if ("localheadless".equals(exec)) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu",
                    "--remote-debugging-port=9222");
        } else if ("remote".equals(exec)) {
            options.addArguments("--headless=new", "--disable-gpu", "--disable-extensions", "--no-sandbox",
                    "--disable-dev-shm-usage");
        }

        return options;
    }

    @Override
    public WebDriver createDriver() {
        String executionType = PropertyReader.getPropertyOrDefault("executionType", DEFAULT_EXECUTION);
        LogsManager.info("Chrome executionType = " + executionType);

        if (executionType.equalsIgnoreCase("local") || executionType.equalsIgnoreCase("localHeadless")) {
            return new ChromeDriver(getChromeOptions(executionType));

        } else if (executionType.equalsIgnoreCase("remote")) {
            try {
                return new RemoteWebDriver(
                        new URI("http://" + remoteHost + ":" + remoteport + "/wd/hub").toURL(),
                        getChromeOptions(executionType)
                );
            } catch (Exception e) {
                LogsManager.error("Error Creating RemoteWebDriver for Chrome: " + e.getMessage());
                throw new RuntimeException("Failed To Create RemoteWebDriver", e);
            }
        } else {
            LogsManager.error("Invalid execution type: " + executionType);
            throw new RuntimeException("Invalid execution type for Chrome Driver: " + executionType);
        }
    }
}