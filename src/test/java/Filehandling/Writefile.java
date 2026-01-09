package Filehandling;

import java.io.File;
import java.io.FileWriter;

public class Writefile {
	
	public static void write(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".txt");
try
{
		FileWriter fw = new FileWriter(f);
		fw.write("HI i am iron man i will save the world");
		fw.close();
		System.out.println("Done");
}
catch (Exception e) {
	System.out.println(e);
}
		
	}

	public static void main(String[] args) {
		Writefile.write("Mohmad");

	}

}
