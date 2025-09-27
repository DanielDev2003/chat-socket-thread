import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        String name = args[0];
        try (
                Socket clientSocket = new Socket("localhost", 4444);
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        ){
            out.println(name);

            new Thread(new Runnable() {
                @Override
                public void run() {
                    String msgForGroup;

                    try {
                        while (clientSocket.isConnected()){
                            msgForGroup = in.readLine();
                            System.out.println(msgForGroup);
                        }
                    } catch (IOException e) {
                        System.out.println("Conexao encerrada com o servidor.");
                    }
                }
            }).start();

            String msg;
            while (true) {
                msg = stdIn.readLine();

                if (msg == null || msg.equalsIgnoreCase("sair")) {
                    break;
                }

                out.println(msg);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
