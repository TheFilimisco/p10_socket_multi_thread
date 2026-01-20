package example;

import java.io.IOException;
import java.net.*;

public class ServidorMultifil {
    private ServerSocket serverSocket;
    private int PORT = 65000;

    public void inicia() {
        try {
            serverSocket = new ServerSocket(PORT);
            System.out.println("Iniciat servidor al port " + serverSocket.getLocalPort());
            while (true){
                try {
                    Socket socket = serverSocket.accept();
                    Gestor gestor = new Gestor(socket);
                    new Thread(gestor).start();
                }catch (IOException e){
                    System.out.println("Error creant gestor pel client ");
                }
            }
        } catch (IOException e) {
            System.out.println("Error creant el servidor");
        }
    }
}