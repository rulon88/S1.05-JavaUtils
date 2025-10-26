package wishbox.application;

import wishbox.service.WishService;
import wishbox.utils.ConfigLoader;
import wishbox.utils.ConsoleUtils;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ConfigLoader config = new ConfigLoader();
        config.load("config.properties");

        WishService wishService = new WishService(config);

        Scanner sc = new Scanner(System.in);
        int option;
        do {
            ConsoleUtils.clear();
            System.out.println("""
                    
                           WishBox 
                    
                    1) Create a new wish list
                    2) View saved lists (list directory - L1.E1)
                    3) Read a wish list (read TXT - L1.E4)
                    4) Delete a wish list (extra útil)
                    5) Show directory tree (recursive - L1.E2)
                    6) Save tree to TXT (L1.E3)
                    7) Serialize / Deserialize sample object (L1.E5)
                    8) Encrypt / Decrypt a wish list (Nivel 3)
                    9) Save tree using config file (L2)
                    0) Exit
                    """);
            System.out.print("Choose an option: ");
            String raw = sc.nextLine().trim();
            option = raw.isEmpty() ? -1 : Integer.parseInt(raw);

            switch (option) {
                case 1 -> wishService.createWishList();
                case 2 -> wishService.viewWishLists();
                case 3 -> wishService.readWishList();
                case 4 -> wishService.deleteWishList();
                case 5 -> wishService.printDirectoryTree();
                case 6 -> wishService.saveDirectoryTreeToTxt();
                case 7 -> wishService.serializeDemo();
                case 8 -> wishService.encryptOrDecrypt();
                case 9 -> wishService.saveTreeFromConfig();
                case 0 -> System.out.println("🌙🌘");
                default -> System.out.println(" Invalid option.");
            }
        } while (option != 0);

        sc.close();
    }
}
