package AzurePages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.not;

public class DevOpsWorkItemPage extends Page {
    int workItemNumber;
    final String DevOpsURL = "https://dev.azure.com/keyenergy/Database%20and%20Integrations%20Modernization%20Project/_workitems/edit/";
    private final By moreActionsMenu = By.xpath("//button[@aria-label='More actions' or @aria-label='Actions']");
    private final By copyItem = By.xpath("//*[@role='menuitem'][contains(normalize-space(.), 'Create copy of work item')]");
    private final By deleteItem = By.xpath("//*[@role='menuitem'][contains(normalize-space(.), 'Delete link')]");
    private final By copyButton = By.xpath("//button[contains(normalize-space(.), 'Copy')]");
    private final By linkMoreActionsMenu = By.xpath("//td//button[@aria-label='More actions']");
    private final By linksTabRow1 = By.xpath("//tr[@data-row-index='1']");
    private final By addExistingLink = By.xpath("//*[@role='menuitem'][contains(normalize-space(.), 'Existing item')]");
    private final By inputLinkType = By.xpath("//input[@aria-label='Link type:']");
    private final By inputTargetWorkItem = By.xpath("//input[@aria-label='Search work items by ID or title']");
    private final By addLinkButton = By.xpath("//button[normalize-space(.)='Add link']");
    private final By saveCloseButton = By.xpath("//button[normalize-space(.)='Save and Close']");

    private final By titleFieldNew = By.xpath("(//input[@aria-label='Title field'])[2]");
    private final By assignedToFieldNew = By.xpath("(//input[@aria-label='Assigned To'])[2]");
    private final By linksTabNew = By.xpath("(//div[@aria-label='Links'])[2]");
    private final By inputIterationNew = By.xpath("(//input[contains(@value,'Database and Integrations Modernization Project\\')])[2]");

    public DevOpsWorkItemPage(WebDriver driver, int workItemNumber) {
        super(driver);
        this.workItemNumber = workItemNumber;
        driver.get(DevOpsURL + String.valueOf(workItemNumber));
    }

    public void createCopyOfWorkItem(String assignTo, int targetWorkItem, String titlePrefix, String iteration) throws InterruptedException {
        clickElement(moreActionsMenu);
        clickElement(copyItem);
        Thread.sleep(2000);
        clickElement(copyButton);
        WebDriverWait wait = new WebDriverWait(driver, seconds);
        wait.until(ExpectedConditions.textToBePresentInElementValue(titleFieldNew, " - Copy"));
        WebElement we = driver.findElement(titleFieldNew);
        String newTitle = we.getDomProperty("value").replace(" - Copy", "");
        we.sendKeys(Keys.chord(Keys.CONTROL, "a"), titlePrefix + newTitle);
        Thread.sleep(2000);
        driver.findElement(assignedToFieldNew).sendKeys(Keys.chord(Keys.CONTROL, "a"), assignTo);
        Thread.sleep(2000);
        driver.findElement(assignedToFieldNew).sendKeys(Keys.TAB);
        driver.findElement(inputIterationNew).sendKeys(Keys.chord(Keys.CONTROL, "a"), iteration);
        Thread.sleep(1000);
        driver.findElement(inputIterationNew).sendKeys(Keys.TAB);
        clickElement(linksTabNew);
        we = wait.until(ExpectedConditions.visibilityOfElementLocated(linksTabRow1));
        new Actions(driver).moveToElement(we).perform();
        clickElement(linkMoreActionsMenu);
        clickElement(deleteItem);
        int i = driver.findElements(addLinkButton).size() - 1;
        clickElement(By.xpath("("
                + addLinkButton.toString().replace("By.xpath: ", "")
                + ")[" + i + "]"));
        clickElement(addExistingLink);
        Thread.sleep(2000);
        driver.findElement(inputLinkType).sendKeys(Keys.chord(Keys.CONTROL, "a"), "Tests");
        driver.findElement(inputTargetWorkItem).sendKeys(String.valueOf(targetWorkItem));
        Thread.sleep(2000);
        driver.findElement(inputTargetWorkItem).sendKeys(Keys.TAB);
        i = driver.findElements(addLinkButton).size();
        Thread.sleep(2000);
        clickElement(By.xpath("("
                + addLinkButton.toString().replace("By.xpath: ", "")
                + ")[" + i + "]"));
        clickElement(saveCloseButton);
    }
}
