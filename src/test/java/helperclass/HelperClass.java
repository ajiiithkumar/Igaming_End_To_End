//Calvin
//03-04-2025
//Login Functionality Full Coverage - iGaming Regression Suite

package helperclass;


import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;


import io.github.bonigarcia.wdm.WebDriverManager;

public class HelperClass {
    private static final ThreadLocal<WebDriver> driverThreadLocal = ThreadLocal.withInitial(() -> null);
    private static final ThreadLocal<WebDriverWait> waitThreadLocal = ThreadLocal.withInitial(() -> null);
    private final static int TIMEOUT = 10;

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            initializeDriver();
        }
        return driverThreadLocal.get();
    }

    public static WebDriverWait getWait() {
        if (waitThreadLocal.get() == null) {
            waitThreadLocal.set(new WebDriverWait(getDriver(), Duration.ofSeconds(TIMEOUT)));
        }
        return waitThreadLocal.get();
    }

    public static void openPage(String url) {
        getDriver().get(url);
    }

    public static void initializeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
       // options.addArguments("--headless=new");
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");  // Use this to prevent issues in resource-constrained environments
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/89.0.4389.82 Safari/537.36");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driverThreadLocal.set(driver);
    }

    public static void tearDown() {
        if (getDriver() != null) {
          //  getDriver().quit();
            driverThreadLocal.remove();  // Ensure you remove the driver to clean up thread-local storage
        }
    }
}