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

import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TableDeletionTest {

    WebDriver driver;

    // 1. بيتنفذ أوتوماتيك قبل كل Test Case (فتح المتصفح وتسجيل الدخول بحساب المالك)
    @BeforeEach
    public void openBrowserAndLoginAsOwner() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://co-workspace.tech/login");
        Thread.sleep(6000);

        driver.findElement(By.cssSelector("input[placeholder='example@email.com']")).sendKeys("abdo@mhed.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("Abdohamza#");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(7000);

        driver.get("https://co-workspace.tech/branches");
        Thread.sleep(7000);
    }

    // TC-1 (TC-TABL-03-01): حذف طاولة فارغة بنجاح من القاعة وتحديث العدد
    @Test
    @Order(1)
    public void tc_01_deleteAvailableTableSuccessfully() throws InterruptedException {
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        int tablesBefore = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف']")).size();

        // الضغط على أيقونة الحذف بجانب الطاولة الفارغة
        driver.findElement(By.xpath("(//div[@role='dialog']//button[@title='حذف' and not(@disabled)])[1]")).click();
        Thread.sleep(1000);

        // تأكيد عملية الحذف
        driver.findElement(By.xpath("//button[contains(@class, 'fi-btn-danger')]")).click();
        Thread.sleep(2000);

        int tablesAfter = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف']")).size();

        if (tablesAfter == tablesBefore - 1) {
            System.out.println("TC-1 Passed: Empty table deleted and total count updated!");
        } else {
            System.out.println("TC-1 Failed: Table count did not decrease!");
        }
    }

    // TC-2 (TC-TABL-03-02): التحقق من ظهور رسالة الخطأ المطلوبة عند محاولة حذف طاولة مشغولة (يكشف BUG-TABL-03-01)
    @Test
    @Order(2)
    public void tc_02_rejectOccupiedTableDeletionWithRequiredMessage() throws InterruptedException {
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        // محاولة الضغط على زر الحذف للطاولة المشغولة والتحقق من ظهور رسالة الخطأ المطلوبة في الشيت
        List<WebElement> enabledOccupiedDeleteBtns = driver.findElements(
                By.xpath("//div[@role='dialog']//tr[contains(.,'مشغولة')]//button[@title='حذف' and not(@disabled)]")
        );

        if (enabledOccupiedDeleteBtns.size() > 0) {
            enabledOccupiedDeleteBtns.get(0).click();
            Thread.sleep(1500);

            boolean errorShown = driver.findElements(By.xpath("//*[contains(text(),'لا يمكن حذف طاولة مرتبطة بجلسة مفتوحة')]")).size() > 0;
            if (errorShown) {
                System.out.println("TC-2 Passed: Required rejection message displayed!");
            } else {
                System.out.println("TC-2 Failed (BUG-TABL-03-01): Required rejection message was not displayed!");
            }
        } else {
            System.out.println("TC-2 Failed (BUG-TABL-03-01): Delete icon is disabled in the UI, preventing clicks and not displaying the required validation message!");
        }
    }

    // TC-3 (TC-TABL-03-03): التأكد من بقاء الطاولة المشغولة والجلسة النشطة دون تأثر عند محاولة الحذف
    @Test
    @Order(3)
    public void tc_03_occupiedTableAndSessionRemainIntact() throws InterruptedException {
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        int occupiedTablesBefore = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and @disabled]")).size();

        // الذهاب لصفحة الجلسات للتأكد من استمرار الجلسة النشطة بدون انقطاع
        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(5000);

        boolean activeSessionRunning = driver.findElements(By.xpath("//tbody//tr")).size() > 0;

        // العودة للفروع والتأكد إن الطاولة المشغولة لسه موجودة في القاعة
        driver.get("https://co-workspace.tech/branches");
        Thread.sleep(6000);
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        int occupiedTablesAfter = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and @disabled]")).size();

        if (occupiedTablesBefore > 0 && occupiedTablesBefore == occupiedTablesAfter && activeSessionRunning) {
            System.out.println("TC-3 Passed: Occupied table remained in the hall list and active session continued running normally!");
        } else {
            System.out.println("TC-3 Failed: Occupied table or active session was affected!");
        }
    }

    // TC-4 (TC-TABL-03-04): حذف طاولة فارغة كان عليها جلسات سابقة مغلقة مع بقاء سجل الجلسات المغلقة
    @Test
    @Order(4)
    public void tc_04_deleteTableWithPastClosedSessions() throws InterruptedException {
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        int tablesBefore = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف']")).size();

        // الضغط على أيقونة الحذف للطاولة الفارغة وتأكيد الحذف
        driver.findElement(By.xpath("(//div[@role='dialog']//button[@title='حذف' and not(@disabled)])[1]")).click();
        Thread.sleep(1000);

        driver.findElement(By.xpath("//button[contains(@class, 'fi-btn-danger')]")).click();
        Thread.sleep(2000);

        int tablesAfter = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف']")).size();

        if (tablesAfter == tablesBefore - 1) {
            System.out.println("TC-4 Passed: Empty table with past closed sessions deleted successfully!");
        } else {
            System.out.println("TC-4 Failed: Table was not deleted!");
        }
    }

    // TC-5 (TC-TABL-03-05): إلغاء عملية حذف طاولة فارغة من رسالة التأكيد
    @Test
    @Order(5)
    public void tc_05_cancelTableDeletionFromConfirmation() throws InterruptedException {
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        int tablesBefore = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and not(@disabled)]")).size();

        // الضغط على أيقونة الحذف بجانب الطاولة الفارغة
        driver.findElement(By.xpath("(//div[@role='dialog']//button[@title='حذف' and not(@disabled)])[1]")).click();
        Thread.sleep(1000);

        // الضغط على "إلغاء" في رسالة التأكيد
        driver.findElement(By.xpath("//button[contains(@class, 'fi-btn-secondary')]")).click();
        Thread.sleep(1000);

        int tablesAfter = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and not(@disabled)]")).size();

        if (tablesBefore == tablesAfter) {
            System.out.println("TC-5 Passed: Confirmation dialog closed and empty table remained in the hall list!");
        } else {
            System.out.println("TC-5 Failed: Table was deleted despite clicking cancel!");
        }
    }

    // TC-6 (TC-TABL-03-06): التحقق من تفعيل زر الحذف وحذف الطاولة بمجرد إغلاق الجلسة النشطة عليها

    @Test
    @Order(6)
    public void tc_06_enableDeleteButtonAndDeleteAfterClosingSession() throws InterruptedException {
        // 1. نعد كام طاولة متاحة (زر الحذف شغال) موجودة قبل قفل الجلسة
        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);
        int enabledBefore = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and not(@disabled)]")).size();

        // 2. نروح صفحة الجلسات ونقفل أول جلسة مفتوحة
        driver.get("https://co-workspace.tech/sessions");
        Thread.sleep(5000);

        driver.findElement(By.xpath("(//tbody//tr)[1]")).click();
        Thread.sleep(2000);

        driver.findElement(By.cssSelector("button.fi-btn-primary.w-full")).click();
        Thread.sleep(1500);

        driver.findElement(By.xpath("//div[@role='dialog']//button[contains(@class, 'fi-btn-primary')]")).click();
        Thread.sleep(3000);

        // 3. نرجع صفحة الفروع ونحذف الطاولة اللي اتحررت
        driver.get("https://co-workspace.tech/branches");
        Thread.sleep(5000);

        driver.findElement(By.cssSelector("button.bg-sand\\/70")).click();
        Thread.sleep(2000);

        driver.findElement(By.xpath("(//div[@role='dialog']//button[@title='حذف' and not(@disabled)])[1]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//button[contains(@class, 'fi-btn-danger')]")).click();
        Thread.sleep(2000);

        int enabledAfterDelete = driver.findElements(By.xpath("//div[@role='dialog']//button[@title='حذف' and not(@disabled)]")).size();

        if (enabledAfterDelete == enabledBefore) {
            System.out.println("TC-6 Passed: Table became available after closing session and was deleted!");
        } else {
            System.out.println("TC-6 Failed: Table deletion after closing session failed!");
        }
    }

    // TC-7 (TC-TABL-03-07): التحقق من إخفاء/تعطيل إدارة وحذف الطاولات لحساب كاشير لا يمتلك الصلاحية
    @Test
    @Order(7)
    public void tc_07_verifyNoManageTablesPermissionForCashier() throws InterruptedException {
        // تسجيل الدخول بحساب الكاشير
        driver.get("https://co-workspace.tech/login");
        Thread.sleep(4000);

        driver.findElement(By.cssSelector("input[placeholder='example@email.com']")).sendKeys("mahmod@mhed.com");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("12345678");
        driver.findElement(By.cssSelector("button[type='submit']")).click();
        Thread.sleep(6000);

        // محاولة فتح صفحة الفروع والتحقق من عدم وجود أيقونات إدارة أو حذف الطاولات
        driver.get("https://co-workspace.tech/branches");
        Thread.sleep(5000);

        boolean canManageTables = driver.findElements(By.cssSelector("button.bg-sand\\/70")).size() > 0;

        if (!canManageTables) {
            System.out.println("TC-7 Passed: Table management and deletion options are hidden for cashier!");
        } else {
            System.out.println("TC-7 Failed: Unauthorized user can still access manage tables!");
        }
    }

    // بيتنفذ أوتوماتيك بعد كل Test Case (قفل المتصفح)
    @AfterEach
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(2000);
        if (driver != null) {
            driver.quit();
        }
    }
}
