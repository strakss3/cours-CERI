package distinguishedname;
import java.io.Serializable;

public class DistinguishedNameObject implements Serializable {

	public DistinguishedName dn;
	public ObjectToBeSent object;

	public DistinguishedNameObject(ObjectToBeSent object, String name, String code) {
		super();
		this.dn = new DistinguishedName(name, code);
		this.object = object;
	}

	@Override
	public String toString() {
		return "DistinguishedNameObject [" + dn + ", " + object + "]";
	}
}
