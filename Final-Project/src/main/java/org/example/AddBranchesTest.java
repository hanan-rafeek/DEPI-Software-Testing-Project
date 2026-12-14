package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddBranchesTest {
    public static void main(String[] args) throws InterruptedException {
        //////////////////////////////// TC-11 ////////////////////////////////
        WebDriver driver11 = new ChromeDriver();
        driver11.manage().window().maximize();
        WebDriverWait wait11 = new WebDriverWait(driver11, Duration.ofSeconds(10));

        try {
            LoginPage loginPage11 = new LoginPage(driver11);
            loginPage11.login("owner@hamya.com", "Abdo1234");

            wait11.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait11.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait11.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            WebElement nameInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"));
            nameInput.sendKeys("Cairo Branch");

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), "50");

            WebElement addressInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"));
            addressInput.sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            wait11.until(ExpectedConditions.invisibilityOf(dialog));
            wait11.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "Cairo Branch"));

            String tableText = driver11.findElement(By.tagName("table")).getText();
            System.out.println(tableText);

            if (!tableText.contains("Cairo Branch"))
                throw new AssertionError("Cairo Branch should appear in the branches list");
            if (!tableText.contains("50"))
                throw new AssertionError("Session price 50 should be displayed");

            boolean phoneFieldExists = driver11.findElements(
                    By.xpath("//label[contains(.,'رقم الهاتف') or contains(.,'الهاتف') or contains(.,'Phone')]")).size() > 0;
            if (!phoneFieldExists)
                throw new AssertionError("Phone Number field does not exist in Add Branch form");

            System.out.println("TC-11 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-11 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-11 ERROR: " + e.getMessage());
        } finally {
            driver11.quit();
        }
        //////////////////////////////// TC-12 ////////////////////////////////
        WebDriver driver12 = new ChromeDriver();
        driver12.manage().window().maximize();
        WebDriverWait wait12 = new WebDriverWait(driver12, Duration.ofSeconds(10));

        try {
            LoginPage loginPage12 = new LoginPage(driver12);
            loginPage12.login("owner@hamya.com", "Abdo1234");

            wait12.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait12.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            String before = driver12.findElement(By.tagName("body")).getText();

            wait12.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait12.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), "50");

            WebElement addressInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"));
            addressInput.sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);
            boolean dialogStillOpen = driver12.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;
            if (!dialogStillOpen)
                throw new AssertionError("Dialog closed: branch may have been added with empty name");

            String dialogText = driver12.findElement(By.cssSelector("[role='dialog']")).getText();
            System.out.println(dialogText);

            WebElement nameInput = driver12.findElement(
                    By.xpath("//div[@role='dialog']//label[contains(.,'اسم الفرع')]/following::input[1]"));
            String ariaInvalid = nameInput.getAttribute("aria-invalid");
            String nameClass = nameInput.getAttribute("class");

            boolean errorShown = "true".equals(ariaInvalid)
                    || nameClass.contains("error")
                    || nameClass.contains("invalid")
                    || dialogText.contains("مطلوب")
                    || dialogText.contains("required");

            if (!errorShown)
                throw new AssertionError("No error is shown for the empty branch name");

            System.out.println("TC-12 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-12 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-12 ERROR: " + e.getMessage());
        } finally {
            driver12.quit();
        }
        //////////////////////////////// TC-13 ////////////////////////////////
        WebDriver driver13 = new ChromeDriver();
        driver13.manage().window().maximize();
        WebDriverWait wait13 = new WebDriverWait(driver13, Duration.ofSeconds(10));

        try {
            LoginPage loginPage13 = new LoginPage(driver13);
            loginPage13.login("owner@hamya.com", "Abdo1234");

            wait13.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait13.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait13.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait13.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            WebElement nameInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"));
            nameInput.sendKeys("Cairo Branch");

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), "-50");

            WebElement addressInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"));
            addressInput.sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);

            boolean dialogStillOpen = driver13.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;
            if (!dialogStillOpen)
                throw new AssertionError("Dialog closed: branch may have been added with negative price");

            String dialogText = driver13.findElement(By.cssSelector("[role='dialog']")).getText();
            System.out.println(dialogText);
            boolean errorShown = dialogText.contains("رسوم الجلسة يجب أن تكون رقماً غير سالب");
            if (!errorShown)
                throw new AssertionError("No error message is shown for the negative price");

            System.out.println("TC-13 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-13 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-13 ERROR: " + e.getMessage());
        } finally {
            driver13.quit();
        }
        //////////////////////////////// TC-14 ////////////////////////////////
        WebDriver driver14 = new ChromeDriver();
        driver14.manage().window().maximize();
        WebDriverWait wait14 = new WebDriverWait(driver14, Duration.ofSeconds(10));

        try {
            LoginPage loginPage14 = new LoginPage(driver14);
            loginPage14.login("owner@hamya.com", "Abdo1234");

            wait14.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait14.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait14.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait14.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            String longName = "A".repeat(256);

            WebElement nameInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"));
            nameInput.sendKeys(longName);

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), "50");

            WebElement addressInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"));
            addressInput.sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);

            boolean dialogStillOpen = driver14.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;
            if (!dialogStillOpen)
                throw new AssertionError("Dialog closed: branch with 256 characters was added");

            String dialogText = driver14.findElement(By.cssSelector("[role='dialog']")).getText();
            String dialogWithoutName = dialogText.replace(longName, "");
            System.out.println(dialogWithoutName);

            boolean errorShown = dialogWithoutName.contains("255")
                    || dialogWithoutName.contains("طويل")
                    || dialogWithoutName.contains("الحد الأقصى")
                    || dialogWithoutName.contains("characters");

            if (!errorShown)
                throw new AssertionError("No error message is displayed for branch name longer than 255 characters");

            System.out.println("TC-14 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-14 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-14 ERROR: " + e.getMessage());
        } finally {
            driver14.quit();
        }
        //////////////////////////////// TC-15 ////////////////////////////////
        WebDriver driver15 = new ChromeDriver();
        driver15.manage().window().maximize();
        WebDriverWait wait15 = new WebDriverWait(driver15, Duration.ofSeconds(10));

        try {
            LoginPage loginPage15 = new LoginPage(driver15);
            loginPage15.login("owner@hamya.com", "Abdo1234");

            wait15.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait15.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait15.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait15.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            String branchName = "Zero Price Branch " + System.currentTimeMillis() % 100000;

            dialog.findElement(By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"))
                    .sendKeys(branchName);

            dialog.findElement(By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"))
                    .sendKeys(Keys.chord(Keys.CONTROL, "a"), "0");

            dialog.findElement(By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"))
                    .sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);

            boolean dialogStillOpen = driver15.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;

            if (!dialogStillOpen)
                throw new AssertionError("Branch with session price 0 was added without any error message");

            String dialogText = driver15.findElement(By.cssSelector("[role='dialog']")).getText();
            System.out.println(dialogText);

            if (!dialogText.contains("رسوم الجلسة يجب"))
                throw new AssertionError("No error message is displayed for session price 0");

            System.out.println("TC-15 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-15 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-15 ERROR: " + e.getMessage());
        } finally {
            driver15.quit();
        }
        //////////////////////////////// TC-16 ////////////////////////////////
        WebDriver driver16 = new ChromeDriver();
        driver16.manage().window().maximize();
        WebDriverWait wait16 = new WebDriverWait(driver16, Duration.ofSeconds(10));

        try {
            LoginPage loginPage16 = new LoginPage(driver16);
            loginPage16.login("owner@hamya.com", "Abdo1234");

            wait16.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait16.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait16.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait16.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            String branchName = "B255" + "X".repeat(251);

            dialog.findElement(By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"))
                    .sendKeys(branchName);

            dialog.findElement(By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"))
                    .sendKeys(Keys.chord(Keys.CONTROL, "a"), "50");

            dialog.findElement(By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"))
                    .sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();
            wait16.until(ExpectedConditions.invisibilityOf(dialog));

            wait16.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "B255"));

            String tableText = driver16.findElement(By.tagName("table")).getText();

            if (!tableText.contains("B255"))
                throw new AssertionError("Branch with 255 characters should be added");

            System.out.println("TC-16 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-16 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-16 ERROR: " + e.getMessage());
        } finally {
            driver16.quit();
        }
        //////////////////////////////// TC-17 ////////////////////////////////
        WebDriver driver17 = new ChromeDriver();
        driver17.manage().window().maximize();
        WebDriverWait wait17 = new WebDriverWait(driver17, Duration.ofSeconds(10));

        try {
            LoginPage loginPage17 = new LoginPage(driver17);
            loginPage17.login("owner@hamya.com", "Abdo1234");

            wait17.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait17.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait17.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait17.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            dialog.findElement(By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"))
                    .sendKeys("Empty Price Branch");

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);

            dialog.findElement(By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"))
                    .sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);
            boolean dialogStillOpen = driver17.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;
            if (!dialogStillOpen)
                throw new AssertionError("Dialog closed: branch was added with an empty session price");

            String dialogText = driver17.findElement(By.cssSelector("[role='dialog']")).getText();
            System.out.println(dialogText);

            boolean errorShown = dialogText.contains("رسوم الجلسة يجب")
                    || dialogText.contains("مطلوب");

            if (!errorShown)
                throw new AssertionError("No validation message is displayed for the empty session price");

            System.out.println("TC-17 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-17 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-17 ERROR: " + e.getMessage());
        } finally {
            driver17.quit();
        }
        //////////////////////////////// TC-18 ////////////////////////////////
        WebDriver driver18 = new ChromeDriver();
        driver18.manage().window().maximize();
        WebDriverWait wait18 = new WebDriverWait(driver18, Duration.ofSeconds(10));

        try {
            LoginPage loginPage18 = new LoginPage(driver18);
            loginPage18.login("owner@hamya.com", "Abdo1234");

            wait18.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait18.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait18.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait18.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            dialog.findElement(By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"))
                    .sendKeys("Test Branch ABC");

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));
            priceInput.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
            priceInput.sendKeys("ABC");

            String priceValue = priceInput.getAttribute("value");
            System.out.println("Price field value: [" + priceValue + "]");

            if (priceValue != null && priceValue.toUpperCase().contains("ABC"))
                throw new AssertionError("Session Price field accepts letters");

            dialog.findElement(By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"))
                    .sendKeys("Cairo, Egypt");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();

            Thread.sleep(2000);

            boolean dialogStillOpen = driver18.findElements(
                    By.cssSelector("[role='dialog']")).size() > 0;
            if (!dialogStillOpen)
                throw new AssertionError("Dialog closed: branch was added with a non-numeric price");

            System.out.println("TC-18 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-18 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-18 ERROR: " + e.getMessage());
        } finally {
            driver18.quit();
        }
        //////////////////////////////// TC-19 ////////////////////////////////
        WebDriver driver19 = new ChromeDriver();
        driver19.manage().window().maximize();
        WebDriverWait wait19 = new WebDriverWait(driver19, Duration.ofSeconds(10));

        try {
            LoginPage loginPage19 = new LoginPage(driver19);
            loginPage19.login("owner@hamya.com", "Abdo1234");

            wait19.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait19.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait19.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait19.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            WebElement priceInput = dialog.findElement(
                    By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"));

            String priceValue = priceInput.getAttribute("value");
            System.out.println("Default session price: [" + priceValue + "]");

            if (priceValue == null || priceValue.isEmpty())
                throw new AssertionError("Session Price field has no default value");
            if (!priceValue.equals("30"))
                throw new AssertionError("Default session price should be 30 but was " + priceValue);

            System.out.println("TC-19 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-19 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-19 ERROR: " + e.getMessage());
        } finally {
            driver19.quit();
        }
        //////////////////////////////// TC-20 ////////////////////////////////
        WebDriver driver20 = new ChromeDriver();
        driver20.manage().window().maximize();
        WebDriverWait wait20 = new WebDriverWait(driver20, Duration.ofSeconds(10));

        try {
            LoginPage loginPage20 = new LoginPage(driver20);
            loginPage20.login("owner@hamya.com", "Abdo1234");

            wait20.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait20.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));

            wait20.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'إضافة فرع')]"))).click();

            WebElement dialog = wait20.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            String branchName = "New Cairo Branch " + System.currentTimeMillis() % 100000;

            dialog.findElement(By.xpath(".//label[contains(.,'اسم الفرع')]/following::input[1]"))
                    .sendKeys(branchName);

            dialog.findElement(By.xpath(".//label[contains(.,'رسوم الجلسة')]/following::input[1]"))
                    .sendKeys(Keys.chord(Keys.CONTROL, "a"), "50");

            dialog.findElement(By.xpath(".//label[contains(.,'العنوان')]/following::textarea[1]"))
                    .sendKeys("Cairo");

            dialog.findElement(By.xpath(".//button[normalize-space()='إضافة']")).click();
            wait20.until(ExpectedConditions.invisibilityOf(dialog));

            wait20.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "New Cairo Branch"));

            String tableText = driver20.findElement(By.tagName("table")).getText();
            System.out.println(tableText);

            if (!tableText.contains(branchName))
                throw new AssertionError("Branch name with spaces should be added: " + branchName);

            System.out.println("TC-20 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-20 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-20 ERROR: " + e.getMessage());
        } finally {
            driver20.quit();
        }

        

    }
}
