import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class LanguageTest {

    WebDriver driver;

    @BeforeEach
    void chrome(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    void uzemLanguageTesti() throws InterruptedException {

        driver.get("https://uzem.altinbas.edu.tr/");
        Thread.sleep(2000);

        driver.findElement(By.linkText("Giriş yap")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("action-menu-toggle-0")).click();
        driver.findElement(By.xpath("//*[@id=\"actionmenuaction-1\"]")).click();
        Thread.sleep(2000);

        Assertions.assertFalse(driver.findElement(By.className("loginform"))
                .getText().chars().anyMatch(c -> "şğıöçüİ".indexOf(c) >= 0));
        }

    @AfterEach
    void teardown() {
        driver.close();
    }
}


