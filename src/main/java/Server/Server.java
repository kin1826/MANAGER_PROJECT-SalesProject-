package Server;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {
    private static final int PORT = 8888;
    private final ServerSocket serverSocket;
    private final ExecutorService pool;

    // map username -> handler, để điều hướng message
    public static ConcurrentHashMap<String, ClientHandler> userMap = new ConcurrentHashMap<>();

    public Server(int port) {
        try {
            serverSocket = new ServerSocket(port);
            pool = Executors.newCachedThreadPool();
        } catch (IOException e) {
            throw new RuntimeException("Không thể mở cổng " + port, e);
        }
    }

    public void start() {
        System.out.println("Server started on port " + PORT + ", waiting for clients...");
        try {
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New connection from " + clientSocket.getRemoteSocketAddress());
                pool.execute(new ClientHandler(clientSocket));
            }
        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi chấp nhận kết nối", e);
        }
    }

    public static void main(String[] args) {
        new Server(PORT).start();
    }
}

class ClientHandler implements Runnable {
    private final Socket socket;
    private final DataInputStream in;
    private final DataOutputStream out;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
        try {
            in  = new DataInputStream(socket.getInputStream());
            out = new DataOutputStream(socket.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException("Lỗi tạo luồng I/O cho client", e);
        }
    }

    @Override
    public void run() {
        try {
            // 1. Nhập username
            username = in.readUTF().trim();
            // Nếu trùng username thì yêu cầu nhập lại
            while (Server.userMap.containsKey(username)) {
                username = in.readUTF().trim();
            }
            Server.userMap.put(username, this);
            System.out.println(username + " joined the chat.");

            Scanner scanner = new Scanner(System.in);
            while (true) {
                String mes = in.readUTF();
                if (mes.equals("11*table*join*11")) {
                    broadcast("11*table*join*12");
                } else if (mes.equals("11*table*leave*11")) {
                    broadcast("11*table*leave*12");
                } else if (mes.equals("22*change*status*bill*22")) {
                    broadcast("22*change*status*bill*23");
                } else {
                    broadcast(mes);
                    System.out.println(username + " : " + mes);
                }
            }
        } catch (IOException e) {
            System.out.println("Connection with " + username + " lost.");
        } finally {
            Server.userMap.remove(username);
            try { socket.close(); } catch (IOException ignored) {}
            System.out.println(username + " has disconnected.");
        }
    }

    private void broadcast(String msg) {
        Server.userMap.forEach((user, handler) -> {
            try {
                handler.out.writeUTF(msg);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}

