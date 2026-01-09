package ExcelHandling;

import java.io.File;
import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class CreateExcel {
	
	// Excel is handled by file class 
	
	// excel is handled by APACHI POI dependency 
	
	// rows and coloumns are index based 
	
	
	
	public static void create(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".xlsx");
		try
		{
			// create a work book 
			XSSFWorkbook xs = new XSSFWorkbook();
			
			// in a work book we are goingt o create a sheet 
			
			XSSFSheet sh = xs.createSheet("Weekend");
			
			
			FileOutputStream fo = new FileOutputStream(f);
			
			xs.write(fo);
			
			System.out.println("Done");
			
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
	

	public static void main(String[] args) {
		CreateExcel.create("Diwali");

	}

}
