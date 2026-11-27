import AzurePages.DevOpsTestCasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.Arrays;
import java.util.List;

public class copyTestCases {
    public static void main(String[] args) {

        final int targetWorkItem = 1761;
        final String assignTo = "Konstantin Vikhrov"; // "Julio Flores", "Alejandro Acosta"

        //final List<Integer> testCaseNumbers = Arrays.asList(2193, 2196, 2197, 2249, 2195, 2219, 2252, 2253, 2254, 2255);
        final List<Integer> testCaseNumbers = Arrays.asList(1954, 1954, 1954, 1954, 1980, 1980, 1980);
        // 2058 - "Process general configurations" Test Case
        // 1954 - "Process succeeds" Test Case
        // 1980 - "Process fails" Test Case
        final boolean preserveOriginalNumbering = false;  // true - to copy Test Cases with their original Titles; false - to add numbered prefix, starting at "01 - ".

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        DevOpsTestCasePage devOpsTestCasePage;
        for (int i = 0; i < testCaseNumbers.size(); ++i) {
            devOpsTestCasePage = new DevOpsTestCasePage(driver, testCaseNumbers.get(i));
            try {
                devOpsTestCasePage.createCopyOfWorkItem(assignTo, targetWorkItem,
                        (preserveOriginalNumbering? "" : String.format("%02d - ", i + (testCaseNumbers.get(i) == 2058 ? 0 : 1))));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            };
        }
        driver.quit();
    }
}
