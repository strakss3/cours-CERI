package distinguishedname;

public class DistinguishedName {

	String name;
	String code;
	
	public DistinguishedName(String name, String code) {
		super();
		this.name = name;
		this.code = code;
	}

	@Override
	public String toString() {
		return "name=" + name + ", code=" + code;
	}
}
