package distinguishedname;

import java.io.FileInputStream;
import java.io.IOException;

public class ObjectToBeSent implements InterfaceForObjectMessage {

	public Object object;
	public String from;
	public String dest;
	
	public ObjectToBeSent() {
		super();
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
		if (object instanceof String) {			
			System.out.println(object);
		}
		else if (object instanceof FileInputStream) {
			int c;
			try {
				while((c = ((FileInputStream)object).read()) != -1) {					
					System.out.print((char)c);
				}
				System.out.println();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else {
			//throw error
		}
		
	}
	
	@Override
	public Object getObject() {
		return this.object;
	}

	@Override
	public void setObject(Object object) {
		this.object = object;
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
