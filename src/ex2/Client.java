package ex2;

import java.io.*;
import java.net.Socket;


public class Client implements Runnable {
    private Socket socket;

    public void connectaAServidor() throws IOException {
        socket = new Socket("localhost", 65000);
        System.out.println("Connectat a servidor " + socket.getRemoteSocketAddress());
    }



    public String llegeixMissatgeDelServidor(InputStream in) throws IOException {
        String missatge = "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        missatge = reader.readLine();
        return missatge;
    }

    public void desconnecta(){
        try {
            this.socket.shutdownInput();
            this.socket.shutdownOutput();
            this.socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
            InputStream inputStream = socket.getInputStream();
//            OutputStream outputStream = socket.getOutputStream();
            System.out.println(llegeixMissatgeDelServidor(inputStream));
            desconnecta();
        }catch (IOException e){
            e.printStackTrace();
        }

    }
}
