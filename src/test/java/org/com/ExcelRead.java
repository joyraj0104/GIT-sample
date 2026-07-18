package org.com;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {
	public static void main(String[] args) throws IOException {
		File excelLoc = new File("C:\\Users\\joyra\\eclipse-workspace\\FrameWork2026\\Excel\\ExcelRead.xlsx");
		
		FileInputStream fIn = new FileInputStream(excelLoc);
		
		Workbook w = new XSSFWorkbook(fIn);
		
		Sheet s = w.getSheet("Data");
		for (int i = 0; i < s.getPhysicalNumberOfRows(); i++) {
			
			Row r = s.getRow(i);
			
			for (int j = 0; j < r.getPhysicalNumberOfCells(); j++) {
				
				Cell c = r.getCell(j);
				
				System.out.print(c + "\t");
				
			}
			System.out.println();
			
		}
		
		
	
}
	}
