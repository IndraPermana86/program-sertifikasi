
package main;

import database.DatabaseConnection;
import java.util.Scanner;
import service.GameService;

public class MainApp {

    public static void main(String[] args){

        DatabaseConnection.connect();

        Scanner input = new Scanner(System.in);
        GameService service = new GameService();

        int pilih;

        do{

            System.out.println("\n=== GAME TRACKER ===");
            System.out.println("1. Tambah Game");
            System.out.println("2. Lihat Game");
            System.out.println("3. Update Progress");
            System.out.println("4. Hapus Game");
            System.out.println("5. Keluar");

            System.out.print("Pilih: ");
            pilih = input.nextInt();
            input.nextLine();

            switch(pilih){

                case 1:
                    service.addGame();
                    break;

                case 2:
                    service.showGames();
                    break;

                case 3:
                    service.updateProgress();
                    break;

                case 4:
                    service.deleteGame();
                    break;

            }

        }while(pilih != 5);

        System.out.println("Program selesai");

    }
}