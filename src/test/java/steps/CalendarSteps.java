package steps;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CalendarSteps {

    WebDriver driver;

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("que acesso a plataforma {string}")
    public void que_acesso_a_plataforma(String url) throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        Thread.sleep(2000);
    }

    @When("clico no botão Acessar")
    public void clico_no_botao_acessar() throws InterruptedException {
        driver.findElement(By.id("user-menu-toggle")).click();
        Thread.sleep(1500);
    }

    @And("informo o usuario {string}")
    public void informo_o_usuario(String usuario) throws InterruptedException {
        driver.findElement(By.id("username")).sendKeys(usuario);
        Thread.sleep(1000);
    }

    @And("informo a senha {string}")
    public void informo_a_senha(String senha) throws InterruptedException {
        driver.findElement(By.id("password")).sendKeys(senha);
        Thread.sleep(1000);
    }

    @And("clico no botão de login")
    public void clico_no_botao_de_login() throws InterruptedException {
        driver.findElement(By.id("loginbtn")).click();
        Thread.sleep(3000);
    }

    @Then("devo visualizar o texto {string}")
    public void devo_visualizar_o_texto(String texto) {
        driver.findElement(By.xpath("//*[contains(text(),'" + texto + "')]"));
    }

    @When("acesso o menu do usuario")
    public void acesso_o_menu_do_usuario() throws InterruptedException {
        driver.findElement(By.cssSelector(".userinitials.size-35")).click();
        Thread.sleep(1500);
    }

    @And("clico na opcao Calendario")
    public void clico_na_opcao_calendario() throws InterruptedException {
        driver.findElement(By.linkText("Calendário")).click();
        Thread.sleep(3000);
    }

    @Then("devo visualizar o titulo {string}")
    public void devo_visualizar_o_titulo(String titulo) {
        driver.findElement(By.xpath("//h1[contains(text(),'" + titulo + "')]"));
    }

    @When("clico no botao proximo mes")
    public void clico_no_botao_proximo_mes() throws InterruptedException {
        driver.findElement(By.cssSelector(".edw-icon-Square-Arrow_Right")).click();
        Thread.sleep(2000);
    }

    @And("clico em Novo evento")
    public void clico_em_novo_evento() throws InterruptedException {
        driver.findElement(By.cssSelector("button[data-action='new-event-button']")).click();
        Thread.sleep(1500);
    }

    @And("preencho o titulo com {string}")
    public void preencho_o_titulo_com(String titulo) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_name")));
        name.sendKeys(titulo);
        Thread.sleep(1000);
    }

    @And("clico em Salvar evento")
    public void clico_em_salvar_evento() throws InterruptedException {
        driver.findElement(By.cssSelector("button[data-action='save']")).click();
        Thread.sleep(3000);
    }

    @Then("devo visualizar o evento {string}")
    public void devo_visualizar_o_evento(String evento) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='eventname mr-1' and contains(text(), '" + evento + "')]")));
    }

    @When("clico para editar o evento {string}")
    public void clico_para_editar_o_evento(String evento) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement eventElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='eventname mr-1' and contains(text(), '" + evento + "')]")));
        eventElement.click();
        Thread.sleep(1500);
        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[data-action='edit']")));
        editButton.click();
        Thread.sleep(2000);
    }

    @And("altero o titulo para {string}")
    public void altero_o_titulo_para(String novoTitulo) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_name")));
        name.clear();
        name.sendKeys(novoTitulo);
        Thread.sleep(1000);
    }

    @And("salvo a edicao")
    public void salvo_a_edicao() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement saveButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[data-action='save']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);
        Thread.sleep(3000);
    }

    @When("aplico o filtro Mes")
    public void aplico_o_filtro_mes() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement modal = driver.findElement(By.cssSelector(".modal.show"));
            if (modal.isDisplayed()) {
                driver.findElement(By.xpath("//button[@aria-label='Fechar']|//button[@data-dismiss='modal']|//span[@class='close']")).click();
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            // Modal não visível, continua
        }
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("calendarviewdropdown")));
        dropdown.click();
        Thread.sleep(500);
        try {
            WebElement month = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-view='month']")));
            month.click();
        } catch (Exception ex) {
            WebElement month = driver.findElement(By.cssSelector("a[data-view='month']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", month);
        }
        Thread.sleep(2000);
    }

    @When("aplico o filtro Dia")
    public void aplico_o_filtro_dia() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement modal = driver.findElement(By.cssSelector(".modal.show"));
            if (modal.isDisplayed()) {
                driver.findElement(By.xpath("//button[@aria-label='Fechar']|//button[@data-dismiss='modal']|//span[@class='close']")).click();
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            // Modal não visível, continua
        }
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("calendarviewdropdown")));
        dropdown.click();
        Thread.sleep(500);
        try {
            WebElement day = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-view='day']")));
            day.click();
        } catch (Exception ex) {
            WebElement day = driver.findElement(By.cssSelector("a[data-view='day']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", day);
        }
        Thread.sleep(2000);
    }

    @When("clico em proximos eventos")
    public void clico_em_proximos_eventos() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement upcoming = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-view='upcoming']")));
            upcoming.click();
        } catch (Exception e) {
            WebElement upcoming = driver.findElement(By.cssSelector("a[data-view='upcoming']"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", upcoming);
        }
        Thread.sleep(2000);
    }

    @When("aplico o filtro Proximos eventos")
    public void aplico_o_filtro_proximos_eventos() throws InterruptedException {
        clico_em_proximos_eventos();
    }

}
