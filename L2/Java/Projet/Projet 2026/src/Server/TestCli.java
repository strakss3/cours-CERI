package Server;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TestCli {
    public static void main(String[] args) throws IOException {
        System.out.println("client");
        int port = 6767;

        ArrayList<String> friends = new ArrayList<>(List.of("Alice", "Bob"));
        Linformation info = new Linformation(22, "John", "cook, sport", friends);

        Socket sock = new Socket();
        InetSocketAddress serverIpAddrAndPort = new InetSocketAddress("localhost", port);
        sock.connect(serverIpAddrAndPort);

//        BufferedWriter out = new BufferedWriter(
//                new OutputStreamWriter(sock.getOutputStream(), StandardCharsets.UTF_8)
//        );
        //out.write("hello from client");
        //out.flush();


        Thread sendThread = new Thread(() -> {
            try {
                BufferedReader reader =new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
                ObjectOutputStream out = new ObjectOutputStream(sock.getOutputStream());
                String n;
                while ((n = reader.readLine()) != null) {
                    out.reset();
                    info.setName(n);

                    out.writeObject(info);
                    out.flush();

                }
            } catch (IOException e) {
                System.out.println("Send error: " + e.getMessage());
            }
        });
        sendThread.start();

        Thread recvThread = new Thread(() -> {
            try {
                ObjectInputStream in = new ObjectInputStream(sock.getInputStream());
                while (true) {
                    Object received = in.readObject();
                    if (received instanceof Linformation tmp) {
                        System.out.println("received: " + tmp);
                        //if (info.getName())
                    }
                }
            } catch (Exception e) {
                System.out.println(e);
            }
        });
        recvThread.start();

    }
}
