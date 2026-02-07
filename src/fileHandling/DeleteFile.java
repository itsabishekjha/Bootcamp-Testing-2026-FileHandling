package fileHandling;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {
		
		File myObj = new File("D:\\Files in Java\\TestFile.txt");
		
		if (myObj.delete()) {
			System.out.println("Deleted the file: " + myObj.getName());
		} else {
			System.out.println("File is already deleted.");
		}
	}

}
