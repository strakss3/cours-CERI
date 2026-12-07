package clientpackage;

import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
import distinguishedname.*;
import exceptionpackage.*;

@FunctionalInterface
interface Command {
	void run(Scanner scan) throws ClientError, ServerError;
}

public class Client {

	public static String CLIENT_NAME;
	public static DistinguishedNameObjectFactory DNOF;
	public static boolean RUNNING;

	public static void main(String[] args) {

		HashMap<String, Command> mapCommand = new HashMap<String, Command>();
		mapCommand.put("HELP", scan -> Client.helpCommand());
		mapCommand.put("CONNECT", scan -> Client.connectCommand(scan));
		mapCommand.put("ADD", scan -> Client.addCommand(scan));
		mapCommand.put("FILE", scan -> Client.fileCommand(scan));
		mapCommand.put("DEL", scan -> Client.delCommand(scan));
		mapCommand.put("LIST", scan -> Client.listCommand());
		mapCommand.put("DISPLAY", scan -> Client.displayCommand());
		mapCommand.put("GET", scan -> Client.getCommand(scan));
		mapCommand.put("PRIVATE", scan -> Client.privateCommand(scan));
		mapCommand.put("QUIT", scan -> Client.quitCommand());

		System.out.println("########################");
		System.out.println("#        CLIENT        #");
		System.out.println("########################");
		System.out.println();

		Scanner scan = new Scanner(System.in);
		String command;
		RUNNING = true;
		while(RUNNING) {
			try {
				System.out.print(">");
				command = scan.nextLine().trim().toUpperCase();
				if(command.isEmpty()) continue;
				Command action = mapCommand.get(command);
				if(action != null) action.run(scan);
				else throw new SyntaxError("This command do not exist, try HELP");
			}
			catch(Exception e) {
				System.err.println(e.getMessage());
			}
			System.out.println();
		}
		scan.close();
		System.out.println("Connection closed...");
		System.out.println("Program stoped");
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
		System.out.println("QUIT: close the connection with server");
	}

	public static void connectCommand(Scanner scan) throws ServerError {
		System.out.println("Connexion in progress ...");
		System.out.println("Name:");
		String clientName = scan.nextLine();
		DNOF = DistinguishedNameObjectFactory.getInstance(clientName, "Cesar", "1");
	}

	public static void addCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		if(DNOF.dnolContainsWithName(objectName)) throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
		System.out.println("Text:");
		String objectContent = scan.nextLine();
		DNOF.createDnoFromAdd(objectName, objectContent);
	}

	public static void fileCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		if(DNOF.dnolContainsWithName(objectName)) throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
		System.out.println("Path:");
		String objectContent = scan.nextLine();
		DNOF.createDnoFromFile(objectName, objectContent);
	}

	public static void delCommand(Scanner scan) throws SyntaxError, DataError {
		System.out.println("Name:");
		String objectName = scan.nextLine();
		Pattern pattern = Pattern.compile("^[a-z]+$");
		if(!pattern.matcher(objectName).find()) throw new SyntaxError("Text name should only contains lowercase letters");
		DNOF.removeDnoFromName(objectName);
		System.out.println(objectName + " successfully deleted");
	}

	public static void listCommand() {
		DistinguishedNameList dnl = DNOF.generateDnl();
		//Antoine
	}

	public static void displayCommand() {
		DNOF.displayDnol();
	}

	public static void getCommand(Scanner scan) throws DataError {
		System.out.println("Code:");
		String code = scan.nextLine();
		System.out.println("From:");
		String from = scan.nextLine();
		//Antoine

		DistinguishedNameObject dno = DNOF.getDnoFromCode(code);
		System.out.println();
		System.out.println("File received...");
		System.out.println("Would you like to (D)ownload or (V)iew the file ? ");
		String input = scan.nextLine();
		switch (input.toLowerCase()) {
		case "v":
			System.out.println();
			dno.getObject().display();
			break;

		case "d":
			System.out.println("File name:");
			input = scan.nextLine();
			dno.downloadObject(input);
			System.out.println("File successfully downloaded...");
			break;

		default:
			System.out.println("Input not supported...");
			break;
		}
	}

	public static void privateCommand(Scanner scan) {
		//Antoine
	}

	public static void quitCommand() {
		RUNNING = false;
		System.out.println("Closing connection with server...");
	}
}
