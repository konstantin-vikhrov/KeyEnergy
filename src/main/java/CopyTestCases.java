import AzurePages.DevOpsTestCasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import java.util.Arrays;
import java.util.List;

public class CopyTestCases {
    public static void main(String[] args) {

        final int targetWorkItem = 2266;
        final String assignTo = "Alejandro Acosta"; // "Konstantin Vikhrov"; // "Julio Flores" // "Alejandro Acosta",
        final String iteration = "Database and Integrations Modernization Project\\Iteration 2";

        final List<Integer> testCaseNumbers = Arrays.asList(2965, 2966, 2967, 2968, 2969, 2970, 2971, 2972, 2973, 2974, 2975);
        // 2058 - "Process general configurations" Test Case (if used, must go first)
        // 1954 - "Process succeeds" Test Case
        // 1980 - "Process fails" Test Case
        // For iScout-ListenSaveResponse 1839: (2193, 2196, 2197, 2249, 2195, 2219, 2252, 2253, 2254, 2255);
        // For iScout-ListenSaveResponse 2261 (details/no_details): (2965, 2966, 2967, 2968, 2969, 2970, 2971, 2972, 2973, 2974, 2975);
        final boolean preserveOriginalNumbering = true;  // true - to copy Test Cases with their original Titles (like for iScout-ListenSaveResponse);
                                                         // false - to add numbered prefix, starting at "01 - ".

        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        DevOpsTestCasePage devOpsTestCasePage;
        boolean firstTestIsConfig = (testCaseNumbers.get(0) == 2058);
        for (int i = 0; i < testCaseNumbers.size(); ++i) {
            devOpsTestCasePage = new DevOpsTestCasePage(driver, testCaseNumbers.get(i));
            try {
                devOpsTestCasePage.createCopyOfWorkItem(assignTo, targetWorkItem,
                        (preserveOriginalNumbering? "" : String.format("%02d - ", (firstTestIsConfig ? i : i + 1))), iteration);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            };
        }
        driver.quit();
    }
}
