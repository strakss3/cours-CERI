package distinguishedname;

import java.io.FileOutputStream;
import java.io.IOException;

import exceptionpackage.DataError;

public class MessageToBeSent implements InterfaceForObjectMessage {
	private static final long serialVersionUID = 1L;
	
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
		System.out.println("Private message from \"" + from + "\" to \"" + dest + "\"");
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
	
	@Override
	public void downloadObject(String path) throws DataError {
		try(FileOutputStream file = new FileOutputStream(path)) {
			file.write(this.object.getBytes());
		}
		catch (IOException e) {
			throw new DataError("Something went wrong during downloading");
		}
	}
}
