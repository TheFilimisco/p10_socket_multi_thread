package ex2;

import java.io.*;
import java.net.Socket;

public class Gestor implements Runnable{
    private Socket socket;
    private InputStream in;
    private OutputStream out;

    public Gestor(Socket socket) throws IOException {
        this.socket = socket;
        System.out.println("Creat nou client ");
        this.in = socket.getInputStream();
        this.out = socket.getOutputStream();
    }

    private String generatePhrase() {
        String[] phrases = {"You're good", "Good day", "You're the best", "You're cool"};
        return phrases[(int) (Math.random() * phrases.length)];
    }

    @Override
    public void run() {
        System.out.println("Atenent al client ");
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
        try {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            writer.write(generatePhrase());
            writer.newLine();
            writer.flush();
            this.socket.shutdownInput();
            this.socket.shutdownOutput();
            this.socket.close();
        } catch (IOException e) {
            System.out.println("Error escrivint al client ");
        }
        System.out.println("FI atenent al client ");

    }
}
