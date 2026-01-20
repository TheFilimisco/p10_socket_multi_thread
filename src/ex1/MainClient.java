package ex1;

import java.io.IOException;

public class MainClient {
    public static void main(String[] args) throws IOException {
        for (int i = 0; i < 20; i++) {
            Client client = new Client();
            new Thread(client).start();

        }
    }
}
