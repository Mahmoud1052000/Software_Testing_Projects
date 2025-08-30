import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

public class Register_Page {
    WebDriver driver; // declared at class level

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();   // initialise
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.nopcommerce.com/en/register?returnUrl=%2Fen%2Fget-started");
// load registration page
    }

    @AfterClass
    public void closing() {
        if (driver != null) {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.quit();
        }
    }
    @Test
    public void welcome() {
        System.out.println("Welcome in our signup page");
        /*driver.findElement(By.cssSelector("svg[width='38'][height='38']")).click();
        driver.findElement(By.cssSelector("span.navigation-top-menu-label")).click();*/
        driver.findElement(By.xpath("//input[@name=\"FirstName\"]")).sendKeys("Mahmoud");
        driver.findElement(By.id("LastName")).sendKeys("Abdelmo3ty");
        driver.findElement(By.id("Email")).sendKeys("Mm1052000@gmail.com");
        driver.findElement(By.id("ConfirmEmail")).sendKeys("Mm1052000@gmail.com");
        driver.findElement(By.id("Username")).sendKeys("Mo33ty11");
        driver.findElement(By.cssSelector("select[ name=\"CountryId\"]")).click();
        driver.findElement(By.xpath("//option[@value=\"237\"]")).click();
        Select timeZoneId = new Select(driver.findElement(By.name("TimeZoneId")));
        timeZoneId.selectByIndex(0);
        driver.findElement(By.id("Password")).sendKeys("ShimaaIsmail@1");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("ShimaaIsmail@1");
        // Select mcq_text= new Select( driver.findElement(By.id("Details_CompanyRoleId")));
        //mcq_text.selectByIndex(3);
        Select company_prim = new Select(driver.findElement(By.id("Details_CompanyIndustryId")));
        company_prim.selectByIndex(4);
        //Select Company_size = new Select(driver.findElement(By.id("Details_CompanySizeId")));
        //Company_size.selectByIndex(1);
        //driver.findElement(By.id("Details_CompanyWebsiteUrl")).sendKeys("Mo33ty.com");
        driver.findElement(By.id("register-button")).click();
    }
}
