package utils;

import com.microsoft.playwright.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;

public class PlaywrightDriver {

    public static PlaywrightDriver playwrightDriver;
    private Playwright playwright;
    public Browser browser;
    public BrowserContext browserContext;
    public Page page;

    public static Properties OR = new Properties();
    public static Properties config = new Properties();
    private static FileInputStream fis;

    private static ThreadLocal<Playwright> pw = new ThreadLocal<>();
    private static ThreadLocal<Browser> br = new ThreadLocal<>();
    private static ThreadLocal<BrowserContext> ctx = new ThreadLocal<>();
    private static ThreadLocal<Page> pg = new ThreadLocal<>();

    public static Playwright getPlaywright() {
        return pw.get();
    }

    public static Browser getBrowser() {
        return br.get();
    }

    public static BrowserContext getBrowserContext() {
        return ctx.get();
    }

    public static Page getPage() {
        return pg.get();
    }

    private PlaywrightDriver() {
        try {
            fis = new FileInputStream("./src/main/resources/properties/OR.properties");
        } catch (FileNotFoundException e) {
            e.printStackTrace(System.out);
        }
        try {
            OR.load(fis);
        } catch (IOException e) {
            e.printStackTrace(System.out);
        }

        try {
            fis = new FileInputStream("./src/main/resources/properties/config.properties");
        } catch (FileNotFoundException e) {
            e.printStackTrace(System.out);
        }
        try {
            config.load(fis);
        } catch (IOException e) {
            e.printStackTrace(System.out);
        }

        playwright = Playwright.create();
        pw.set(playwright);

        ArrayList<String> arguments = new ArrayList<>();
        arguments.add("--start-maximized");

        browser = switch (config.getProperty("browser")) {
            case "chrome" -> getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false)
                    .setArgs(arguments));
            case "firefox" -> getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setChannel("firefox").setHeadless(false)
                    .setArgs(arguments));
            default -> throw new IllegalArgumentException("Unsupported browser: " + config.getProperty("browser"));
        };
        br.set(browser);
        browserContext = br.get().newContext(new Browser.NewContextOptions().setViewportSize(null));
        ctx.set(browserContext);
        page = getBrowserContext().newPage();
        pg.set(page);

    }

    public static void setupDriver() {
        playwrightDriver = new PlaywrightDriver();
    }

    public static void openPage(String url) {
        getPage().navigate(url);
    }

    public static void closeBrowser() {
        if (getPage() != null) {
            getPage().close();
        }
        if (getBrowser() != null) {
            getBrowser().close();
        }
    }

    public static void quitPlaywright() {
        getPlaywright().close();
    }
}
