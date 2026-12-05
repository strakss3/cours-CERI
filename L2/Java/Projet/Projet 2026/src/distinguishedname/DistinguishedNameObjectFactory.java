package distinguishedname;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

import encryptionpackage.*;

public class DistinguishedNameObjectFactory {

	public static String USER_NAME;
	public static DistinguishedNameObjectFactory DNOF;
	public final Encryption method;
	public DistinguishedNameObjectList dnol;
	public final HashMap<String, EncryptionCreator> encryptionMap = new HashMap<String, EncryptionCreator>();
	
	public static DistinguishedNameObjectFactory getInstance(String userName, String encryptionMethod, String encryptionKey) {
		if (DNOF == null) {
			DNOF = new DistinguishedNameObjectFactory(userName, encryptionMethod, encryptionKey);
		}
		return DNOF;
	}

	public DistinguishedNameObjectFactory(String userName, String encryptionMethod, String encryptionKey) {
		this.dnol = new DistinguishedNameObjectList();
		USER_NAME = userName;
		
		encryptionMap.put("Cesar", key -> new Cesar(key));
		encryptionMap.put("Vigenere", key -> new Vigenere(key));
		EncryptionCreator creator = encryptionMap.get(encryptionMethod);
		if(creator == null) {
			//throw bla bla
		}
		method = creator.create(encryptionKey);
		
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return DistinguishedNameObjectFactory.DNOF;
	}

	public void createDnoFromAdd(String name, String argument) {
		if (this.dnol.indexFromName(name) != -1) {
			//throw error
			return;
		}
		String code = method.getCodeFromName(name);
		StringToBeSent object = new StringToBeSent();
		object.setObject(argument);
		object.setFrom(USER_NAME);
		DistinguishedNameObject newDno = new DistinguishedNameObject(object, name, code);
		this.dnol.add(newDno);
	}

	public void createDnoFromFile(String name, String argument) {
		if (this.dnol.indexFromName(name) != -1) {
			//throw error
			return;
		}
		try {
			FileToBeSent object = new FileToBeSent();
			object.setObject(Files.readAllBytes(Paths.get(argument)));
			object.setFrom(USER_NAME);
			String code = method.getCodeFromName(name);
			DistinguishedNameObject newDno= new DistinguishedNameObject(object, name, code);
			this.dnol.add(newDno);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public DistinguishedNameObject getDnoFromCode(String code) {
		return dnol.getFromCode(code);
	}
	
	public boolean dnolContainsWithCode(String code) {
		return dnol.containsWithCode(code);
	}
	
	public boolean dnolContainsWithName(String code) {
		return dnol.containsWithName(code);
	}

	public void removeDnoFromName(String name) {
		dnol.removeFromName(name);
	}
	
	@Override
	public String toString() {
		return "[dnol=" + dnol + "]";
	}

	public DistinguishedNameList generateDnl() {
		return dnol.generateDnl();
	}
	
	public void displayDnol() {
		for (DistinguishedNameObject dno : dnol) {
			System.out.println(dno);
		}
	}
}
