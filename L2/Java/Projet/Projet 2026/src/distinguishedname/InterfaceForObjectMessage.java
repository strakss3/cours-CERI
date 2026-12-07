package distinguishedname;

import java.io.Serializable;

import exceptionpackage.DataError;

public interface InterfaceForObjectMessage extends Serializable {
	public void display();
	public Object getObject();
	public void setObject(Object object);
	public String getFrom();
	public void setFrom(String from);
	public String getDest();
	public void setDest(String dest);
	public void downloadObject(String path) throws DataError;
}
