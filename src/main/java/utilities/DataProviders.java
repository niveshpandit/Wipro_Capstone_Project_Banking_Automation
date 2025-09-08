package utilities;

import org.testng.annotations.DataProvider;
import java.io.IOException;

public class DataProviders {

    @DataProvider(name = "loanData")
    public static Object[][] getLoanData() throws IOException {
        Object[][] data = ExcelUtils.getExcelData(
            "S:/selenium/maven/mavenproject/parabank/src/resources/LoanData.xlsx",
            "LoanInputs"
        );
        System.out.println("Rows loaded: " + data.length);
        return data;
    }
}