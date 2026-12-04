package clientpackage;

import java.util.Scanner;
import java.util.regex.Pattern;
import distinguishedname.*;

public class Client {

	public String clientName;
	public static DistinguishedNameObjectFactory DNOF;

	public static void main(String[] args) {

		System.out.println("########################");
		System.out.println("#        CLIENT        #");
		System.out.println("########################");
		System.out.println();
		try(Scanner scan = new Scanner(System.in)) {
			String command;
			while(true) {
				command = scan.nextLine();
				switch (command) {
				case "" :
					break;

				case "CONNECT":
					connectCommand(scan);
					break;

				case "HELP" :
					helpCommand();
					break;

				case "ADD" :
					addCommand(scan);
					break;

				case "FILE" :
					fileCommand(scan);
					break;
					
				case "DEL" :
					delCommand(scan);
					break;
					
				case "LIST" :
					listCommand();
					break;
					
				case "DISPLAY" :
					displayCommand();
					break;

				case "GET" :
					getCommand(scan);
					break;
					
				case "PRIVATE" :
					privateCommand(scan);
					break;
					
				default:
					System.out.println("Commande inconnue");
					//exception
					break;
				}
			}
		}
	}

	public static void helpCommand() {
		System.out.println("bla bla commande à completer");
		System.out.println();
	}

	public static void connectCommand(Scanner scan) {
		System.out.println("Connexion in progress ...");
		System.out.println("Name:");
		String clientName = scan.nextLine();
		DNOF = DistinguishedNameObjectFactory.getInstance(clientName);
		System.out.println();
	}

	public static void addCommand(Scanner scan) {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		while(!pattern.matcher(objectName).find()) {
			System.out.println("Que des minuscules stp");
			System.out.println("Name:");
			objectName = scan.nextLine();
		}
		if(DNOF.dnolContainsWithName(objectName)) {
			System.out.println("Un message ou un fichier porte déjà ce nom");
			System.out.println("Supprimer avec DEL et voir la liste avec DISPLAY");
		}
		else {
			System.out.println("Message:");
			String objectContent = scan.nextLine();
			DNOF.createDnoFromAdd(objectName, objectContent);
		}
		System.out.println();
	}

	public static void fileCommand(Scanner scan) {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		while(!pattern.matcher(objectName).find()) {
			System.out.println("Que des minuscules stp");
			System.out.println("Name:");
			objectName = scan.nextLine();
		}
		if(DNOF.dnolContainsWithName(objectName)) {
			System.out.println("Un message ou un fichier porte déjà ce nom");
			System.out.println("Supprimer avec DEL et voir la liste avec DISPLAY");
		}
		else {
			System.out.println("Message:");
			String objectContent = scan.nextLine();
			DNOF.createDnoFromFile(objectName, objectContent);
		}
		System.out.println();
	}

	public static void delCommand(Scanner scan) {
		System.out.println("Name of the object:");
		String objectName = scan.nextLine();
		DNOF.removeDnoFromName(objectName);
		//catch quand ça supp rien
	}

	public static void listCommand() {
		DistinguishedNameList dnl = DNOF.generateDnl();
	}
	
	public static void displayCommand() {
		System.out.println(DNOF);
	}
	
	public static void getCommand(Scanner scan) {
		System.out.println("Code:");
		String code = scan.nextLine();
		System.out.println("From:");
		String from = scan.nextLine();
		System.out.println();
		//Antoine
	}
	
	public static void privateCommand(Scanner scan) {
		//Antoine
	}
}
