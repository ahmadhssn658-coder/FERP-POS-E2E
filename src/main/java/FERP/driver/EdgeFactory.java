package FERP.driver;

import FERP.utils.dataReader.PropertyReader;
import FERP.utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;

public class EdgeFactory extends AbstractDriver {

    private static final String DEFAULT_EXECUTION = "local";

    static {
        PropertyReader.loadProperties();
    }

    private EdgeOptions getEdgeOptions(String executionType) {

        EdgeOptions options = new EdgeOptions();

        // Basic options
        options.addArguments(
                "--remote-allow-origins=*",
                "--disable-notifications",
                "--window-size=1920,1080"
        );

        String exec = executionType == null
                ? DEFAULT_EXECUTION
                : executionType.trim().toLowerCase();

        if ("localheadless".equals(exec)) {

            options.addArguments(
                    "--headless=new",
                    "--disable-gpu",
                    "--disable-dev-shm-usage"
            );

        } else if ("remote".equals(exec)) {

            options.addArguments(
                    "--headless=new",
                    "--disable-gpu",
                    "--disable-extensions",
                    "--no-sandbox",
                    "--disable-dev-shm-usage"
            );
        }

        return options;
    }

    @Override
    public WebDriver createDriver() {

        String executionType =
                PropertyReader.getPropertyOrDefault(
                        "executionType",
                        DEFAULT_EXECUTION
                );

        LogsManager.info(
                "Edge executionType = " + executionType
        );

        if (executionType.equalsIgnoreCase("local")
                || executionType.equalsIgnoreCase("localHeadless")) {

            return new EdgeDriver(
                    getEdgeOptions(executionType)
            );

        } else if (executionType.equalsIgnoreCase("remote")) {

            try {

                return new RemoteWebDriver(
                        new URI(
                                "http://" +
                                        remoteHost +
                                        ":" +
                                        remoteport +
                                        "/wd/hub"
                        ).toURL(),
                        getEdgeOptions(executionType)
                );

            } catch (Exception e) {

                LogsManager.error(
                        "Error Creating RemoteWebDriver for Edge: "
                                + e.getMessage()
                );

                throw new RuntimeException(
                        "Failed To Create RemoteWebDriver",
                        e
                );
            }

        } else {

            LogsManager.error(
                    "Invalid execution type: " + executionType
            );

            throw new RuntimeException(
                    "Invalid execution type for Edge Driver: "
                            + executionType
            );
        }
    }
}