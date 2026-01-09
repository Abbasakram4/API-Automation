package ExcelHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Writeexcel {
	
	public static void write(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".xlsx");
		try
		{
			FileInputStream fi  = new FileInputStream(f);
			
			XSSFWorkbook xs = new XSSFWorkbook(fi);
			
			XSSFSheet sh = xs.getSheet("Weekend");
			
			// row and cell are interface
			
			Row ro = sh.createRow(0);
			Cell co = ro.createCell(0);
			Cell c1 = ro.createCell(1);
			
			Row r1 = sh.createRow(1);
			Cell c1o = r1.createCell(0);
			Cell c11 = r1.createCell(1);
			
			
			co.setCellValue("Name");
			c1.setCellValue("Subject");
			
			c1o.setCellValue("Mohamd");
			c11.setCellValue("Java");
			
			FileOutputStream fo = new FileOutputStream(f);
			
			xs.write(fo);
			
			System.out.println("done");
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void main(String[] args) {
		Writeexcel.write("Diwali");

	}

}
