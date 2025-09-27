import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServerThread extends Thread{
    public static List<ServerThread> serverThreadList = new ArrayList<>();
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private String nameClient;

    public ServerThread(Socket socket){
        this.socket = socket;
        this.serverThreadList.add(this);
    }

    public void run(){
        try{
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(socket.getOutputStream(), true);

            this.nameClient = in.readLine();
            System.out.println(nameClient + " conectado ao chat!");
            broadCast(nameClient + " entrou no chat!");

            String msg;
            while ((msg = in.readLine()) != null){
                broadCast(nameClient + ": " + msg);
            }

            in.close();
            out.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            serverThreadList.remove(this);
            broadCast(nameClient + " saiu do chat.");
        }
    }

    private void broadCast(String msg){
        for(ServerThread serverThread : serverThreadList){
            serverThread.out.println(msg);
        }
    }

    public Socket getSocket() {
        return socket;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }
}
