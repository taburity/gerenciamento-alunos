package br.com.gerenciamento.acceptance;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

final class SeleniumTestSupport {

    private SeleniumTestSupport() {
    }

    static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        File chromium = new File("/usr/bin/chromium");
        File googleChrome = new File("/usr/bin/google-chrome");
        if (!googleChrome.exists() && chromium.exists()) {
            options.setBinary(chromium.getAbsolutePath());
            if (System.getProperty("webdriver.chrome.driver") == null && new File("/usr/bin/chromedriver").exists()) {
                System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
            }
            if (System.getenv("WAYLAND_DISPLAY") != null
                    && (System.getenv("DISPLAY") == null || System.getenv("DISPLAY").isEmpty())) {
                options.addArguments("--ozone-platform=wayland");
            }
        }
        return new ChromeDriver(options);
    }
}
