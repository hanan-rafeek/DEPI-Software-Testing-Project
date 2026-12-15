package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StartSessionTest {

    WebDriver driver;

    // 1. بيتنفذ أوتوماتيك قبل كل Test Case (فتح المتصفح وتسجيل الدخول والذهاب لصفحة الجلسات)
    @BeforeEach
    public void openBrowserAndGoToSessions() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://co-workspace.tech/login");
        Thread.sleep(2500);

        driver.findElement(By.cssSelector("input[placeholder='example@email.com']")).sendKeys("abdo@mhed.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Abdohamza#");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);

        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(2500);
    }

    // TC-8 (US-SESS-01): بدء جلسة جديدة بنجاح لزائر عابر على طاولة متاحة
    @Test
    @Order(1)
    public void tc_08_startSessionForWalkInVisitor() throws InterruptedException {
        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        driver.findElement(By.cssSelector("input[placeholder='مثال: زائر 1']")).sendKeys("زائر 1");
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(1500);

        boolean visitorAdded = driver.findElements(By.xpath("//tbody//td[contains(., 'زائر 1')]")).size() > 0;
        if (visitorAdded) {
            System.out.println("TC-8 Passed: Session started successfully for walk-in visitor!");
        } else {
            System.out.println("TC-8 Failed: Walk-in visitor session not found in table!");
        }
    }

    // TC-9 (US-SESS-01): بدء جلسة جديدة بنجاح لعميل مسجل على طاولة متاحة
    @Test
    @Order(2)
    public void tc_09_startSessionForRegisteredCustomer() throws InterruptedException {
        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        // فتح قائمة العملاء واختيار أول عميل مسجل
        driver.findElement(By.xpath("//div[@role='dialog']//div[contains(@class, 'fi-input')]")).click();
        Thread.sleep(500);
        driver.findElement(By.xpath("(//div[@role='dialog']//ul//li)[1]")).click();
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(1500);

        boolean modalClosed = driver.findElements(By.xpath("//div[@role='dialog']")).size() == 0;
        if (modalClosed) {
            System.out.println("TC-9 Passed: Session started successfully for registered customer!");
        } else {
            System.out.println("TC-9 Failed: Start session modal did not close!");
        }
    }

    @Test
    @Order(3)
    public void tc_10_verifyDefaultBranchSessionPrice() throws InterruptedException {
        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        driver.findElement(By.cssSelector("input[placeholder='مثال: زائر 1']")).sendKeys("زائر سعر");
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(3500);

        // الانتقال لصفحة الجلسات لضمان وجود الجدول وفتح تفاصيل الجلسة الخاصة بـ "زائر سعر"
        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(2000);

        driver.findElement(By.xpath("//tr[contains(., 'زائر سعر')]//td[1]")).click();
        Thread.sleep(2000);

        boolean hasDefaultRate = driver.findElements(By.xpath("//*[contains(text(), '30')]")).size() > 0;
        if (hasDefaultRate) {
            System.out.println("TC-10 Passed: Default branch session rate (30 EGP) was applied automatically!");
        } else {
            System.out.println("TC-10 Failed: Default branch session rate (30 EGP) was not found!");
        }

    }

    // TC-11 (US-SESS-01): التحقق من تحديث عداد "الجلسات النشطة" فوراً بعد بدء جلسة جديدة
    @Test
    @Order(4)
    public void tc_11_verifyActiveSessionsCounterUpdatesImmediately() throws InterruptedException {
        int sessionsBefore = driver.findElements(By.xpath("//tbody//tr[contains(@class, 'cursor-pointer')]")).size();

        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        driver.findElement(By.cssSelector("input[placeholder='مثال: زائر 1']")).sendKeys("زائر عداد");
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(1500);

        int sessionsAfter = driver.findElements(By.xpath("//tbody//tr[contains(@class, 'cursor-pointer')]")).size();

        if (sessionsAfter == sessionsBefore + 1) {
            System.out.println("TC-11 Passed: Active sessions updated immediately from " + sessionsBefore + " to " + sessionsAfter + "!");
        } else {
            System.out.println("TC-11 Failed: Active sessions count did not increase by 1!");
        }
    }

    // TC-12 (US-SESS-01): التحقق من ربط الجلسة الجديدة تلقائياً بالوردية النشطة للكاشير (shift_id)
    @Test
    @Order(5)
    public void tc_12_verifySessionAssignedToActiveShift() throws InterruptedException {
        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        driver.findElement(By.cssSelector("input[placeholder='مثال: زائر 1']")).sendKeys("زائر وردية");
        Thread.sleep(500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(1500);

        // الذهاب لصفحة الورديات وفتح الوردية النشطة للتأكد من وجود الجلسة بداخلها
        driver.get("https://co-workspace.tech/shifts");
        Thread.sleep(2500);

        driver.findElement(By.xpath("(//tbody//tr)[1]")).click();
        Thread.sleep(1500);

        boolean linkedToShift = driver.findElements(By.xpath("//*[contains(., 'زائر وردية')]")).size() > 0;
        if (linkedToShift) {
            System.out.println("TC-12 Passed: New session automatically linked to active shift!");
        } else {
            System.out.println("TC-12 Failed: Session not found under active shift!");
        }
    }

    // TC-13 (US-SESS-01): منع حجز طاولة مشغولة بالفعل (عدم ظهورها في قائمة الطاولات المتاحة)
    @Test
    @Order(6)
    public void tc_13_preventBookingOccupiedTable() throws InterruptedException {
        String occupiedTableName = driver.findElement(By.xpath("(//tbody//tr)[1]//td[2]//span")).getText().trim();

        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        boolean occupiedFound = false;

        for (WebElement option : tableSelect.getOptions()) {
            if (option.getText().trim().equals(occupiedTableName)) {
                occupiedFound = true;
                break;
            }
        }

        if (!occupiedFound) {
            System.out.println("TC-13 Passed: Occupied table '" + occupiedTableName + "' cannot be booked again!");
        } else {
            System.out.println("TC-13 Failed: Occupied table appeared in dropdown!");
        }
    }

    // TC-14 (US-SESS-01): منع بدء جلسة بدون تحديد العميل أو اسم الزائر
    @Test
    @Order(7)
    public void tc_14_preventStartSessionWithoutCustomerOrVisitor() throws InterruptedException {
        driver.findElement(By.cssSelector("button.fi-btn-primary")).click();
        Thread.sleep(1000);

        Select branchSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[1]")));
        branchSelect.selectByIndex(1);
        Thread.sleep(1000);

        Select tableSelect = new Select(driver.findElement(By.xpath("(//div[@role='dialog']//select)[2]")));
        tableSelect.selectByIndex(1);
        Thread.sleep(500);

        WebElement startBtn = driver.findElement(
                By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]"));

        if (!startBtn.isEnabled()) {
            System.out.println("TC-14 Passed: 'Start Session' button stays disabled without customer or visitor name!");
        } else {
            System.out.println("TC-14 Failed: Button should stay disabled!");
        }
    }

    // TC-15 (US-SESS-01): منع بدء جلسة عند عدم وجود وردية نشطة مفتوحة للكاشير
    @Test
    @Order(8)
    public void tc_15_preventStartSessionWithoutOpenShift() throws InterruptedException {
        // الدخول بحساب كاشير معندوش وردية مفتوحة
        driver.get("https://co-workspace.tech/login");
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("input[placeholder='example@email.com']")).sendKeys("mahmod@mhed.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("12345678");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);

        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(2500);

        boolean canStartWithoutShift = driver.findElements(By.cssSelector("button.fi-btn-primary")).size() > 0
                && driver.findElement(By.cssSelector("button.fi-btn-primary")).isEnabled();

        if (!canStartWithoutShift) {
            System.out.println("TC-15 Passed: System prevented starting a session without an active open shift!");
        } else {
            System.out.println("TC-15 Failed: User without open shift can still start a session!");
        }
    }

    // TC-16 (US-SESS-01): فتح نافذة "فتح جلسة" مباشرة عند الضغط على طاولة خضراء متاحة في الداشبورد
    @Test
    @Order(9)
    public void tc_16_openStartSessionModalFromDashboardGreenTable() throws InterruptedException {
        driver.get("https://co-workspace.tech");
        Thread.sleep(3000);

        // الضغط على أول طاولة خضراء متاحة في الداشبورد
        driver.findElement(By.xpath("(//*[contains(@class,'bg-emerald') or contains(@class,'bg-green') or contains(@*[name()='wire:click'],'openStartSession')])[1]")).click();
        Thread.sleep(1500);

        boolean modalOpened = driver.findElements(By.xpath("//div[@role='dialog']")).size() > 0;
        if (modalOpened) {
            System.out.println("TC-16 Passed: Clicking green table on Dashboard opened 'فتح جلسة' modal directly!");
        } else {
            System.out.println("TC-16 Failed: Start session modal did not open from Dashboard!");
        }
    }

    // TC-17 (US-SESS-01): منع بدء جلسة لحساب لا يمتلك صلاحية create sessions
    @Test
    @Order(10)
    public void tc_17_preventStartSessionWithoutPermission() throws InterruptedException {
        driver.get("https://co-workspace.tech/login");
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("input[placeholder='example@email.com']")).sendKeys("mahmod@mhed.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("12345678");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(3000);

        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(2500);

        boolean hasCreateButton = driver.findElements(By.cssSelector("button.fi-btn-primary")).size() > 0;
        if (!hasCreateButton) {
            System.out.println("TC-17 Passed: Start session button is hidden for user without create sessions permission!");
        } else {
            System.out.println("TC-17 Failed: Unauthorized user can still see start session button!");
        }
    }

    // بيتنفذ أوتوماتيك بعد كل Test Case (قفل المتصفح)
    @AfterEach
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(500);
        if (driver != null) {
            driver.quit();
        }
    }
}
