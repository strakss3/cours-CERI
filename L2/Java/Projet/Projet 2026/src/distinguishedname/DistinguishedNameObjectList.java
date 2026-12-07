package distinguishedname;

import java.util.ArrayList;
import java.util.Collection;

import exceptionpackage.DataError;

public class DistinguishedNameObjectList extends ArrayList<DistinguishedNameObject> {
	private static final long serialVersionUID = 1L;
	
	public DistinguishedNameObjectList() {
	}

	public DistinguishedNameList generateDnl() {
		DistinguishedNameList listDnl = new DistinguishedNameList();
		for(int i = 0 ; i < size() ; i++) {
			listDnl.add(get(i).dn);
		}
		return listDnl;
	}
	
	public int indexFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code.equals(code)) return i;
		}
		return -1;
	}
	
	public int indexFromName(String name) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.name.equals(name)) return i;
		}
		return -1;
	}
	
	public boolean containsWithCode(String code) {
		return indexFromCode(code) != -1;
	}
	
	public boolean containsWithName(String code) {
		return indexFromName(code) != -1;
	}
	
	public void removeFromName(String name) throws DataError{
		for(int i = 0 ; i < size() ; i++) {
			if (get(i).dn.name.equals(name)) {
				remove(i);
				return;
			}
		}
		throw new DataError("No elements removed");
	}

	public DistinguishedNameObject getFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).dn.code.equals(code)) {
				return get(i);
			}
		}
		return null;
	}
}