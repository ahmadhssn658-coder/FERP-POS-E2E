package FERP.driver;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

public class FireFoxFactory extends AbstractDriver {

    private static final String DEFAULT_EXECUTION = "local";

    private FirefoxOptions getFirefoxOptions(String executionType) {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");

        FirefoxProfile profile = new FirefoxProfile();
        options.setProfile(profile);

        String exec = executionType == null ? DEFAULT_EXECUTION : executionType.trim().toLowerCase();

        if ("localheadless".equals(exec)) {
            options.addArguments("--headless=new");
        } else if ("remote".equals(exec)) {
            options.addArguments("--headless=new", "--disable-gpu", "--disable-extensions");
        }

        return options;
    }

    @Override
    public WebDriver createDriver() {
        String executionType = PropertyReader.getPropertyOrDefault("executionType", DEFAULT_EXECUTION);
        LogsManager.info("Firefox executionType = " + executionType);

        if (executionType.equalsIgnoreCase("local") || executionType.equalsIgnoreCase("localHeadless")) {
            return new FirefoxDriver(getFirefoxOptions(executionType));

        } else if (executionType.equalsIgnoreCase("remote")) {
            try {
                return new RemoteWebDriver(
                        new URI("http://" + remoteHost + ":" + remoteport + "/wd/hub").toURL(),
                        getFirefoxOptions(executionType)
                );
            } catch (Exception e) {
                LogsManager.error("Error Creating RemoteWebDriver for Firefox: " + e.getMessage());
                throw new RuntimeException("Failed To Create RemoteWebDriver", e);
            }
        } else {
            LogsManager.error("Invalid execution type: " + executionType);
            throw new RuntimeException("Invalid execution type for Firefox Driver: " + executionType);
        }
    }
}