import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
//		Scanner test = new Scanner(System.in);
//		String input;
//		while(true) {
//			System.out.println("Oui ?");
//			input = test.nextLine();
//			if(input.equals("stop")) break;
//			System.out.println("Tu as dis : " + input);
//			System.out.println();
//			
//		}
//		test.close();
		
		try {
			byte[] b = Files.readAllBytes(Paths.get("test.txt"));
			System.out.println(new String(b));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
