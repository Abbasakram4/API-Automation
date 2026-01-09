package Filehandling;

import java.io.File;

public class CreateFile {
	
	// File class from Java 
	
	public static void create(String name)
	{
		File f = new File("C:\\Users\\Dell\\eclipse-workspace\\00000000000000000000000027SepWEEKEndJavaanadSelenium\\src\\test\\resources\\"+name+".txt");
	
	try
	{
		if(f.createNewFile())
		{
			System.out.println("filecreated");
		}
		else
		{
			System.out.println("file exits");
		}
	}
	catch (Exception e) {
		System.out.println(e);
	}
	
	}
	

	public static void main(String[] args) {
		CreateFile.create("Mohmad");
		CreateFile.create("Soumya");
		CreateFile.create("Ragavi");

	}

}
