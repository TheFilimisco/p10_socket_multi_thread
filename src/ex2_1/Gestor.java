package ex2_1;

import java.io.*;
import java.net.Socket;

public class Gestor implements Runnable{
    private Socket socket;
    private InputStream in;
    private OutputStream out;

    public Gestor(Socket socket) throws IOException {
        this.socket = socket;
        this.in = socket.getInputStream();
        this.out = socket.getOutputStream();
    }

    @Override
    public void run() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            try {
                boolean running = true;
                while (running) {
                    String message = reader.readLine();

                    if (message == null) {
                        System.out.println("Client disconnected abruptly");
                        running = false;
                        System.out.println("disconnected abruptly");
                        socket.close();
                    }

                    if (message.equals("exit") ) {
                        running = false;
                        System.out.println("The client turn off the connection.");
                        this.socket.close();
                    } else {
                        System.out.println("The Server says " + socket.getRemoteSocketAddress() + " :" + message);
                        writer.write(message);
                        writer.newLine();
                        writer.flush();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("Server Error");
            }
        try {
            reader.close();
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
