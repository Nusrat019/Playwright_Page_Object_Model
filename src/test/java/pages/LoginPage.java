package pages;

import java.nio.file.Paths;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import utilities.CommonMethods;

public class LoginPage extends CommonMethods {
    Page page;
    ExtentTest test;

    Locator username;
    Locator password;
    Locator login_button;

    // Constructor to initialize the page and test objects, and locate the elements for OrangeHRM
    public LoginPage(Page page, ExtentTest test) {
        this.page = page;
        this.test = test;

        // Correct OrangeHRM selectors
        this.username = page.locator("input[name='username']");
        this.password = page.locator("input[name='password']");
        this.login_button = page.locator("button[type='submit']");
    }

    // Method to log a success message with ExtentReports
    public void handlePass(String message) {
        test.pass("<p style=\"color:#85BC63; font-size:13px\"><b>" + message + "</b></p>");
    }

    // Method to log a success message and capture a screenshot
    public void handlePassWithScreenshot(String message, String screenshotName) {
        test.pass("<p style=\"color:#85BC63; font-size:13px\"><b>" + message + "</b></p>");
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("./screenshots/" + screenshotName))
                .setFullPage(true));
        String dest = System.getProperty("user.dir") + "/screenshots/" + screenshotName;
        test.pass(MediaEntityBuilder.createScreenCaptureFromPath(dest).build());
    }

    // Method to log a failure message, capture a screenshot, and log an exception
    public void handleFail(String message, String screenshotName) {
        test.fail("<p style=\"color:#FF5353; font-size:13px\"><b>" + message + "</b></p>");
        Throwable t = new InterruptedException("Exception");
        test.fail(t);
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("./screenshots/" + screenshotName))
                .setFullPage(true));
        String dest = System.getProperty("user.dir") + "/screenshots/" + screenshotName;
        test.fail(MediaEntityBuilder.createScreenCaptureFromPath(dest).build());
    }

    // Method to execute the login steps with screenshots included
    public void login() {
        test.info("This is a login method");
        try {
            if (username.isVisible()) {
                test.info("Please enter your username.");
                username.fill("Admin");
                Thread.sleep(2000);
                handlePassWithScreenshot("You had successfully entered your username", "username_success.png");
            }
            
            if (password.isVisible()) {
                test.info("Please enter your password.");
                password.fill("admin123");
                Thread.sleep(2000);
                handlePassWithScreenshot("You had successfully entered your password", "password_success.png");
            }
            
            if (login_button.isVisible()) {
                test.info("Please click on Login Button.");
                login_button.click();
                Thread.sleep(3000);
                handlePassWithScreenshot("You had successfully clicked the login button", "login_success.png");
            }
            
        } catch (Exception e) {
            System.out.println(e);
            handleFail("Login failed due to an exception", "login_error.png");
        }
    }
}