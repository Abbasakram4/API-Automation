package ExcelHandling;

import java.io.File;
import java.io.FileInputStream;
import java.util.LinkedHashMap;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	
	public static void read(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".xlsx");
		try
		{
			FileInputStream fi  = new FileInputStream(f);
			
			XSSFWorkbook xs = new XSSFWorkbook(fi);
			
			XSSFSheet sh = xs.getSheet("Weekend");
			
		int row =	sh.getLastRowNum();
		System.out.println(row);
		
		// where to start int i = 0 ;
		// where to end i <= row ;
		// increment or dec i++
		
		LinkedHashMap<String, String> stud = new LinkedHashMap<String, String>();
		
		for(int i = 0 ;i <= row ;i++)
		{
		String s1 =	sh.getRow(i).getCell(0).getStringCellValue();
		/*
		 * if(s1.equals("Soumya")) { String s2 =
		 * sh.getRow(i).getCell(1).getStringCellValue(); System.out.println(s1+ " "+s2);
		 * stud.put(s1, s2); }
		 */
		
		String s2 =	sh.getRow(i).getCell(1).getStringCellValue();
		//System.out.println(s1+ " "+s2);
		stud.put(s1, s2);
		
		}
		
		
		for(String ss :stud.keySet())
		{
			System.out.println(ss+ "  "+stud.get(ss));
		}
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void main(String[] args) {
		ReadExcel.read("Diwali");

	}

}
