package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name="loginData")
	public String[][] getData() throws IOException {
		String path="./testData//openCartLoginData.xlsx";
		
		ExcelUtility xlu= new ExcelUtility(path);
		
		int totalRowCount=xlu.getRowCount("Sheet1");
		
		int totalColCount=xlu.getCellCount("Sheet1", 1);
		
		String [][] data=new String[totalRowCount][totalColCount];
		
		for(int i=1;i<=totalRowCount;i++) {
			for(int j=0;j<totalColCount;j++) {
				data[i-1][j]=xlu.getCellData("Sheet1", i, j);
			}
		}
		return data;
	}
	
	
	
	
}
