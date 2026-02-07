package fileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteToFile {

	public static void main(String[] args) {
		
		try {
			FileWriter myWriter = new FileWriter("D:\\Files in Java\\TestFile.txt");
			myWriter.write("Welcome to coforge..!");
			myWriter.close();
			System.out.println("Successfully wrote to the file.");
		} catch (IOException e) {
			System.out.println("An error occured.");
			e.printStackTrace();
		}

	}

}
