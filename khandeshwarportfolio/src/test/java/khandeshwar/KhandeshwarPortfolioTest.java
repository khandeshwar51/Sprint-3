package khandeshwar;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class KhandeshwarPortfolioTest {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test(priority = 1)
    public void testCustomLogin() throws InterruptedException {
        String url = new File("src/main/resources/custom-login.html").toURI().toString();
        driver.get(url);
        Thread.sleep(1000);

        // text and keys
        WebElement user = driver.findElement(By.id("username"));
        user.sendKeys("khandeshwar@khandeshwar51.in");
        Thread.sleep(1000);
        user.sendKeys(Keys.TAB);

        WebElement pass = driver.findElement(By.id("password"));
        pass.sendKeys("Khandeshwar@123");
        Thread.sleep(1000);

        // checkbox and click
        WebElement checkbox = driver.findElement(By.id("rememberMe"));
        checkbox.click();
        Assert.assertTrue(checkbox.isSelected());
        Thread.sleep(1000);

        // button and click
        driver.findElement(By.id("loginBtn")).click();
        Thread.sleep(1000);

        String status = driver.findElement(By.id("status")).getText();
        Assert.assertEquals(status, "Login successful");
    }

    @Test(priority = 2)
    public void testWindows() throws InterruptedException {
        String mainWindow = driver.getWindowHandle();
        driver.findElement(By.id("portalLink")).click();
        Thread.sleep(2500);

        for (String win : driver.getWindowHandles()) {
            if (!win.equals(mainWindow)) {
                driver.switchTo().window(win);
            }
        }
        Assert.assertTrue(driver.getTitle().contains("Khandeshwar"));
        Thread.sleep(1500);
    }

    @Test(priority = 3)
    public void testNavigationAndForm() throws InterruptedException {
        // navigation
        driver.navigate().to("https://khandeshwar51.netlify.app/projects");
        Assert.assertTrue(driver.getCurrentUrl().contains("projects"));
        Thread.sleep(1500);

        driver.navigate().back();
        Thread.sleep(1500);
        driver.navigate().forward();
        Thread.sleep(1500);
        driver.navigate().to("https://khandeshwar51.netlify.app/contact");
        Thread.sleep(1500);
        driver.navigate().refresh();
        Thread.sleep(2000);

        // text input on contact page
        WebElement nameBox = driver.findElement(By.cssSelector("form input:not([type='hidden'])"));
        nameBox.sendKeys("Khandeshwar");
        Thread.sleep(1500);
        Assert.assertEquals(nameBox.getDomProperty("value"), "Khandeshwar");
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(1500);
        driver.quit();
    }
}
