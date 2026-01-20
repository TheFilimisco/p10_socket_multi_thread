package ex2_2;

import java.io.*;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

public class Gestor implements Runnable{
    private Socket socket;
    private InputStream in;
    private OutputStream out;
    public static AtomicInteger sumAccum = new AtomicInteger(0);

    public Gestor(Socket socket) throws IOException {
        this.socket = socket;
        this.in = socket.getInputStream();
        this.out = socket.getOutputStream();
    }


    private Integer isNumber (String str) {
        Integer num = null;
       try {
           num = Integer.parseInt(str);
           return num;
       } catch (NumberFormatException e) {
           System.out.println("Is not a number " + e.getMessage());
       }
       return num;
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

                    Integer num = isNumber(message);


                    if (message == null) {
                        System.out.println("Client disconnected abruptly or is not a Number");
                        running = false;
                        System.out.println("disconnected abruptly");
                        socket.close();
                    }

                    if (message.equals("exit") ) {
                        running = false;
                        System.out.println("The client turn off the connection.");
                        this.socket.close();
                    } else {
                        sumAccum.addAndGet(num);
                        writer.write("The sum is " + sumAccum.get());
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
