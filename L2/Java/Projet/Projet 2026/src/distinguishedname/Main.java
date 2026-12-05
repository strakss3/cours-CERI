package distinguishedname;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Main {

	public static void main(String[] args) {
//		DistinguishedNameObjectFactory dnof = DistinguishedNameObjectFactory.getInstance("a", "Cesar", "4");
//		dnof.createDnoFromAdd("Salut", "un");			//code : gb
//		dnof.createDnoFromAdd("Salut encore", "deux");	//code : pslz
//		dnof.createDnoFromAdd("Salut test", "trois");	//code : fffkz
//		dnof.createDnoFromFile("test.txt", "quatre");	//code : cirvym
//
//
//		System.out.println(dnof);
//		DistinguishedNameObject dno = dnof.getDnoFromCode("cirvym");
//		InterfaceForObjectMessage rtbs = new RequestToBeSent();
//		rtbs.setObject("yep");
//		
//		dno.object.display();
//
//		try(ObjectOutputStream s = new ObjectOutputStream(new FileOutputStream(" MyFile"))) {
//			s.writeObject(dnof.dnol.generateDnl());
//		}
//		catch(Exception e) {
//			e.printStackTrace();
//		}
//
//		try(ObjectInputStream s = new ObjectInputStream(new FileInputStream("MyFile"))) {
//			DistinguishedNameList o = (DistinguishedNameList)s.readObject();
//			System.out.println(o);
//		}
//		catch (Exception e) {
//			e.printStackTrace();
//		}



		//To do :
		//faire les exception
		//faire la visibilité
		//java doc
	}
}
