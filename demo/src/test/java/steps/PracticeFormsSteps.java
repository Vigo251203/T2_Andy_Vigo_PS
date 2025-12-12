package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.core.pages.PageObject;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class PracticeFormsSteps extends PageObject {

    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        setDriver(driver);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Given("que estoy en el formulario de práctica")
    public void navegarFormulario() {
        driver.get("https://demoqa.com/automation-practice-form");

        // Oculta los anuncios que bloquean elementos
        ((JavascriptExecutor) driver).executeScript(
                "document.querySelectorAll('iframe').forEach(e => e.style.display='none');"
        );
    }

    @When("ingreso nombre {string} y apellido {string}")
    public void ingresarNombreApellido(String nombre, String apellido) {
        driver.findElement(By.id("firstName")).sendKeys(nombre);
        driver.findElement(By.id("lastName")).sendKeys(apellido);
    }

    @And("ingreso el email {string}")
    public void ingresarEmail(String email) {
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }

    @And("selecciono el genero {string}")
    public void seleccionarGenero(String genero) {
        WebElement generoElement = driver.findElement(By.xpath("//label[text()='" + genero + "']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", generoElement);
        generoElement.click();
    }

    @And("ingreso el número móvil {string}")
    public void ingresarMovil(String movil) {
        driver.findElement(By.id("userNumber")).sendKeys(movil);
    }

    @And("selecciono el hobby {string}")
    public void seleccionarHobby(String hobby) {
        WebElement hobbyElement = driver.findElement(By.xpath("//label[text()='" + hobby + "']"));

        // Scroll para evitar ElementClickInterceptedException
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", hobbyElement);

        hobbyElement.click();
    }

    @And("ingreso dirección {string}")
    public void ingresarDireccion(String direccion) {
        driver.findElement(By.id("currentAddress")).sendKeys(direccion);
    }

    @And("hago clic en Submit")
    public void clicSubmit() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement submit = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].scrollIntoView(true);", submit);
        js.executeScript("arguments[0].click();", submit);
    }

    @Then("debe aparecer el modal de confirmación")
    public void validarModal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));
    }


    @Then("el título del modal debe ser {string}")
    public void validarTituloModal(String esperado) {
        String titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("example-modal-sizes-title-lg")
        )).getText();

        Assert.assertEquals(esperado, titulo);
    }

    @Then("el modal debe mostrar el nombre completo {string}")
    public void validarContenidoModal(String nombreCompleto) {
        WebElement tabla = driver.findElement(By.className("table-responsive"));
        Assert.assertTrue(tabla.getText().contains(nombreCompleto));
    }

    @Then("los campos obligatorios deben mostrar borde rojo")
    public void validarBordesRojos() {

        // DemoQA usa input:invalid cuando fallan las validaciones
        List<WebElement> invalidFields = driver.findElements(
                By.cssSelector("input:invalid")
        );

        Assert.assertTrue("Se esperaban campos en rojo, pero no se encontraron.",
                invalidFields.size() > 0);
    }

    @And("selecciono una fecha de nacimiento válida")
    public void seleccionarFecha() {
        WebElement date = driver.findElement(By.id("dateOfBirthInput"));
        date.click();

        Select month = new Select(driver.findElement(By.className("react-datepicker__month-select")));
        month.selectByVisibleText("May");

        Select year = new Select(driver.findElement(By.className("react-datepicker__year-select")));
        year.selectByVisibleText("1995");

        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day') and text()='15']")).click();
    }

    @And("selecciono el estado y la ciudad")
    public void seleccionarEstadoCiudad() {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement state = driver.findElement(By.id("state"));
        js.executeScript("arguments[0].scrollIntoView(true);", state);
        state.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='NCR']"))).click();

        WebElement city = driver.findElement(By.id("city"));
        js.executeScript("arguments[0].scrollIntoView(true);", city);
        city.click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Delhi']"))).click();
    }


    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
