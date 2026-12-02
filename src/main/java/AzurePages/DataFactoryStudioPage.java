package AzurePages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DataFactoryStudioPage extends Page {
    private final By authorButton = By.xpath("//button[@aria-label='Author']");
    private final By manageButton = By.xpath("//button[@aria-label='Manage']");
    private final By globalParametersOption = By.xpath("//button[@aria-label='Author Global parameters']");
    private final By pipelineListTitle = By.xpath("//div[@aria-label='Pipelines']");
    private final By resourceSearchBox = By.xpath("//input[@aria-label='Filter resources by name']");
    private final By globalParameterValue = By.xpath("//app-textbox//input[@aria-label='Value']");
    private final By saveGlobalParameterButton = By.xpath("//button[@aria-label='Save']");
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
        clickElement(by);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement we = wait.until(ExpectedConditions.visibilityOfElementLocated(globalParameterValue));
        we.sendKeys(Keys.chord(Keys.CONTROL, "a"), paramValue);
        clickElement(saveGlobalParameterButton);
        return "";
    }

    public void setPipelineConfig(String localFolder, String fileName) {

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
