package ex2_2;

import java.io.*;
import java.net.Socket;


public class Client implements Runnable {
    private Socket socket;

    private void connectaAServidor() throws IOException {
        socket = new Socket("localhost", 65000);
//        System.out.println("Connectat a servidor " + socket.getRemoteSocketAddress());
    }


    private void sendData(String message,OutputStream out) throws IOException {
        PrintWriter printWriter = new PrintWriter(out, true);
        printWriter.println(message);
    }

    private String llegeixMissatgeDelServidor(InputStream in) throws IOException {
        String missatge = "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        missatge = reader.readLine();
        return missatge;
    }

    private void desconnecta(){
        try {
            this.socket.shutdownInput();
            this.socket.shutdownOutput();
            this.socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String generatePhrase() {
        String[] phrases = {"You're good", "Good day", "You're the best", "You're cool", "exit"};
        return phrases[(int) (Math.random() * phrases.length)];
    }

    private String generateNumber() {
        String[] phrases = {"1", "2", "3", "4", "5", "6", "7", "8", "9","10", "exit"};
        return phrases[(int) (Math.random() * phrases.length)];
    }

    @Override
    public void run() {
        try {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            connectaAServidor();
            OutputStream outputStream = socket.getOutputStream();
            InputStream inputStream = socket.getInputStream();

            String message = generateNumber();

            while (!message.equalsIgnoreCase("exit")) {
                System.out.println("The client says: " + message);
                sendData(message,outputStream);
                System.out.println("Server says: " + llegeixMissatgeDelServidor(inputStream));
                message = generateNumber();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            sendData("exit",outputStream);
            desconnecta();
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
