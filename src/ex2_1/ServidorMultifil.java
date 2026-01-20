package ex2_1;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class ServidorMultifil {
    private ServerSocket serverSocket;
    private int PORT = 65000;
//    public static AtomicInteger accumulator = new AtomicInteger(0);

    public void inicia() {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Iniciat servidor al port " + PORT);
            while (true){
                try {
                    Socket socket = serverSocket.accept();
                    Thread thread = new Thread(new Gestor(socket));
                    thread.start();
//                    thread.setName("Servidor : " + accumulator.get());
//                    System.out.println(thread.getName());
//                    thread.start();
//                    accumulator.incrementAndGet();
                }catch (IOException e){
                    System.out.println("Error creant gestor pel client ");
                }
            }
        } catch (IOException e) {
            System.out.println("Error creant el servidor");
        }
    }
}