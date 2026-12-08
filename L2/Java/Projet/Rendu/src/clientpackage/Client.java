package clientpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.regex.Pattern;
import distinguishedpackage.*;
import exceptionpackage.*;

/**Interface fonctionnelle représentant une commande du client saisie dans le terminal.
 */
@FunctionalInterface
interface Command {
	/**Exécute la commande.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws ClientError Lance une exception lorsque la commande échoue côté client
	 * @throws ServerError Lance une exception lorsque la commande échoue côté serveur
	 */
	void run(Scanner scan) throws ClientError, ServerError, IOException, ClassNotFoundException;
}

/**Programme client en ligne de commande permettant de gérer sa liste de messages et de fichiers chiffrés.
 * Chaque commande est associée à une méthode, la liste des commandes est affichée par HELP.
 */
public class Client {

	/**Nom du client connecté au serveur.
	 */
	private static String CLIENT_NAME;
	/**Instance unique de la fabrique de {@link DistinguishedNameObject} utilisée par le client.
	 * Vaut null tant que la commande CONNECT n'a pas été exécutée.
	 */
	private static DistinguishedNameObjectFactory DNOF;
	/**Indique si la lecture des commandes est en cours. Passe à false avec la commande QUIT.
	 */
	private static boolean RUNNING;
	/**Attribu indicant si le client est connecté à un serveur
	 */
	private static boolean CONNECTED = false;

	/**Socket du client pour communiquer avec le serveur
	 */
	private static Socket sock;
	/**Port du socket
	 */
	private static int port = 6767;
	/**Ip du serveur
	 */
	private static String ip = "localhost";
	/**Output stream du socket
	 */
	private static ObjectOutputStream out;
	/**Les objets reçu
	 */
	private static ArrayList<DistinguishedNameObject> receivedObjects = new ArrayList<>();

	/**Point d'entrée du programme : affiche la bannière puis lit et exécute les commandes saisies jusqu'à la commande QUIT.
	 * Les erreurs sont affichées sur la sortie d'erreur sans arrêter le programme.
	 * @param args Arguments de la ligne de commande (non utilisés)
	 */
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
				while (! receivedObjects.isEmpty()) {
					DistinguishedNameObject s = receivedObjects.removeFirst();
					System.out.println();
					System.out.println("Data received...");
					System.out.println("Would you like to (D)ownload or (V)iew the data ? ");
					String input = scan.nextLine();
					switch (input.toLowerCase()) {
						case "v":
							System.out.println();
							s.getObject().display();
							break;

						case "d":
							System.out.println("File name:");
							input = scan.nextLine();
							s.downloadObject(input);
							System.out.println("File successfully downloaded...");
							break;

						default:
							System.out.println("Input not supported...");
							break;
					}
				}
				System.out.print(">");
				command = scan.nextLine().trim().toUpperCase();
				if(command.isEmpty()) continue;
				Command action = mapCommand.get(command);
				if(action != null) action.run(scan);
				else throw new SyntaxError("This command do not exist, try HELP");
			}
			catch(SyntaxError e) {
				System.err.println(e.getMessage());
			}
			catch (LoginError e) {
				System.err.println(e.getMessage());
			}
			catch (DataError e) {
				System.err.println(e.getMessage());
			}
			catch (ClientError e) {
				System.err.println(e.getMessage());
			}
			catch (ServerError e) {
				System.err.println(e.getMessage());
			}
			catch (ClassNotFoundException e) {
				System.err.println(e.getMessage());
			}
			catch (IOException e) {
				System.err.println(e.getMessage());
			}
			System.out.println();
		}
		scan.close();
		System.out.println("Connection closed...");
		System.out.println("Program stoped");
	}

	/**Commande HELP : affiche la liste de toutes les commandes disponibles.
	 */
	private static void helpCommand() {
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

	/**Commande CONNECT : demande le nom du client puis crée la fabrique de {@link DistinguishedNameObject}
	 * (chiffrement de César avec la clé 1).
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws ServerError Lance une exception lorsque la clé de chiffrement n'est pas dans le bon format
	 * @throws IOException 
	 */
	private static void connectCommand(Scanner scan) throws ServerError, IOException, ClassNotFoundException, ClientError {
		if (CONNECTED) {
			throw new LoginError("vous etes deja connecte");
		}
		System.out.println("Connexion in progress ...");
		System.out.println("Name:");
		String clientName = scan.nextLine();
		DNOF = DistinguishedNameObjectFactory.getInstance(clientName, "Cesar", "1");
		CLIENT_NAME = clientName;
		
		sock = new Socket();
		InetSocketAddress serverIpAddrAndPort = new InetSocketAddress(ip, port);
		sock.connect(serverIpAddrAndPort);


		ObjectInputStream in = new ObjectInputStream(sock.getInputStream());

		MessageToBeSent hello = new MessageToBeSent();
		hello.setFrom(clientName);

		out = new ObjectOutputStream(sock.getOutputStream());
		out.writeObject(hello);
		out.flush();

		Object r = in.readObject();
		if (r instanceof MessageToBeSent s ) {
			if (s.getObject().equals("CONNECTED")) {
				System.out.println("connected!!");
				CONNECTED = true;
			} else {
				CLIENT_NAME = null;
				throw new LoginError("not connected");
			}
		} else {
			CLIENT_NAME = null;
		}
		Thread recvThread = new Thread(() -> {
			try {
				while (true) {
					Object received = in.readObject();
					System.out.println("<DEBUG> reading an object");
					if (received instanceof MessageToBeSent s) {

						// il faut prendre en compte le cas ou c'est le serveur qui n'accepte pas la connection

						System.out.println("New message from " + s.getFrom());
						System.out.println(s.getObject());
					} else if (received instanceof RequestToBeSent s) {
						if (! DNOF.dnolContainsWithCode((String)s.getObject()) ) {
							System.err.println("requested a non existant dno");
							continue;
						}
						DistinguishedNameObject dnor = DNOF.getDnoFromCode((String)s.getObject());
						if (dnor == null) {
							System.err.println("no DNO for code/name: " + s.getObject());
							continue;
						}
						DistinguishedNameObject dno = new DistinguishedNameObject(dnor.getObject(), dnor.getDn().getName(), dnor.getDn().getCode());
						System.out.println("Found a dno to send to " + s.getFrom());
						System.out.println("The getdest of the current dno is " + s.getDest() + " ob " + s.getObject());
						dno.getDn().setName(s.getFrom()); // met le nom d'utilisateur du destinataire
						out.reset();
						out.writeObject(dno);
						out.flush();

					} else if (received instanceof DistinguishedNameObject s) {
						synchronized (receivedObjects) {
							receivedObjects.add(s);
						}
					}
				}
			} catch (IOException e) {
				System.err.println(e.getMessage());
				System.err.println("probleme de connexion (potentiellement non initie)");

			} catch (ClassNotFoundException e) {
				System.err.println(e);
			}
		});
		recvThread.start();
	}

	/**Commande ADD : demande un nom puis un texte et ajoute le message à la liste du client.
	 * Le nom ne doit contenir que des lettres minuscules et ne pas être déjà utilisé.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'un élément porte déjà ce nom
	 */
	private static void addCommand(Scanner scan) throws SyntaxError, DataError, ClientError {
		if (CONNECTED) {
			System.out.println("Name:");
			String objectName = scan.nextLine();
			Pattern pattern = Pattern.compile("^[a-z]+$");
			if (!pattern.matcher(objectName).matches())
				throw new SyntaxError("Text name should only contains lowercase letters");
			if (DNOF.dnolContainsWithName(objectName))
				throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
			System.out.println("Text:");
			String objectContent = scan.nextLine();
			DNOF.createDnoFromAdd(objectName, objectContent);
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}
	}

	/**Commande FILE : demande un nom puis un chemin et ajoute le fichier à la liste du client.
	 * Le nom ne doit contenir que des lettres minuscules et ne pas être déjà utilisé.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'un élément porte déjà ce nom ou que le fichier est introuvable
	 */
	private static void fileCommand(Scanner scan) throws SyntaxError, DataError, ClientError {
		if (CONNECTED) {
			System.out.println("Name:");
			String objectName = scan.nextLine();
			Pattern pattern = Pattern.compile("^[a-z]+$");
			if (!pattern.matcher(objectName).matches())
				throw new SyntaxError("Text name should only contains lowercase letters");
			if (DNOF.dnolContainsWithName(objectName))
				throw new DataError("An element is already named \"" + objectName + "\". Delete it first with DEL");
			System.out.println("Path:");
			String objectContent = scan.nextLine();
			DNOF.createDnoFromFile(objectName, objectContent);
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}
	}

	/**Commande DEL : demande un nom et supprime l'élément correspondant de la liste du client.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws SyntaxError Lance une exception lorsque le nom ne contient pas uniquement des lettres minuscules
	 * @throws DataError Lance une exception lorsqu'aucun élément ne porte ce nom
	 */
	private static void delCommand(Scanner scan) throws SyntaxError, DataError, ClientError {
		if (CONNECTED) {
			System.out.println("Name:");
			String objectName = scan.nextLine();
			Pattern pattern = Pattern.compile("^[a-z]+$");
			if (!pattern.matcher(objectName).matches())
				throw new SyntaxError("Text name should only contains lowercase letters");
			DNOF.removeDnoFromName(objectName);
			System.out.println(objectName + " successfully deleted");
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}
	}

	/**Commande LIST : génère la liste des {@link DistinguishedName} du client afin de la synchroniser avec celle du serveur.
	 */
	private static void listCommand() throws IOException, ClientError {
		if (CONNECTED) {
			DistinguishedNameList dnl = DNOF.generateDnl();
			synchronized (out) {
				out.reset();
				out.writeObject(dnl);
				out.flush();
			}
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}

	}

	/**Commande DISPLAY : affiche le contenu de la liste du client.
	 */
	private static void displayCommand() throws ClientError {
		if (CONNECTED) {
			DNOF.displayDnol();
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}
	}

	/**Commande GET : demande un code et le client d'origine, récupère l'objet correspondant
	 * puis propose de l'afficher (V) ou de le télécharger dans un fichier (D).
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws DataError Lance une exception lorsque le téléchargement du fichier échoue
	 * @throws IOException 
	 */
	private static void getCommand(Scanner scan) throws DataError, IOException, ClientError {
		if (CONNECTED) {
			System.out.println("Code:");
			String code = scan.nextLine();
			System.out.println("From:");
			String dest = scan.nextLine();

			RequestToBeSent req = new RequestToBeSent();
			req.setObject(code);
			req.setFrom(CLIENT_NAME);
			req.setDest(dest);
			synchronized (out) {
				out.reset();
				out.writeObject(req);
				out.flush();
			}
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}

	}

	/**Commande PRIVATE : envoie un message privé à un autre client.
	 * @param scan Scanner de lecture des saisies de l'utilisateur
	 * @throws IOException 
	 */
	private static void privateCommand(Scanner scan) throws IOException, ClientError {
		if (CONNECTED) {
			System.out.println("Message:");
			String msg = scan.nextLine();
			System.out.println("To:");
			String dest = scan.nextLine();

			MessageToBeSent m = new MessageToBeSent();
			m.setDest(dest);
			m.setFrom(CLIENT_NAME);
			m.setObject(msg);
			synchronized (out) {
				out.reset();
				out.writeObject(m);
				out.flush();
			}
		} else {
			throw new ClientError("vous devez vous connecter d'abord");
		}
	}

	/**Commande QUIT : arrête la lecture des commandes et ferme la connexion avec le serveur.
	 */
	private static void quitCommand() throws IOException {
		RUNNING = false;
		if (CONNECTED) {
			System.out.println("Closing connection with server...");

			MessageToBeSent m = new MessageToBeSent();
			m.setDest("SERVER");
			m.setFrom(CLIENT_NAME);
			m.setObject("QUIT");
			synchronized (out) {
				out.reset();
				out.writeObject(m);
				out.flush();
			}
			sock.close();
		}
		System.out.println("exiting...");

	}
}
