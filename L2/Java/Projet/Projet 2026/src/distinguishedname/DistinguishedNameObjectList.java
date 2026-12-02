package distinguishedname;

import java.util.ArrayList;
import java.util.Collection;

public class DistinguishedNameObjectList extends ArrayList<DistinguishedNameObject> {

	public DistinguishedNameObjectList() {
	}

	public DistinguishedNameObjectList(int initialCapacity) {
		super(initialCapacity);
	}

	public DistinguishedNameObjectList(Collection<? extends DistinguishedNameObject> c) {
		super(c);
	}
	
	public ArrayList<DistinguishedName> generateDnl() {
		ArrayList<DistinguishedName> listDnl = new ArrayList<DistinguishedName>();
		for(int i = 0 ; i < size() ; i++) {
			listDnl.add(get(i).dn);
		}
		return listDnl;
	}
	
	public int indexFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code == code) return i;
		}
		return -1;
	}
	
	public int indexFromName(String name) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.name == name) return i;
		}
		return -1;
	}
	
	public void removeFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if (get(i).dn.code == code) {
				remove(i);
				break;
			}
		}
	}

	public DistinguishedNameObject getFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code == code) {
				return get(i);
			}
		}
		return null;
	}
	
	
}
