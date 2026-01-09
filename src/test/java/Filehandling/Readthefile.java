package Filehandling;

import java.io.File;
import java.util.Scanner;

public class Readthefile {
	
	public static void read(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".txt");
try
{
		Scanner s = new Scanner(f);
		
		if(s.hasNextLine())
		{
			System.out.println(s.nextLine());
		}
		
		
}
catch (Exception e) {
	System.out.println(e);
}
	}

	public static void main(String[] args) {
		Readthefile.read("Mohmad");

	}

}
