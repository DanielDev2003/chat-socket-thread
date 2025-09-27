import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 4444;

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PORT)){
            System.out.println("Servidor ouvindo na porta - " + PORT);
            while (true){
                Socket clientSocket = serverSocket.accept();
                new ServerThread(clientSocket).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
