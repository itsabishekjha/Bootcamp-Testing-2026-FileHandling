package fileHandling;

import java.io.File;

public class GetInformation {

	public static void main(String[] args) {
	
		File myObj = new File("D:\\Files in Java\\TestFile.txt");
		if (myObj.exists()) {
			System.out.println("File Name: " + myObj.getName());
			System.out.println("Absolute Path: " + myObj.getAbsolutePath());
			System.out.println("Writeable: " + myObj.canWrite());
			System.out.println("Readable: " + myObj.canRead());
			System.out.println("File Size in bytes: " + myObj.length());
		}
		else {
			System.out.println("The file does not exist.");
		}

	}

}
