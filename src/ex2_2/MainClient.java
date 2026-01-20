package ex2_2;

import java.io.IOException;

public class MainClient {
    public static void main(String[] args) throws IOException, InterruptedException {
//        for (int i = 0; i < 20; i++) {
//            Client client = new Client();
//            new Thread(client).start();
//        }
        while (true) {
            Thread.sleep(1000);
            Client client = new Client();
            try {
                new Thread(client).start();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
