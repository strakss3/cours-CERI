package distinguishedname;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DistinguishedName implements Serializable {

	String name;
	String code;
	
	DistinguishedName(String name, String code) {
		this.name = name;
		this.code = code;
	}

	@Override
	public String toString() {
		return "name=" + name + ", code=" + code;
	}
}
