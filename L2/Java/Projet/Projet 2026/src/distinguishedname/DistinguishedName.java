package distinguishedname;

import java.io.Serializable;

@SuppressWarnings("serial")
public class DistinguishedName implements Serializable {

	public String name;
	public String code;
	
	public DistinguishedName(String name, String code) {
		this.name = name;
		this.code = code;
	}

	@Override
	public String toString() {
		return "Name: " + name + ", Code: " + code;
	}
}
