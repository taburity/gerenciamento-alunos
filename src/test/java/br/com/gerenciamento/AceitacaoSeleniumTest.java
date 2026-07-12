package br.com.gerenciamento;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class AceitacaoSeleniumTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void deveCadastrarAlunoComSucessoNoNavegador() throws InterruptedException {
      
        driver.get("http://localhost:8080/"); 
        Thread.sleep(1000);

        try {
           
            driver.findElement(By.name("username")).sendKeys("admin"); 
            driver.findElement(By.name("password")).sendKeys("admin");
            driver.findElement(By.xpath("//button[@type='submit']")).click();
            Thread.sleep(1000);
        } catch (Exception e) {
            System.out.println("Tela de login não apareceu ou campos diferentes, tentando ir direto para o cadastro...");
        }

        driver.get("http://localhost:8080/inserirAlunos"); 
        Thread.sleep(1000);

        
        driver.findElement(By.name("nome")).sendKeys("Laysa");
        Thread.sleep(1000);

     
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        
        Thread.sleep(2000); 
    }
}