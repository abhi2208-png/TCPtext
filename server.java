import java.io.*;
import java.net.*;

class server {
    public static void main(String[] args) throws IOException {
        final int SERVER_PORT=12345;

        ServerSocket serverSocket=new ServerSocket(SERVER_PORT);
        System.out.println("Waiting for a client on port " + SERVER_PORT + "...");

        Socket connectionSocket=serverSocket.accept();
        System.out.println("Connected: "+connectionSocket.getInetAddress());

        BufferedReader inputFromClient=new BufferedReader(new InputStreamReader(connectionSocket.getInputStream()));
        PrintWriter outputToClient=new PrintWriter(connectionSocket.getOutputStream(), true);
        BufferedReader userInputReader = new BufferedReader(new InputStreamReader(System.in));

        String clientMessage, serverMessage;

        while (true) {
            clientMessage=inputFromClient.readLine();
            if (clientMessage==null || "bye".equalsIgnoreCase(clientMessage)) {
                System.out.println("Client ended the chat.");
                break;
            }
            System.out.println("Client>" + clientMessage);

            System.out.print("Server> ");
            serverMessage=userInputReader.readLine();
            outputToClient.println(serverMessage);

            if ("bye".equalsIgnoreCase(serverMessage)) {
                System.out.println("Chat ended by server.");
                break;
            }
        }

        connectionSocket.close();
        serverSocket.close();
        System.out.println("Disconnected");
    }
}