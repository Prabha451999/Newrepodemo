package org.Dataproviderexcel;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Integration {

	public static String[][] getExcelData() {
		String file = "C:\\Users\\Magesh\\eclipse-workspace\\Test-File\\Login-Data.xlsx";
		XSSFWorkbook Wbook = null;
		try {
			Wbook = new XSSFWorkbook(file);
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		XSSFSheet sheet = Wbook.getSheet("prabha");
		int lastRowNum = sheet.getLastRowNum();
		short lastCellNum = sheet.getRow(0).getLastCellNum();
		String[][] data = new String[lastRowNum][lastRowNum];
		for(int i=1; i<=lastRowNum; i++)
		{
			XSSFRow row = sheet.getRow(0);
			for(int j=0; j<lastCellNum; j++)
			{
				XSSFCell cell = row.getCell(0);
				DataFormatter df = new DataFormatter();
				String value = df.formatCellValue(cell);
				data[i-1][j]=value;
			}

		}
		try {
			Wbook.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return data;

	}
}
