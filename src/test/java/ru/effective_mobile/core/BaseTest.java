package ru.effective_mobile.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    private final ThreadLocal<WebDriver> webDriverThreadLocal = new ThreadLocal<>();

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        setWebDriverThreadLocal();
        BasePage.setConfig(getWebDriver());
    }

    @AfterClass(alwaysRun = true)
    public void tearDown(){
        getWebDriver().close();
        getWebDriver().quit();
    }


    private void setWebDriverThreadLocal() {
        WebDriver driver = new ChromeDriver(getChromeOptions());
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5)); // ожидание загрузки страницы
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4)); // ожидание элементов
        webDriverThreadLocal.set(driver);
    }

    protected WebDriver getWebDriver() {
        return webDriverThreadLocal.get();
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        Map<String, Object> profile = new HashMap<>();
        Map<String, Object> contentSettings = new HashMap<>();

        // SET CHROME OPTIONS
        // 0 - Default, 1 - Allow, 2 - Block
        contentSettings.put("notifications", 1);
        prefs.put("profile.content_settings.exceptions.clipboard", 1);
        profile.put("managed_default_content_settings", contentSettings);
        prefs.put("profile", profile);

//        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--incognito");
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--window-size=1800,1000");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-blink-features");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36 autotestjava");
        options.setExperimentalOption("prefs", prefs);

        return options;
    }

}
