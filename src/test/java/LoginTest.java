import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class LoginTest {

    WebDriver driver;

    @BeforeEach
    void chrome(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void uzemLoginTesti() throws InterruptedException{

        driver.get("https://uzem.altinbas.edu.tr/");
        Thread.sleep(2000);

        driver.findElement(By.linkText("Giriş yap")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("username")).sendKeys("dogukan.olgen");
        driver.findElement(By.id("password")).sendKeys("Kotos1327+");

        driver.findElement(By.id("loginbtn")).click();

    }

    @AfterEach
    void teardown(){
        driver.close();
    }


}
