package distinguishedname;
import java.io.Serializable;

@SuppressWarnings("serial")
public class DistinguishedNameObject implements Serializable {

	public DistinguishedName dn;
	public InterfaceForObjectMessage object;

	DistinguishedNameObject(Object object, String name, String code) {
		this.dn = new DistinguishedName(name, code);
		this.object = (InterfaceForObjectMessage)object;
	}

	@Override
	public String toString() {
		return "DistinguishedNameObject [" + dn + ", " + object + "]";
	}
}
