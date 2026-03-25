package org.inputfields;

import org.Dataproviderexcel.Integration;
import org.testng.annotations.DataProvider;

public class Data 
{
	@DataProvider
	public String[][] getData()
	{
		String[][] excelData = Integration.getExcelData();
//		String[][] data = new String[2][2];
//		
//		data[0][0]="asprabhakaran1999@gmail.com";
//		data[0][1]="Prabha@#424";
//		data[1][0]="ashinwin.ac.in";
//		data[1][1]="Pranbhja#23";
		return excelData;
		//return excelData;
	}
}
