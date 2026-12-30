package Tests.iScout;

import AzurePages.DataFactoryStudioPage;
import Tests.BaseTestSuite;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ListenSaveResponse187622 extends BaseTestSuite {
    private final int adoWorkItem = 1839;
    private final String adfFolder = "iScout/GetFormResponses/187622";
    private final String azureStorageFolder = "iScout/getFormResponses/187622";
    private final String localFolder = "C:\\Users\\konstantin.vikhrov\\OneDrive - Enroute\\Documents\\";
    private final String requestJSON = "ID_38080446.json";
    private final String pipelineName = "pl_iScout_ListenSaveResponse187622";

    @Test
    @Order(0)
    void pipelineSetup() {
        DataFactoryStudioPage adfPage = openADF();
        //assertEquals("", adfPage.setGlobalParameter("gp_iscoutApiUrl", "https://api.novaraflex.com/v1"));
        adfPage.openADFPipeline(adfFolder, "pl_iScout_ListenSaveResponse187622");
        adfPage.setPipelineConfig(localFolder + adoWorkItem, pipelineName + ".json");
    }

    @Test
    @Order(1)
    void testCase01() {
        int adoTestCase = 2196;

    }
}
