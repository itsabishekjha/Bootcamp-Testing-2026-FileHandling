package fileHandling;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) {
		 
		try {
			File myObj = new File("D:\\Files in Java\\TestFile.txt");
			
			if (myObj.createNewFile()) {
				System.out.println("File Created: " + myObj.getName());
				System.out.println("Absolute Path: " + myObj.getAbsolutePath());
			}
			else {
				System.out.println("File already exists.");
			}
		} catch (IOException e) {
			System.out.println("An error occured.");
			e.printStackTrace();
		}

	}

}
