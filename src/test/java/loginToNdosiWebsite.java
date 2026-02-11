import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;


public class loginToNdosiWebsite {

    WebDriver driver;

    @Test
    public void loginWithValidDetails() {

        driver = new EdgeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        driver.findElement(By.id("login-email")).sendKeys("Dayne@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("@11712066");
        driver.findElement(By.id("login-submit")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Long.parseLong("10")));

        String expectedURL = "https://ndosisimplifiedautomation.vercel.app/#dashboard";

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement userMenu = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/div/button/span[2]")));
        userMenu.click();

        WebElement logoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/div/div/button[5]/span[2]")));

        Assert.assertTrue(logoutBtn.isDisplayed(), "Login was NOT successful");

    }
}
