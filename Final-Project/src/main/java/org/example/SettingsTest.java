
package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class SettingsTest {

    static WebDriver driver;
    static WebDriverWait wait;

    static String website = "https://co-workspace.tech";
    static String ownerEmail = "qa.owner.h01@example.com";
    static String ownerPassword = "password";
    static String cashierEmail = "qa.cashier.h01@example.com";
    static String cashierPassword = "password1";

    static int passed = 0, failed = 0;

    static By settingsLink = By.cssSelector("aside nav a[href='/settings']");
    static By title = By.cssSelector("main h1.fi-page-title");
    static By summary = By.cssSelector("main form aside.fi-ledger-grid");

    static String[] names = {
            "Workspace Name", "Currency", "Tax Rate",
            "Time Zone", "Date Format", "Stock Alerts"
    };

    static String[] expected = {
            "QA Workspace - H01", "EGP", "0.0",
            "Africa/Cairo", "d/m/Y", "true"
    };

    static By[] fields = {
            By.cssSelector("main form input[required]"),
            dropdown("العملة المعتمدة"),
            By.cssSelector("main form input[type='number']"),
            dropdown("المنطقة الزمنية"),
            dropdown("تنسيق التاريخ"),
            By.cssSelector("main form button[role='switch']")
    };

    public static void main(String[] args) {

        runTest("TC-21", SettingsTest::TC21);
        runTest("TC-22", SettingsTest::TC22);
        runTest("TC-23", SettingsTest::TC23);
        runTest("TC-24", SettingsTest::TC24);
        runTest("TC-25", SettingsTest::TC25);

        System.out.println("======================");
        System.out.println("Total Test Cases: 5");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    // Common methods
    static By dropdown(String label) {
        return By.xpath("//main//label[normalize-space()='"
                + label + "']/following-sibling::select");
    }

    static WebElement visible(By locator) {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator));
    }

    static void click(By locator) {
        wait.until(ExpectedConditions
                .elementToBeClickable(locator)).click();
    }

    static void pause() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void highlight(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String old = (String) js.executeScript(
                "return arguments[0].style.outline;", element);

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});"
                        + "arguments[0].style.outline='3px solid red';", element);

        pause();

        js.executeScript(
                "arguments[0].style.outline=arguments[1];", element, old);
    }

    static void verify(String field, String actual, String expected) {
        System.out.println("Checking: " + field);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        if (!expected.equals(actual))
            throw new AssertionError(field + ": Incorrect");

        System.out.println("Result: Correct\n");
    }

    static void runTest(String id, Runnable test) {
        System.out.println("======================");
        System.out.println("Starting " + id);

        try {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            test.run();
            System.out.println(id + ": Pass");
            passed++;

        } catch (Exception | AssertionError e) {
            System.out.println(id + ": Fail");
            System.out.println(e.getMessage());
            failed++;

        } finally {
            if (driver != null) {
                pause();
                driver.quit();
                driver = null;
            }
        }
    }

    static void login(String email, String password, String role) {
        driver.get(website + "/login");

        visible(By.cssSelector("input[type='email']")).sendKeys(email);
        visible(By.cssSelector("input[type='password']")).sendKeys(password);
        click(By.xpath("//button[contains(.,'تسجيل الدخول')]"));

        wait.until(ExpectedConditions.not(
                ExpectedConditions.urlContains("/login")));

        visible(By.cssSelector("aside nav a[href='/']"));
        visible(By.xpath("//aside//span[normalize-space()='" + role + "']"));
    }

    static void openSettings() {
        login(ownerEmail, ownerPassword, "مالك");
        click(settingsLink);
        wait.until(ExpectedConditions.urlToBe(website + "/settings"));
        verify("Page Title", visible(title).getText(), "إعدادات مساحة العمل");
    }

    static String summaryValue(String label) {
        return visible(By.xpath(
                "//main//aside[contains(@class,'fi-ledger-grid')]"
                        + "//span[normalize-space()='" + label + "']"
                        + "/following-sibling::span[1]")).getText();
    }

    static String selectedText(int i) {
        return new Select(visible(fields[i]))
                .getFirstSelectedOption().getText();
    }

    // Check all settings values
    static void checkValues() {
        for (int i = 0; i < fields.length; i++) {
            WebElement element = visible(fields[i]);
            highlight(element);

            String actual = element.getDomProperty("value");

            if (i == 2)
                actual = actual.isEmpty() ? "0.0"
                        : String.valueOf(Double.parseDouble(actual));

            if (i == 5)
                actual = element.getAttribute("aria-checked");

            verify(names[i], actual, expected[i]);
        }

        highlight(visible(summary));

        verify("Summary Name", visible(summary)
                .findElement(By.tagName("h4")).getText(), expected[0]);

        verify("Summary Currency", summaryValue("العملة"), selectedText(1));
        verify("Summary Tax", summaryValue("نسبة الضريبة"), "معفاة (0%)");
        verify("Summary Time Zone", summaryValue("المنطقة الزمنية"), selectedText(3));
        verify("Summary Alerts", summaryValue("تنبيهات المخزون"), "مفعّلة");
    }

    // TC-21: View workspace settings
    static void TC21() {
        openSettings();
        for (By field : fields)
            visible(field);
        visible(summary);
        highlight(visible(title));
    }

    // TC-22: Verify values before and after refresh
    static void TC22() {
        openSettings();

        System.out.println("Before Refresh");
        checkValues();

        driver.navigate().refresh();
        visible(title);

        System.out.println("After Refresh");
        checkValues();
        System.out.println("Settings remained unchanged");
    }

    // TC-23: Access without permission
    static void TC23() {
        login(cashierEmail, cashierPassword, "كاشير");

        WebElement sidebar = visible(By.cssSelector("aside nav"));

        boolean found = driver.findElements(By.xpath(
                        "//aside//nav//a[@href='/settings'"
                                + " or contains(.,'الإعدادات')]"))
                .stream().anyMatch(WebElement::isDisplayed);

        verify("Settings Visibility", String.valueOf(found), "false");
        highlight(sidebar);

        driver.get(website + "/settings");

        WebElement message = visible(By.xpath(
                "//*[normalize-space()='ليس لديك صلاحية']"));

        verify("Access Message", message.getText(), "ليس لديك صلاحية");
        highlight(message);
    }

    // TC-24: Access after logout
    static void TC24() {
        openSettings();

        By logout = By.xpath("//aside//button[.//span"
                + "[normalize-space()='تسجيل الخروج']]");

        highlight(visible(logout));
        click(logout);

        wait.until(ExpectedConditions.urlContains("/login"));
        visible(By.cssSelector("input[type='email']"));
        pause();

        driver.get(website + "/settings");
        wait.until(ExpectedConditions.urlContains("/login"));

        WebElement email = visible(By.cssSelector("input[type='email']"));
        visible(By.cssSelector("input[type='password']"));

        verify("Redirected to Login",
                String.valueOf(driver.getCurrentUrl().contains("/login")), "true");

        highlight(email);
    }

    // TC-25: Verify all required fields
    static void TC25() {
        openSettings();

        for (int i = 0; i < fields.length; i++) {
            WebElement element = visible(fields[i]);
            highlight(element);
            verify(names[i] + " Visibility",
                    String.valueOf(element.isDisplayed()), "true");
        }
    }
}
