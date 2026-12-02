package distinguishedname;

public class Main {

	public static void main(String[] args) {
		DistinguishedNameObjectFactory dnof = DistinguishedNameObjectFactory.getInstance("a");
		dnof.createDnoFromAdd("Salut", "un");			//code : gb
		dnof.createDnoFromAdd("Salut encore", "deux");	//code : pslz
		dnof.createDnoFromAdd("Salut test", "trois");	//code : fffkz
		dnof.createDnoFromFile("test.txt", "quatre");	//code : cirvym
		
		
		System.out.println(dnof);
		DistinguishedNameObject dno = dnof.getDnoFromCode("cirvym");
		dno.object.display();
		
		//To do :
		//changer la manière de faire le chiffrement
		//tester la serialisation
		//faire la visibilité
		//faire les exception
	}
}
