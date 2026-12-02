package distinguishedname;

public class Main {

	public static void main(String[] args) {
		DistinguishedNameObjectFactory dnof = DistinguishedNameObjectFactory.getInstance("a");
		dnof.createDnoFromAdd("Salut", "mess1");
		dnof.createDnoFromAdd("Salut encore", "mess5");
		dnof.createDnoFromAdd("Salut test", "mess1");
		dnof.createDnoFromFile("test.txt", "fileeee");
		
		
		System.out.println(dnof);
		DistinguishedNameObject dno = dnof.getDnoFromCode("fileeee");
		System.out.println("oui ?");
		dno.object.display();
		System.out.println("oui ?");
		
	}
}
