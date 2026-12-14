package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumNetworkConditions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ViewBranchesTest {
    public static void main(String[] args) throws InterruptedException {
        //////////////////////////////// TC-01 ////////////////////////////////
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            LoginPage loginPage = new LoginPage(driver);
            loginPage.login("owner@hamya.com", "Abdo1234");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            WebElement table = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.tagName("table")));

            boolean tableShown = table.isDisplayed();
            String tableText = table.getText();
            System.out.println(tableText);

            if (!tableShown) throw new AssertionError("Branches table is not displayed");
            if (!tableText.contains("A1")) throw new AssertionError("A1 branch not found");
            if (!tableText.contains("30")) throw new AssertionError("A1 session price should be 30");

            boolean statusShown = driver.findElements(
                    By.xpath("//tr[contains(.,'A1')]//*[contains(.,'نشط')]")).size() > 0;
            if (!statusShown) throw new AssertionError("Branch active status is not displayed");

            System.out.println("TC-01 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-01 FAILED: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("TC-01 ERROR: " + e.getMessage());


        } finally {
            driver.quit();
        }
        //////////////////////////////// TC-02 ////////////////////////////////
        WebDriver driver2 = new ChromeDriver();
        driver2.manage().window().maximize();
        WebDriverWait wait2 = new WebDriverWait(driver2, Duration.ofSeconds(20));

        try {
            LoginPage loginPage2 = new LoginPage(driver2);
            loginPage2.login("owner@hamya.com", "Abdo1234");

            wait2.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait2.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A1"));

            WebElement table2 = driver2.findElement(By.tagName("table"));

            boolean tableShown2 = table2.isDisplayed();
            String tableText2 = table2.getText();
            System.out.println(tableText2);

            if (!tableShown2) throw new AssertionError("Branches table is not displayed");
            if (!tableText2.contains("A1")) throw new AssertionError("Branch A1 should be displayed");
            if (!tableText2.contains("A2")) throw new AssertionError("Branch A2 should be displayed");
            if (tableText2.contains("B1")) throw new AssertionError("Branch B1 should NOT be displayed");
            if (tableText2.contains("B2")) throw new AssertionError("Branch B2 should NOT be displayed");

            System.out.println("TC-02 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-02 FAILED: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("TC-02 ERROR: " + e.getMessage());

        } finally {
            driver2.quit();
        }
        /////////////////////////////// TC-03 ////////////////////////////////
        WebDriver driver3 = new ChromeDriver();
        driver3.manage().window().maximize();
        WebDriverWait wait3 = new WebDriverWait(driver3, Duration.ofSeconds(20));

        try {
            LoginPage loginPage3 = new LoginPage(driver3);
            loginPage3.login("Cashier@hamza.com", "Cash1234");

            wait3.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='sessions']"))).click();

            wait3.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'جلسة جديدة')]"))).click();

            WebElement dialog = wait3.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector("[role='dialog']")));

            wait3.until(ExpectedConditions.textToBePresentInElement(dialog, "A1"));

            String dialogText = dialog.getText();
            System.out.println(dialogText);

            if (!dialog.isDisplayed()) throw new AssertionError("Start Session dialog is not displayed");
            if (!dialogText.contains("A1")) throw new AssertionError("Branch A1 should be in branch selector");
            if (!dialogText.contains("A2")) throw new AssertionError("Branch A2 should be in branch selector");

            System.out.println("TC-03 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-03 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-03 ERROR: " + e.getMessage());
        } finally {
            driver3.quit();
        }
        //////////////////////////////// TC-04 ////////////////////////////////
        WebDriver driver4 = new ChromeDriver();
        driver4.manage().window().maximize();
        WebDriverWait wait4 = new WebDriverWait(driver4, Duration.ofSeconds(20));

        try {
            LoginPage loginPage4 = new LoginPage(driver4);
            loginPage4.login("empty@hamza.com", "Abdo1234");

            wait4.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait4.until(ExpectedConditions.urlContains("branches"));
            wait4.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "إجمالي الفروع"));
            Thread.sleep(2000);

            String pageText = driver4.findElement(By.tagName("body")).getText();
            System.out.println(pageText);

            if (!pageText.contains("لا توجد فروع مسجلة حتى الآن"))
                throw new AssertionError("Empty branches message is not displayed");
            if (!pageText.contains("0 نتيجة"))
                throw new AssertionError("Results count should be 0");
            if (pageText.contains("Branch A1"))
                throw new AssertionError("No branches should be displayed");

        } catch (AssertionError e) {
            System.out.println("TC-04 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-04 ERROR: " + e.getMessage());
        } finally {
            driver4.quit();
        }
        //////////////////////////////// TC-05 ////////////////////////////////
        WebDriver driver5 = new ChromeDriver();
        driver5.manage().window().maximize();
        WebDriverWait wait5 = new WebDriverWait(driver5, Duration.ofSeconds(20));

        try {
            LoginPage loginPage5 = new LoginPage(driver5);
            loginPage5.login("owner@hamya.com", "Abdo1234");

            wait5.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait5.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A3"));

            WebElement a3Row = driver5.findElement(By.xpath("//tr[contains(.,'A3')]"));
            String a3Text = a3Row.getText();
            System.out.println(a3Text);

            if (!a3Row.isDisplayed()) throw new AssertionError("Branch A3 is not displayed");
            if (!a3Text.contains("50")) throw new AssertionError("A3 session price should be 50");
            if (!a3Text.contains("\n0\n")) throw new AssertionError("A3 should have 0 tables");

            System.out.println("TC-05 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-05 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-05 ERROR: " + e.getMessage());
        } finally {
            driver5.quit();
        }
        //////////////////////////////// TC-06 ////////////////////////////////
        WebDriver driver6 = new ChromeDriver();
        driver6.manage().window().maximize();
        WebDriverWait wait6 = new WebDriverWait(driver6, Duration.ofSeconds(20));

        try {
            LoginPage loginPage6 = new LoginPage(driver6);
            loginPage6.login("Cashier@hamza.com", "Cash1234");

            wait6.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='sessions']")));

            boolean branchesLinkShown = driver6.findElements(
                    By.cssSelector("a[href*='branches']")).size() > 0;

            driver6.get("https://co-workspace.tech/branches");
            Thread.sleep(3000);

            String currentUrl = driver6.getCurrentUrl();
            String pageText = driver6.findElement(By.tagName("body")).getText();
            System.out.println("Current URL: " + currentUrl);
            System.out.println(pageText);

            if (branchesLinkShown)
                throw new AssertionError("Branches link should NOT be in cashier sidebar");
            if (pageText.contains("Branch A1") || pageText.contains("إجمالي الفروع"))
                throw new AssertionError("Cashier should NOT see the branches list");

            System.out.println("TC-06 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-06 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-06 ERROR: " + e.getMessage());
        } finally {
            driver6.quit();
        }
        //////////////////////////////// TC-07 ////////////////////////////////
        WebDriver driver7 = new ChromeDriver();
        driver7.manage().window().maximize();
        WebDriverWait wait7 = new WebDriverWait(driver7, Duration.ofSeconds(20));

        try {
            LoginPage loginPage7 = new LoginPage(driver7);
            loginPage7.login("owner@hamya.com", "Abdo1234");

            wait7.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait7.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A1"));

            String tableText = driver7.findElement(By.tagName("table")).getText();
            System.out.println(tableText);

            if (!tableText.contains("A1")) throw new AssertionError("Owner should see Branch A1");
            if (!tableText.contains("A2")) throw new AssertionError("Owner should see Branch A2");

            System.out.println("TC-07 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-07 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-07 ERROR: " + e.getMessage());
        } finally {
            driver7.quit();
        }
        //////////////////////////////// TC-08 ////////////////////////////////
        WebDriver driver8 = new ChromeDriver();
        driver8.manage().window().maximize();
        WebDriverWait wait8 = new WebDriverWait(driver8, Duration.ofSeconds(10));

        try {
            LoginPage loginPage8 = new LoginPage(driver8);
            loginPage8.loginAsAdmin("admin@studylounge.com", "password");

            wait8.until(ExpectedConditions.urlContains("dashboard"));
            wait8.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("body"), "الفروع"));

            String pageText = driver8.findElement(By.tagName("body")).getText();
            System.out.println(pageText);
            if (!pageText.contains("الفروع"))
                throw new AssertionError("Branches count is not displayed on the dashboard");

            // 2) الأدمن مالوش لينك صفحة تفاصيل الفروع
            boolean branchesLinkShown = driver8.findElements(
                    By.cssSelector("a[href*='branches']")).size() > 0;
            if (branchesLinkShown)
                throw new AssertionError("Admin should NOT have access to branch details");

            System.out.println("TC-08 PASSED: Admin sees branches count only");

        } catch (AssertionError e) {
            System.out.println("TC-08 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-08 ERROR: " + e.getMessage());
            System.out.println("Current URL: " + driver8.getCurrentUrl());
        } finally {
            driver8.quit();
        }


        //////////////////////////////// TC-09 ////////////////////////////////
        WebDriver driver9 = new ChromeDriver();
        driver9.manage().window().maximize();
        WebDriverWait wait9 = new WebDriverWait(driver9, Duration.ofSeconds(20));

        try {
            LoginPage loginPage9 = new LoginPage(driver9);
            loginPage9.login("owner@hamya.com", "Abdo1234");

            wait9.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait9.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A1"));

            driver9.navigate().refresh(); // ← عمل Refresh للصفحة

            wait9.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A1"));

            String tableText = driver9.findElement(By.tagName("table")).getText();
            System.out.println(tableText);

            if (!tableText.contains("A1")) throw new AssertionError("Branch A1 should be displayed after refresh");
            if (!tableText.contains("A2")) throw new AssertionError("Branch A2 should be displayed after refresh");

            System.out.println("TC-09 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-09 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-09 ERROR: " + e.getMessage());
        } finally {
            driver9.quit();
        }
        //////////////////////////////// TC-10 ////////////////////////////////
        ChromeDriver driver10 = new ChromeDriver();
        driver10.manage().window().maximize();
        WebDriverWait wait10 = new WebDriverWait(driver10, Duration.ofSeconds(20));

        try {
            LoginPage loginPage10 = new LoginPage(driver10);
            loginPage10.login("owner@hamya.com", "Abdo1234");

            wait10.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("a[href*='branches']"))).click();

            wait10.until(ExpectedConditions.textToBePresentInElementLocated(
                    By.tagName("table"), "A1"));

            ChromiumNetworkConditions offline = new ChromiumNetworkConditions();
            offline.setOffline(true);
            driver10.setNetworkConditions(offline);

            driver10.navigate().refresh();
            Thread.sleep(3000);

            String pageText = driver10.findElement(By.tagName("body")).getText();
            System.out.println(pageText);

            if (!pageText.contains("ERR_INTERNET_DISCONNECTED"))
                throw new AssertionError("No internet connection message is not displayed");

            System.out.println("TC-10 PASSED");

        } catch (AssertionError e) {
            System.out.println("TC-10 FAILED: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("TC-10 ERROR: " + e.getMessage());
        } finally {
            driver10.quit();
        }








    }
}




