package ru.university;
import java.io.*;
import java.net.*;

public class NetworkScanner {

    private static final String DEFAULT_BASE_IP = "192.168.137.";
    private static final int DEFAULT_PORT = 12345;

    public static void main(String[] args) {
        String baseIp = (args.length > 0) ? args[0] : DEFAULT_BASE_IP;
        int port = (args.length > 1) ? Integer.parseInt(args[1]) : DEFAULT_PORT;

        String myIp = getMyIp();
        System.out.println("Мой IP: " + myIp);
        System.out.println("Сканируем сеть " + baseIp + "1-254 на порту " + port + "...");
        System.out.println("(это может занять некоторое время)\n");

        int foundCount = 0;

        for (int i = 1; i <= 254; i++) {
            String ip = baseIp + i;

            if (ip.equals(myIp)) {
                System.out.println("  (пропускаем свой IP: " + ip + ")");
                continue;
            }

            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(ip, port), 500);

                System.out.println("✓ Найден эхо-сервер на " + ip);

                PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true);
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), "UTF-8"));

                out.println("ping");

                socket.setSoTimeout(1000);
                try {
                    String response = in.readLine();
                    System.out.println("  Ответ сервера: " + response);
                } catch (SocketTimeoutException e) {
                    System.out.println("  Сервер не ответил на ping (таймаут)");
                }

                foundCount++;

            } catch (IOException e) {

            }
        }

        System.out.println("\nСканирование завершено. Найдено серверов: " + foundCount);
    }

    private static String getMyIp() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            System.err.println("Не удалось определить свой IP: " + e.getMessage());
            return "unknown";
        }
    }
}