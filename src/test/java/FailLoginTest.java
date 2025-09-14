import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



 public class FailLoginTest {

    WebDriver driver;

    @BeforeEach
    void chrome(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void uzemFailLoginTesti() throws InterruptedException{

        driver.get("https://uzem.altinbas.edu.tr/");
        Thread.sleep(2000);

        driver.findElement(By.linkText("Giriş yap")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("username")).sendKeys("dogukan.olgen");
        driver.findElement(By.id("password")).sendKeys("123");

        driver.findElement(By.id("loginbtn")).click();
        Thread.sleep(2000);

        driver.findElement(By.className("alert-danger"));
        Assertions.assertTrue(driver.findElement(By.className("alert-danger")).getText().contains("şifre"));

    }

    @AfterEach
    void teardown(){
        driver.close();
    }


}
