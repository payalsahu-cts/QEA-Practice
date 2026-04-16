package TestNGPractice;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class DataProviderWithExcelDemo {

    WebDriver driver;

    @BeforeMethod
    public void setup(){
        driver = new ChromeDriver();
        driver.get("https://www.google.com/");
    }

    @Test(dataProvider = "searchDataProvider")
    public void searchKeyword(String keyword){
        WebElement serachBox = driver.findElement(By.id("APjFqb"));
        serachBox.sendKeys(keyword);
        serachBox.sendKeys(Keys.ENTER);
    }

    @DataProvider(name = "searchDataProvider")
    public Object[][] searchDataProviderMethod(){
        String fileName = "C:\\Users\\2479380\\IdeaProjects\\TestNGPractice\\Resources\\SearchKeywords.xlsx";        Object[][] searchData = getExcelData(fileName, "Sheet1");
//        Object[][] searchData = new Object[2][1];
//        searchData[0][0] = "Taj Mehal";
//        searchData[1][0] = "India Gate";
        return searchData;
    }

    public String[][] getExcelData(String fileName, String sheetName){
        String[][] data=null;
        try {
            FileInputStream file = new FileInputStream(fileName);

            XSSFWorkbook workBook = new XSSFWorkbook(file);

            XSSFSheet sheet = workBook.getSheet(sheetName);

            int totalRows = sheet.getLastRowNum()+1;
            int totalCells = sheet.getRow(0).getLastCellNum();

            data = new String[totalRows-1][totalCells];

            for (int i = 1; i < totalRows; i++) {
                for (int j = 0; j < totalCells; j++) {
                    data[i-1][j] = sheet.getRow(i).getCell(j).toString();
                }
            }
            workBook.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    @AfterMethod
    public  void tearDown(){
        driver.quit();
    }
}
