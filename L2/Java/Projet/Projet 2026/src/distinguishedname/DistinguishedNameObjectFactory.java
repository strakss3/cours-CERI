package distinguishedname;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class DistinguishedNameObjectFactory {

	public static String USER_NAME;
	private static DistinguishedNameObjectFactory DNOF;
	public DistinguishedNameObjectList dnol;

	public static DistinguishedNameObjectFactory getInstance(String userName) {
		if (DistinguishedNameObjectFactory.DNOF == null) {
			DistinguishedNameObjectFactory.DNOF = new DistinguishedNameObjectFactory(userName);
		}
		return DistinguishedNameObjectFactory.DNOF;
	}

	private DistinguishedNameObjectFactory(String userName) {
		this.dnol = new DistinguishedNameObjectList();
		DistinguishedNameObjectFactory.USER_NAME = userName;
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
		//Penser à faire l
		String code = name;
		ObjectToBeSent object = new ObjectToBeSent();
		object.setObject(argument);
		object.setFrom(DistinguishedNameObjectFactory.USER_NAME);
		DistinguishedNameObject newDno = new DistinguishedNameObject(object, name, code);
		this.dnol.add(newDno);
	}

	public void createDnoFromFile(String argument, String name) {
		if (this.dnol.indexFromName(name) != -1) {
			//throw error
			return;
		}
		
		try {
			FileInputStream file = new FileInputStream(argument);
			ObjectToBeSent object = new ObjectToBeSent();
			object.setObject(file);
			object.setFrom(DistinguishedNameObjectFactory.USER_NAME);
			//Penser à faire l'encodage
			String code = name;
			DistinguishedNameObject newDno= new DistinguishedNameObject(object, name, code);
			this.dnol.add(newDno);
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//problème vu qu'il ny a pas de file.close()
	}

	public DistinguishedNameObject getDnoFromCode(String code) {
		return dnol.getFromCode(code);
	}

	@Override
	public String toString() {
		return "[dnol=" + dnol + "]";
	}
}
