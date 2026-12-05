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
					System.out.println();
					//exception
					break;
				}
			}
		}
	}

	public static void helpCommand() {
		System.out.println("HELP: display all commands");
		System.out.println("CONNECT: connect to the server");
		System.out.println("ADD: add String message to your list");
		System.out.println("FILE: add file to your list");
		System.out.println("DEL: remove an element from your list");
		System.out.println("LIST: synchronize local list with server's one");
		System.out.println("DISPLAY: display list content");
		System.out.println("GET: get an oblject from another client");
		System.out.println("PRIVATE: send a private message to another client");
		System.out.println();
	}

	public static void connectCommand(Scanner scan) {
		System.out.println("Connexion in progress ...");
		System.out.println("Name:");
		String clientName = scan.nextLine();
		DNOF = DistinguishedNameObjectFactory.getInstance(clientName, "Cesar", "1");
		System.out.println();
	}

	public static void addCommand(Scanner scan) {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		while(!pattern.matcher(objectName).find()) {
			System.out.println("Que des minuscules stp");
			System.out.println();
			System.out.println("Name:");
			objectName = scan.nextLine();
			if(objectName.equals("STOP")) {
				System.out.println("ADD command abort");
				return;
			}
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
			System.out.println();
			System.out.println("Name:");
			objectName = scan.nextLine();
			if(objectName.equals("STOP")) {
				System.out.println("FILE command abort");
				System.out.println();
				return;
			}
		}
		if(DNOF.dnolContainsWithName(objectName)) {
			System.out.println("Un message ou un fichier porte déjà ce nom");
			System.out.println("Supprimer avec DEL et voir la liste avec DISPLAY");
		}
		else {
			System.out.println("Path:");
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
		System.out.println();
	}

	public static void listCommand() {
		DistinguishedNameList dnl = DNOF.generateDnl();
		//Antoine
		System.out.println();
	}
	
	public static void displayCommand() {
		DNOF.displayDnol();
		System.out.println();
	}
	
	public static void getCommand(Scanner scan) {
		System.out.println("Code:");
		String code = scan.nextLine();
		System.out.println("From:");
		String from = scan.nextLine();
		//Antoine
		System.out.println();
	}
	
	public static void privateCommand(Scanner scan) {
		//Antoine
		System.out.println();
	}
}
