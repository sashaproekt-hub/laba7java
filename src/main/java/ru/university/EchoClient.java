package ru.university;
import java.io.*;
import java.net.*;

public class EchoClient {

    private static final String HOST = "localhost";
    private static final int PORT = 12345;

    public static void main(String[] args) {

        // Если переданы аргументы командной строки - используем их (Шаг 5 методички)
        String host = (args.length > 0) ? args[0] : HOST;
        int port = (args.length > 1) ? Integer.parseInt(args[1]) : PORT;

        System.out.println("Подключаемся к серверу " + host + ":" + port);

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), "UTF-8"));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true);
             BufferedReader stdIn = new BufferedReader(
                     new InputStreamReader(System.in))) {

            System.out.println("Подключено к серверу. Вводите строки (Ctrl+D для выхода на Mac/Linux, Ctrl+Z на Windows):");

            String userInput;
            while ((userInput = stdIn.readLine()) != null) {
                out.println(userInput);          // Отправляем строку серверу
                String response = in.readLine(); // Читаем ответ от сервера
                System.out.println("Ответ сервера: " + response);
            }

        } catch (UnknownHostException e) {
            System.err.println("Неизвестный хост: " + host);
        } catch (IOException e) {
            System.err.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
}