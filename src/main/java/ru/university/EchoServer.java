package ru.university;
import java.io.*;
import java.net.*;
import java.util.Locale;

public class EchoServer {

    private static final int PORT = 12345;

    public static void main(String[] args) {
        System.out.println("Сервер запущен на порту " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {
                // accept() блокирует выполнение, пока клиент не подключится
                Socket clientSocket = serverSocket.accept();
                System.out.println("Подключился клиент: " + clientSocket.getInetAddress());

                // Обрабатываем клиента в этом же потоке
                handleClient(clientSocket);
            }

        } catch (IOException e) {
            System.err.println("Ошибка в работе сервера: " + e.getMessage());
        }
    }

    /**
     * Вариант 4: Эхо в верхнем регистре.
     * Сервер возвращает строку, преобразованную к верхнему регистру.
     * Пример: "Hello World" -> "HELLO WORLD"
     * Преобразование locale-независимое (используется Locale.ROOT).
     */
    private static void handleClient(Socket clientSocket) {

        try (clientSocket;
             BufferedReader in = new BufferedReader(
                     new InputStreamReader(clientSocket.getInputStream(), "UTF-8"));
             PrintWriter out = new PrintWriter(
                     new OutputStreamWriter(clientSocket.getOutputStream(), "UTF-8"), true)) {

            String inputLine;

            // readLine() блокируется, пока не получит '\n' или EOF (клиент отключился)
            while ((inputLine = in.readLine()) != null) {
                System.out.println("Получено от клиента: " + inputLine);

                // Вариант 4: преобразуем строку к верхнему регистру (locale-независимо)
                String response = inputLine.toUpperCase(Locale.ROOT);

                out.println(response); // Отправляем ответ клиенту
                System.out.println("Отправлено клиенту: " + response);
            }

            System.out.println("Клиент отключился: " + clientSocket.getInetAddress());

        } catch (IOException e) {
            System.err.println("Ошибка при обработке клиента: " + e.getMessage());
        }
    }
}