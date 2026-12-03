package distinguishedname;

@SuppressWarnings("serial")
public class MessageToBeSent implements InterfaceForObjectMessage {

	public String object;
	public String from;
	public String dest;
	
	public MessageToBeSent() {
		this.object = null;
		this.from = "";
		this.dest = "";
	}

	@Override
	public String toString() {
		return "RequestToBeSent [object=" + object + ", from=" + from + ", dest=" + dest + "]";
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
