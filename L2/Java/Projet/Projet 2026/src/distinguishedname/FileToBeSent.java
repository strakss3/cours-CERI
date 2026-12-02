package distinguishedname;

@SuppressWarnings("serial")
class FileToBeSent implements InterfaceForObjectMessage {

	byte[] object;
	String from;
	String dest;

	FileToBeSent() {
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
		System.out.println(new String(object));
	}

	@Override
	public Object getObject() {
		return this.object;
	}

	@Override
	public void setObject(Object object) {
		this.object = (byte[])object;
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
