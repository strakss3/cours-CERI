package Server;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MainServer {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("server");

        HashMap<String, ArrayList<String>> fradlist;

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
                    throw new RuntimeException(e);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }, "client" + threadCount);
            threadCount++;
            threads.add(t);
            t.start();
            //handleDialog(sock);

        }
        //sock.close();

    }

    static void handleDialog(Socket sock) throws IOException, ClassNotFoundException {
        System.out.println(sock.toString());

        Thread recvThread = new Thread(() -> {
            try {
                ObjectInputStream in = new ObjectInputStream(sock.getInputStream());
                while (true) {
                    Object received = in.readObject();
                    if (received instanceof Linformation info) {
                        System.out.println("received: " + info);
                        //if (info.getName())
                    }
                }
            } catch (IOException | ClassNotFoundException e) {

            }
        });
        recvThread.start();

        Thread sendThread = new Thread(() -> {
            try {
                BufferedReader reader =new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
                ObjectOutputStream out = new ObjectOutputStream(sock.getOutputStream());
                String n;
                while ((n = reader.readLine()) != null) {
                    out.reset();

                    ArrayList<String> t = new ArrayList<>();
                    t.add("Alice");
                    t.add("Bob");
                    out.writeObject(new Linformation(6, "ei", "banana", t));
                    out.flush();

                }
            } catch (IOException e) {
                System.out.println("Send error: " + e.getMessage());
            }
        });
        sendThread.start();




//        BufferedReader in = new BufferedReader(
//                new InputStreamReader(sock.getInputStream(), StandardCharsets.UTF_8)
//        );
//        String line;
//        while ((line = in.readLine()) != null) {
//            System.out.print(line);
//        }
    }
}
