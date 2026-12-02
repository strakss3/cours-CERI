package distinguishedname;

import java.nio.file.Files;
import java.nio.file.Paths;
import encryptionpackage.*;

public class DistinguishedNameObjectFactory {

	private static String USER_NAME;
	private static DistinguishedNameObjectFactory DNOF;
	private final Encryption method = new Vigenere("morchid");
	public DistinguishedNameObjectList dnol;
	

	public static DistinguishedNameObjectFactory getInstance(String userName) {
		if (DistinguishedNameObjectFactory.DNOF == null) {
			DistinguishedNameObjectFactory.DNOF = new DistinguishedNameObjectFactory(userName);
		}
		return DistinguishedNameObjectFactory.DNOF;
	}

	private DistinguishedNameObjectFactory(String userName) {
		this.dnol = new DistinguishedNameObjectList();
		USER_NAME = userName;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		return DistinguishedNameObjectFactory.DNOF;
	}

	public void createDnoFromAdd(String argument, String name) {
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

	public void createDnoFromFile(String argument, String name) {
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

	@Override
	public String toString() {
		return "[dnol=" + dnol + "]";
	}
}
