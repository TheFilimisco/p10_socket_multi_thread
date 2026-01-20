package ex2;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class ServidorMultifil {
    private ServerSocket serverSocket;
    private int PORT = 65000;
    public static AtomicInteger accumulator = new AtomicInteger(0);

    public void inicia() {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Iniciat servidor al port " + serverSocket.getLocalPort());
            while (true){
                try {
                    Socket socket = serverSocket.accept();
                    Gestor gestor = new Gestor(socket);
                    new Thread(gestor).start();
//                    accumulator.incrementAndGet();
//                    System.out.println("Acummlator of Clients: " + accumulator);
                }catch (IOException e){
                    System.out.println("Error creant gestor pel client ");
                }
            }
        } catch (IOException e) {
            System.out.println("Error creant el servidor");
        }
    }
}