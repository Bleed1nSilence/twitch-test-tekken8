package ru.bulgakov.webshop;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.bulgakov.webshop.config.WebDriverConfig;
import ru.bulgakov.webshop.util.AttachManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static com.codeborne.selenide.Selenide.*;
import static ru.bulgakov.webshop.config.Config.getSelenoidCapabilities;
import static ru.bulgakov.webshop.config.Config.getWebDriverConfig;

public class TestBase {

    private static final WebDriverConfig config = getWebDriverConfig();

    @BeforeAll
    static void setUp() {
        System.out.println("Browser from property: " + System.getProperty("browser"));
        System.out.println("Selenide browser: " + Configuration.browser);
        System.out.println("run = " + System.getProperty("run"));

        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());

        Configuration.browserSize = config.browserSize();
        Configuration.browser = config.browser();

        if ("remote".equals(System.getProperty("run"))) {
            Configuration.remote = "https://" + config.selenoidUser() + ":" + config.selenoidPassword() + "@" + config.selenoidUrl();
            Configuration.browserCapabilities = getSelenoidCapabilities();
        }
    }

    @AfterEach
    void after() {
        clearBrowserCookies();
        clearBrowserLocalStorage();

        AttachManager.takeScreenshot();
        AttachManager.pageSource();
        AttachManager.browserConsoleLogs();

    if ("remote".equals(config.run())) {
        AttachManager.addVideo();
        }
    }

/*
    @BeforeEach
    void closeDriver() {
        closeWebDriver();
    }*/
}
