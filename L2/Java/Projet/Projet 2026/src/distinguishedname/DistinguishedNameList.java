package distinguishedname;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;

@SuppressWarnings("serial")
public class DistinguishedNameList extends ArrayList<DistinguishedName> implements Serializable {

	public DistinguishedNameList() {
	}

	public DistinguishedNameList(int initialCapacity) {
		super(initialCapacity);
	}

	public DistinguishedNameList(Collection<? extends DistinguishedName> c) {
		super(c);
	}

	public int indexFromCode(String code) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).code.equals(code)) return i;
		}
		return -1;
	}
	
	public int indexFromName(String name) {
		for(int i = 0 ; i < size() ; i++) {
			if(get(i).name.equals(name)) return i;
		}
		return -1;
	}
}
