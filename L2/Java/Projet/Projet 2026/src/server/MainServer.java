package server;

import java.awt.desktop.SystemSleepEvent;
import java.io.*;
import java.lang.reflect.Array;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import distinguishedname.DistinguishedName;
import distinguishedname.DistinguishedNameList;
import distinguishedname.DistinguishedNameObject;
import distinguishedname.MessageToBeSent;
import distinguishedname.RequestToBeSent;
import distinguishedname.StringToBeSent;
import exceptionpackage.LoginError;
import exceptionpackage.ServerError;

import java.io.Serializable;
import java.util.Objects;

class Quintuplet<A, B, C, D, E> implements Serializable {
	private static final long serialVersionUID = 1L;
	
    private A first;
    private B second;
    private C third;
    private D fourth;
    private E fifth;

    public Quintuplet(A first, B second, C third, D fourth, E fifth) {
        this.first = first;
        this.second = second;
        this.third = third;
        this.fourth = fourth;
        this.fifth = fifth;
    }

    public A getFirst()  { return first; }
    public B getSecond() { return second; }
    public C getThird()  { return third; }
    public D getFourth() { return fourth; }
    public E getFifth()  { return fifth; }

    public void setFirst(A first)    { this.first = first; }
    public void setSecond(B second)  { this.second = second; }
    public void setThird(C third)    { this.third = third; }
    public void setFourth(D fourth)  { this.fourth = fourth; }
    public void setFifth(E fifth)    { this.fifth = fifth; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Quintuplet<?, ?, ?, ?, ?> q)) return false;
        return Objects.equals(first, q.first) && Objects.equals(second, q.second)
                && Objects.equals(third, q.third) && Objects.equals(fourth, q.fourth)
                && Objects.equals(fifth, q.fifth);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, second, third, fourth, fifth);
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ", " + third + ", " + fourth + ", " + fifth + ")";
    }
}

class Pair<T1, T2> {
    private T1 first;
    private T2 second;
    public Pair(T1 f, T2 s) {
        first = f;
        second = s;
    }

    public T2 getSecond() {
        return second;
    }

    public void setSecond(T2 second) {
        this.second = second;
    }

    public T1 getFirst() {
        return first;
    }

    public void setFirst(T1 first) {
        this.first = first;
    }
}



public class MainServer {
    static HashMap<String, Quintuplet<Socket, DistinguishedNameList, ArrayList<MessageToBeSent>, ArrayList<RequestToBeSent>, ArrayList<DistinguishedNameObject>>> global = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("server");

        try {
            ServerSocket servSock = new ServerSocket();
            Socket sock;


            ArrayList<Thread> threads = new ArrayList<>(List.of());
            int threadCount = 0;
            int port = 6767;
            int tailleFileAttente = 4;

            InetSocketAddress ipAddrAndPort;
            ipAddrAndPort = new InetSocketAddress(port);
            servSock.bind(ipAddrAndPort, tailleFileAttente);
            while (true) {
                sock = servSock.accept();

                Socket finalSock = sock;
                Thread t = new Thread(() -> {
                    try {
                        handleDialog(finalSock);
                    } catch (IOException e) {
                        System.err.println("io exception: " + e);
                    } catch (ClassNotFoundException e) {
                        System.err.println("class not found exception : " + e);
                    } catch (LoginError e) {
                        System.err.println("cound't connect with this user name : " + e);
                    }

                }, "client" + threadCount);
                threadCount++;
                threads.add(t);
                t.start();
                //handleDialog(sock);

            }
            //sock.close();
        } catch (IOException e) {
            System.err.println("erreur lors de la creation du server socket");
        }

    }


    static void handleDialog(Socket sock) throws IOException, ClassNotFoundException, LoginError {
        System.out.println(sock.toString());

        Thread recvThread = new Thread(() -> {
            try {
                ObjectOutputStream out = new ObjectOutputStream(sock.getOutputStream());

                ObjectInputStream in = new ObjectInputStream(sock.getInputStream());
            try {
                String userName = "";

                Object r = in.readObject();

                // en attente du nom d'utilisateur
                synchronized (global) {
                    if (r instanceof MessageToBeSent s) {
                        System.out.println(s);

                        userName = s.getFrom();
                        if (global.get(userName) != null || userName.equals("SERVER")) {
                            throw new LoginError("utilisateur deja existant");
                        }
                        global.put(userName, new Quintuplet<>(sock, new DistinguishedNameList(),
                                new ArrayList<MessageToBeSent>(), new ArrayList<RequestToBeSent>(),
                                new ArrayList<DistinguishedNameObject>()));
                    } else {
                        System.out.println("error wrong name ");
                        throw new LoginError("c'est pas bien");
                    }
                }
                System.out.println(userName + " connected!");

                MessageToBeSent ack = new MessageToBeSent();
                ack.setDest(userName);
                ack.setObject("CONNECTED");
                out.reset();
                out.writeObject(ack);
                out.flush();

                startSendThread(out, userName);

                while (true) {
                    Object received = in.readObject();
                    System.out.println("reading an object");
                    synchronized (global) {
                        if (received instanceof MessageToBeSent s) { // recoie un message prive
                            if (s.getDest().equals("SERVER") && s.getObject().equals("QUIT")) {
                                // le client quite le serveur
                                global.remove(s.getFrom());
                                System.out.println(s.getFrom() + " s'est deconnecte");
                                sock.close();
                                Thread.currentThread().interrupt();
                            } else {
                                global.get(s.getDest()).getThird().add(s);
                                System.out.println("recoie message");
                            }
                        } else if (received instanceof DistinguishedNameList s) { // recoie une synchronization de DNL (commande LIST)
                            global.get(userName).setSecond(s);
                            System.out.println("recoie dnl");
                        } else if (received instanceof DistinguishedNameObject s) { // recoie un DNO qui doit etre envoyer a celui qui l'a demande
                            var target = global.get(s.getDn().getName());
                            if (target != null) {
                                target.getFifth().add(s);
                                System.out.println("recoie dno, forwarded to " + s.getDn().getName());
                            } else {
                                System.out.println("dno for unknown user " + s.getDn().getName() + ", dropped");
                            }

//                            global.get(s.getDn().getName()).getFifth().add(s);
                            System.out.println("recoie dno");
                        } else if (received instanceof RequestToBeSent s) { // fait une demande pour recevoir une DNO
                            if (global.get(s.getDest()) == null) {
                                // pas de destinataire

                                throw new ServerError("unkown destination");

                            }
                            global.get(s.getDest()).getFourth().add(s);
                            System.out.println("recoie dnorequest");
                        }

                        global.notifyAll();
                    }


                }
            } catch (LoginError e) {
                System.out.println("wrong name");
                MessageToBeSent m = new MessageToBeSent();
                m.setObject(e.toString());
                m.setFrom("SERVER");
                out.reset();
                out.writeObject(m);
                out.flush();
//                Thread.currentThread().interrupt();
            } catch (ClassNotFoundException e) {
                System.err.println("la classe n'est pas trouve, c'est pas normal");
                Thread.currentThread().interrupt();
            } catch (IOException e) {
                System.err.println("probleme avec l'IO");
                Thread.currentThread().interrupt();
            } catch (ServerError e) {
                MessageToBeSent m = new MessageToBeSent();
                m.setObject("unkown destination");
                m.setFrom("SERVER");
                out.reset();
                out.writeObject(m);
                out.flush();
            }
        } catch (IOException e) {
                System.err.println("probleme avec l'IO");
                Thread.currentThread().interrupt();
        }}

        );
        recvThread.start();

    }

    static void startSendThread(ObjectOutputStream out, String me) {
        new Thread(() -> {
            try {
                while (true) {
                    //List<Object> toSend = new ArrayList<>();

                    synchronized (global) {
                        Quintuplet<Socket, DistinguishedNameList, ArrayList<MessageToBeSent>, ArrayList<RequestToBeSent>, ArrayList<DistinguishedNameObject>> mine = global.get(me);
                        if (mine == null) return; // il n'y a plus le client

                        // attend jusqu'a se qu'on le reveille (et libere la ressource global)
                        while (mine.getThird().isEmpty()
                                && mine.getFourth().isEmpty()
                                && mine.getFifth().isEmpty()) {
                            global.wait();
                        }

                        if (! mine.getThird().isEmpty()) { // mp

                            while (! mine.getThird().isEmpty()) {
                                MessageToBeSent tmp = mine.getThird().removeFirst();

                                out.reset();
                                out.writeObject(tmp);
                                out.flush();
                            }

                            mine.getThird().clear();
                        }
                        if (! mine.getFourth().isEmpty()) { // dnorequest
                            while (! mine.getFourth().isEmpty()) {
                                RequestToBeSent tmp = mine.getFourth().removeFirst();
                                System.out.println("send a dno req : " + tmp);
                                out.reset();
                                out.writeObject(tmp);
                                out.flush();
                            }
                            mine.getFourth().clear();
                        }
                        if (! mine.getFifth().isEmpty()) { // dno
                            while (! mine.getFifth().isEmpty()) {
                                DistinguishedNameObject tmp = mine.getFifth().removeFirst();
                                System.out.println("send a dno : " + tmp);
                                out.reset();
                                out.writeObject(tmp);
                                out.flush();
                            }
                            mine.getFifth().clear();
                        }
                    }
                }
            }  catch (IOException e) {
                Thread.currentThread().interrupt();
                System.err.println("probleme avec l'IO " + e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("probleme d'interruption " + e);
            }
        }, me).start();
    }
}
