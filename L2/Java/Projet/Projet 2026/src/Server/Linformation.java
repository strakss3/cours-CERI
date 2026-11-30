package Server;

import java.io.*;
import java.util.ArrayList;

public class Linformation implements Serializable {
    private int age;
    private String name;
    private String prefs;
    private ArrayList<String> friends;

    public Linformation(int nage, String nname, String nprefs, ArrayList<String> nfriends) {
        age = nage;
        name = nname;
        prefs = nprefs;
        friends = nfriends;
    }

    String getName() {
        return name;
    }

    void setName(String n) {
        name = n;
    }


    ArrayList<String> getFriends() {
        return friends;
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();

    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();

        if (age < 0) {
            throw new IOException("Invalid deserialized age: " + age);
        }
        if (friends == null) {
            friends = new ArrayList<>();
        }
    }

    private void readObjectNoData() throws ObjectStreamException {
        this.age = 0;
        this.name = "";
        this.prefs = "";
        this.friends = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Linformation{name='" + name + "', age=" + age +
                ", prefs='" + prefs + "', friends=" + friends + "}";
    }
}