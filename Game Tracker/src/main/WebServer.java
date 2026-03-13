package main;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import database.DatabaseConnection;

import java.io.*;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class WebServer {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/addGame", new AddGameHandler());

        server.setExecutor(null);
        server.start();

        System.out.println("Server berjalan di http://localhost:8080");

    }

}

class AddGameHandler implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {

        if (exchange.getRequestMethod().equalsIgnoreCase("POST")) {

            InputStreamReader isr = new InputStreamReader(exchange.getRequestBody());
            BufferedReader br = new BufferedReader(isr);

            String data = br.readLine();

            String[] parts = data.split(",");

            String nama = parts[0];
            String genre = parts[1];
            int progress = Integer.parseInt(parts[2]);

            try {

                Connection conn = DatabaseConnection.connect();

                String sql = "INSERT INTO game(nama,genre,progress) VALUES(?,?,?)";

                PreparedStatement stmt = conn.prepareStatement(sql);

                stmt.setString(1, nama);
                stmt.setString(2, genre);
                stmt.setInt(3, progress);

                stmt.executeUpdate();

                System.out.println("Game dari Web berhasil disimpan!");

            } catch (Exception e) {

                e.printStackTrace();

            }

        }

        String response = "OK";

        exchange.sendResponseHeaders(200, response.length());

        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();

    }
}