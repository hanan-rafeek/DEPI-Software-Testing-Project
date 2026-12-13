
package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class EmployeesTest {

    static WebDriver driver;
    static WebDriverWait wait;

    static String url = "https://co-workspace.tech";
    static String owner = "qa.owner.h01@example.com";
    static String cashier = "qa.cashier.h01@example.com";
    static String cashierPassword = "password1";

    static int passed = 0, failed = 0;

    static By link = By.cssSelector("aside a[href='/employees']");
    static By dialog = By.cssSelector("[role='dialog']");
    static By role = By.xpath("(//*[@role='dialog']//select)[1]");
    static By branch = By.xpath("(//*[@role='dialog']//select)[2]");

    public static void main(String[] args) {

        run("TC-16", EmployeesTest::TC16);
        run("TC-17", EmployeesTest::TC17);
        run("TC-18", EmployeesTest::TC18);
        run("TC-19", EmployeesTest::TC19);
        run("TC-20", EmployeesTest::TC20);

        System.out.println("====================");
        System.out.println("Total Test Cases: 5");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    static WebElement find(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    static void pause() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void highlight(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});" +
                        "arguments[0].style.outline='3px solid red';", element);
        pause();
    }

    static boolean check(String field, String actual, String expected) {
        System.out.println(field);
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);
        return actual.equals(expected);
    }

    static void run(String id, Runnable test) {
        System.out.println("\nStarting " + id);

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
                driver.quit();
                driver = null;
            }
        }
    }

    static void login(String email, String password, String userRole) {
        driver.get(url + "/login");

        find(By.cssSelector("input[type='email']")).sendKeys(email);
        find(By.cssSelector("input[type='password']")).sendKeys(password);
        find(By.xpath("//button[contains(.,'تسجيل الدخول')]")).click();

        find(By.xpath("//aside//span[normalize-space()='"
                + userRole + "']"));
    }

    static void openEmployees() {
        login(owner, "password", "مالك");
        find(link).click();
        wait.until(ExpectedConditions.urlToBe(url + "/employees"));
        find(By.cssSelector("main table"));
    }

    static WebElement row(String name) {
        return find(By.xpath("//main//table//tr[.//p[text()='"
                + name + "']]"));
    }

    static void edit(String name) {
        row(name).findElement(By.cssSelector("button[title='تعديل']")).click();
        find(dialog);
    }

    static String getBranch() {
        return row("QA Cashier - H")
                .findElements(By.tagName("td")).get(2).getText();
    }

    static void verify(boolean result) {
        if (!result)
            throw new AssertionError("Expected and Actual do not match");
    }

    // TC-16: View employees list
    static void TC16() {
        openEmployees();

        highlight(find(By.cssSelector("main table")));

        verify(check("Page title",
                find(By.cssSelector("main h1")).getText(), "فريق العمل"));

        find(By.xpath("//button[contains(.,'إضافة موظف')]"));
        row("QA Owner - H");
        row("QA Cashier - H");
    }

    // TC-17: Verify employee information
    static void TC17() {
        openEmployees();

        verifyEmployee("QA Owner - H", owner,
                "مالك", "جميع الفروع", "١١ ديسمبر ٢٠٢٦");

        verifyEmployee("QA Cashier - H", cashier,
                "كاشير", "QA Branch 01", "١٢ ديسمبر ٢٠٢٦");
    }

    static void verifyEmployee(String name, String email,
                               String userRole, String userBranch, String date) {

        WebElement employee = row(name);
        highlight(employee);

        var cells = employee.findElements(By.tagName("td"));
        var info = cells.get(0).findElements(By.tagName("p"));

        verify(check("Name", info.get(0).getText(), name)
                & check("Email", info.get(1).getText(), email)
                & check("Role", cells.get(1).getText(), userRole)
                & check("Branch", cells.get(2).getText(), userBranch)
                & check("Joining Date", cells.get(3).getText(), date));
    }

    // TC-18: Verify Owner role
    static void TC18() {
        openEmployees();
        edit("QA Owner - H");

        highlight(find(role));

        boolean before = check("Role before refresh",
                new Select(find(role)).getFirstSelectedOption().getText(),
                "مالك");

        driver.navigate().refresh();
        edit("QA Owner - H");

        highlight(find(role));

        boolean after = check("Role after refresh",
                new Select(find(role)).getFirstSelectedOption().getText(),
                "مالك");

        verify(before && after);
    }

    // TC-19: Update Cashier branch
    static void TC19() {
        openEmployees();

        verify(check("Initial branch", getBranch(), "QA Branch 01"));

        edit("QA Cashier - H");

        // Select the existing Cashier role
        new Select(find(role)).selectByVisibleText("cashier");
        highlight(find(role));

        new Select(find(branch)).selectByVisibleText("QA Branch 02");
        highlight(find(branch));

        find(By.cssSelector("[role='dialog'] input[type='password']")).clear();
        find(By.xpath("//button[text()='حفظ التعديلات']")).click();

        find(By.xpath("//*[normalize-space()='تم تعديل بيانات الموظف']"));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(dialog));

        boolean before = check("Branch after save",
                getBranch(), "QA Branch 02");

        highlight(row("QA Cashier - H"));

        driver.navigate().refresh();

        boolean after = check("Branch after refresh",
                getBranch(), "QA Branch 02");

        highlight(row("QA Cashier - H"));

        verify(before && after);
    }

    // TC-20: Cashier access restriction
    static void TC20() {
        login(cashier, cashierPassword, "كاشير");

        boolean hidden = check("Employees link",
                String.valueOf(driver.findElements(link)
                        .stream().anyMatch(WebElement::isDisplayed)), "false");

        highlight(find(By.cssSelector("aside nav")));

        driver.get(url + "/employees");

        WebElement message = find(
                By.xpath("//*[normalize-space()='ليس لديك صلاحية']"));

        highlight(message);

        verify(hidden & check("Direct access",
                message.getText(), "ليس لديك صلاحية"));
    }
}
