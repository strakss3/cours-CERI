package distinguishedname;

@SuppressWarnings("serial")
class StringToBeSent implements InterfaceForObjectMessage {

	String object;
	String from;
	String dest;
	
	StringToBeSent() {
		this.object = null;
		this.from = "";
		this.dest = "";
	}
	
	@Override
	public String toString() {
		return "object=" + object + ", from=" + from + ", dest=" + dest;
	}
		
	@Override
	public void display() {
		System.out.println(object);
	}

	@Override
	public Object getObject() {
		return this.object;
	}

	@Override
	public void setObject(Object object) {
		this.object = (String)object;
	}

	@Override
	public String getFrom() {
		return this.from;
	}

	@Override
	public void setFrom(String from) {
		this.from = from;
	}

	@Override
	public String getDest() {
		return this.dest;
	}

	@Override
	public void setDest(String dest) {
		this.dest = dest;
	}
}
