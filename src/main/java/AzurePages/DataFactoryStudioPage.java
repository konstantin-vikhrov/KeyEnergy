package AzurePages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class DataFactoryStudioPage extends Page {
    private final By authorButton = By.xpath("//button[@aria-label='Author']");
    private final By manageButton = By.xpath("//button[@aria-label='Manage']");
    private final By globalParametersOption = By.xpath("//button[@aria-label='Author Global parameters']");
    private final By pipelineListTitle = By.xpath("//div[@aria-label='Pipelines']");
    private final By resourceSearchBox = By.xpath("//input[@aria-label='Filter resources by name']");
    private final By globalParameterValue = By.xpath("//app-textbox//input[@aria-label='Value']");
    private final By saveGlobalParameterButton = By.xpath("//button[@aria-label='Save']");
    private final By pipelineCodeButton = By.xpath("//button[@aria-label='Code']");
    private final By pipelineCodeTextArea = By.xpath("//div[@data-mode-id='json']");
    String separator = "/";

    public DataFactoryStudioPage (WebDriver driver) { super(driver); }

    public void openPipelineList() {
        clickElement(authorButton);
        clickElement(pipelineListTitle);
    }

    public String setGlobalParameter(String paramName, String paramValue) {
        clickElement(manageButton);
        clickElement(globalParametersOption);
        By by = By.xpath("//span[@title='" + paramName + "']");
        try {
            clickElement(by);
        } catch (org.openqa.selenium.TimeoutException e) {
            return "Global parameter '" + paramName + "' not found";
        };
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(globalParameterValue));
        we.sendKeys(Keys.chord(Keys.CONTROL, "a"), paramValue);
        clickElement(saveGlobalParameterButton);
        return "";
    }

    public String setPipelineConfig(String localFolder, String fileName) {
        clickElement(pipelineCodeButton);
        try {
            String json = Files.readString(Path.of(localFolder + "//" + fileName), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return e.getMessage();
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(pipelineCodeTextArea));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                field, fileName);
        clickElement(saveGlobalParameterButton);
        return "";
    }



    public void openADFPipeline(String pipelineFolder, String pipelineName) {
        openPipelineList();
        goToPipelineListItem(pipelineFolder, pipelineName);
        clickElement(pipelineName);
    }

    public void goToPipelineListItem(String pipelineFolder, String pipelineName) {
        driver.findElement(resourceSearchBox).sendKeys(pipelineName);
        String[] parts = pipelineFolder.split(separator);

        for (String part : parts) {
            clickElement(part);
            scrollIntoView(part);
        }
    }
}
