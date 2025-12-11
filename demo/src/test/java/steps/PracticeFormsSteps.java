package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeFormsSteps extends PageObject {

    private WebDriver driver;

    @Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        setDriver(driver);
        driver.manage().window().maximize();
    }

    @Given("que estoy en el formulario de práctica")
    public void navegarFormulario() {
        driver.get("https://demoqa.com/automation-practice-form");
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
        driver.findElement(By.xpath("//label[text()='" + genero + "']")).click();
    }

    @And("ingreso el número móvil {string}")
    public void ingresarMovil(String movil) {
        driver.findElement(By.id("userNumber")).sendKeys(movil);
    }

    @And("selecciono el hobby {string}")
    public void seleccionarHobby(String hobby) {
        driver.findElement(By.xpath("//label[text()='" + hobby + "']")).click();
    }

    @And("ingreso dirección {string}")
    public void ingresarDireccion(String direccion) {
        driver.findElement(By.id("currentAddress")).sendKeys(direccion);
    }

    @And("hago clic en Submit")
    public void clicSubmit() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement submit = driver.findElement(By.id("submit"));
        js.executeScript("arguments[0].click();", submit);
    }

    @Then("debe aparecer el modal de confirmación")
    public void validarModal() {
        driver.findElement(By.id("example-modal-sizes-title-lg")).isDisplayed();
    }

    @Then("el título del modal debe ser {string}")
    public void validarTituloModal(String esperado) {
        String titulo = driver.findElement(By.id("example-modal-sizes-title-lg")).getText();
        assert titulo.equals(esperado);
    }

    @Then("el modal debe mostrar el nombre completo {string}")
    public void validarContenidoModal(String nombreCompleto) {
        WebElement tabla = driver.findElement(By.className("table-responsive"));
        assert tabla.getText().contains(nombreCompleto);
    }

    @Then("los campos obligatorios deben mostrar borde rojo")
    public void validarBordesRojos() {
        WebElement firstName = driver.findElement(By.id("firstName"));
        String border = firstName.getCssValue("border-color");
        assert border.contains("rgb(255");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

