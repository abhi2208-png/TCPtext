import java.io.*;
import java.net.*;

class client {
    public static void main(String[] args) throws IOException {
        final String SERVER_HOST ="localhost";
        final int SERVER_PORT =12345;

        Socket connectionSocket = new Socket(SERVER_HOST, SERVER_PORT);
        BufferedReader inputFromServer = new BufferedReader(
                new InputStreamReader(connectionSocket.getInputStream()));
        PrintWriter outputToServer =new PrintWriter(connectionSocket.getOutputStream(), true);
        BufferedReader userInputReader =new BufferedReader(new InputStreamReader(System.in));

        String serverMessage, clientMessage;

        while (true) {
            System.out.print("You>");
            clientMessage = userInputReader.readLine();
            outputToServer.println(clientMessage);

            if ("bye".equalsIgnoreCase(clientMessage)) {
                System.out.println("Chat ended by you.");
                break;
            }

            serverMessage=inputFromServer.readLine();
            if (serverMessage==null || "bye".equalsIgnoreCase(serverMessage)) {
                System.out.println("Chat ended by server.");
                break;
            }

            System.out.println("Server>" + serverMessage);
        }
        connectionSocket.close();
        System.out.println("Disconnected from server.");
    }
}