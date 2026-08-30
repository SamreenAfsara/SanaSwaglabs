package com.swaglabs.utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadData {

	private XSSFSheet  sheet;
	public ReadData(String pagename)
	{
		String filename="src/test/resources/resources/testdata/"+pagename+".xlsx";
		try {
			FileInputStream instream = new FileInputStream(filename);
			XSSFWorkbook workbook = new XSSFWorkbook(instream);
			  sheet=		workbook.getSheet("Sheet1");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public String getData(int row,int col)
	{
		return sheet.getRow(row).getCell(col).getStringCellValue();
	}
	
	public List<String> getData(int row)
	{
		int noOfCells=sheet.getRow(row).getLastCellNum();
		List<String> rowData = new ArrayList<String>();
		for(int i=0;i<noOfCells;i++)
		{
			String data=sheet.getRow(row).getCell(i).getStringCellValue();
			rowData.add(data);
		}
	return rowData;	
	}
	
	public String[][] getData()
	{
		int noOfRows=sheet.getLastRowNum(); //last index
		int noOfCells=sheet.getRow(0).getLastCellNum();
		String tabledata[][] = new String[noOfRows][noOfCells];
		int k=0,l;
		
		for(int i=1;i<=noOfRows;i++)
		{
			l=0;
			for(int j=0;j<noOfCells;j++)
			{
				String data=sheet.getRow(i).getCell(j).getStringCellValue();
				tabledata[k][l]=data;
				l++;
			}
			k++;
		}
	return tabledata;	
	}
	
	public static void main(String[] args) {
		ReadData read = new ReadData("loginpage");
	    String data = read.getData(9,1);
	    System.out.println(data);
	    List<String> rowData=read.getData(9);
	    System.out.println(rowData);
	    
	    String tabledata[][]=read.getData();
	    for(int i=0;i<tabledata.length;i++)
	    {
	    	for(int j=0;j<tabledata[i].length;j++)
	    	{
	    		System.out.print(tabledata[i][j]+" ");
	    	}
	    	System.out.println();
	    }
	}
}
/*
Workbook
Sheet
Row
cell
data
*/