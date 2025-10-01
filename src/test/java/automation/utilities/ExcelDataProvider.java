package automation.utilities;

import org.testng.annotations.DataProvider;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * ExcelDataProvider having a dataprovider method readExcelData which helps in reading
 * data from excel and returns to Login Test class
 */
public class ExcelDataProvider {
    /**
     * readExcelData reads excel data with help of utility ExcelDataReader
     * @return Object[][]
     * @throws IOException
     */
    @DataProvider(name="readExcelData")
    public static Object[][] readExcelData() throws IOException {
    	    //test data file path
            String path = System.getProperty("user.dir") +"/src/test/resources/data/testdata.xlsx";
            System.out.println(path);
            String sheet = "Sheet1";
            //Getting excel rows with help of utility ExcelDataReader
            List<Map<String, String>> rows = ExcelDataReader.readExcel(path, sheet);
             Object[][] data = new Object[rows.size()][1];
             System.out.println("no of rows" +rows.size());
             for(int i=0; i<rows.size();i++) {
            	 data[i][0]=rows.get(i);
             }
             return data;
             }
        }


