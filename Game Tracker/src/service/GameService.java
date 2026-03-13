package service;

import database.DatabaseConnection;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class GameService implements IGameService {

    Scanner input = new Scanner(System.in);

    @Override
    public void addGame(){

        try{

            System.out.print("Nama Game: ");
            String nama = input.nextLine();

            System.out.print("Genre: ");
            String genre = input.nextLine();

            System.out.print("Progress (isi angka saja): ");
            int progress = input.nextInt();
            input.nextLine();

            Connection conn = DatabaseConnection.connect();

            String sql = "INSERT INTO game(nama, genre, progress) VALUES (?, ?, ?)";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setString(1, nama);
            stmt.setString(2, genre);
            stmt.setInt(3, progress);

            stmt.executeUpdate();

            System.out.println("Game berhasil ditambahkan!");

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    @Override
    public void showGames(){

        try{

            Connection conn = DatabaseConnection.connect();

            String sql = "SELECT * FROM game";

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            // ARRAY untuk menyimpan nama game
            String[] namaGame = new String[100];
            int index = 0;

            System.out.println("\n=== DAFTAR GAME ===");

            while(rs.next()){

                int id = rs.getInt("id");
                String nama = rs.getString("nama");
                String genre = rs.getString("genre");
                int progress = rs.getInt("progress");

                // simpan ke array
                namaGame[index] = nama;
                index++;

                System.out.println("ID: " + id);
                System.out.println("Nama: " + nama);
                System.out.println("Genre: " + genre);
                System.out.println("Progress: " + progress + "%");
                System.out.println("---------------------");

            }

            // menampilkan isi array
            System.out.println("\n=== DATA NAMA GAME DALAM ARRAY ===");
            for(int i = 0; i < index; i++){
                System.out.println("Game ke-" + (i+1) + ": " + namaGame[i]);
            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    @Override
    public void updateProgress(){

        try{

            System.out.print("Masukkan ID Game: ");
            int id = input.nextInt();

            System.out.print("Progress baru (%): ");
            int progress = input.nextInt();
            input.nextLine();

            Connection conn = DatabaseConnection.connect();

            String sql = "UPDATE game SET progress=? WHERE id=?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, progress);
            stmt.setInt(2, id);

            stmt.executeUpdate();

            System.out.println("Progress berhasil diupdate!");

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    @Override
    public void deleteGame(){

        try{

            System.out.print("Masukkan ID Game yang ingin dihapus: ");
            int id = input.nextInt();
            input.nextLine();

            Connection conn = DatabaseConnection.connect();

            String sql = "DELETE FROM game WHERE id=?";

            PreparedStatement stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            System.out.println("Game berhasil dihapus!");

        }catch(Exception e){

            e.printStackTrace();

        }

    }

}