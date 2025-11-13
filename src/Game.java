
import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Game {

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);
        GameModel model = new GameModel();

        System.out.println("Load Previous Game? (yes/no)");
        String response = scnr.nextLine().trim().toLowerCase();
        if (response.equals("yes")) {
            load(model);
        }

        StateMap map = new StateMap(model);

        while (!model.end) {

            State current = map.get(model.currentState);

            System.out.println("\n");
            System.out.println(current.getDescription(model));
            System.out.println("\n");

            String[] options = current.getOptions(model);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }
            System.out.println("0) Save Game");

            System.out.print("\nChoose: ");
            int choice;

            if (scnr.hasNextInt()) {
                choice = scnr.nextInt();
            } else {
                scnr.next();
                System.out.println("\nPlease enter a number.\n");
                continue;
            }
            if (choice == 0) {
                save(model);
                continue;
            }
            model.currentState = current.handleInput(choice, model);

        }
    }

    public static void save(GameModel model) {
        try (PrintWriter out = new PrintWriter("savegame.txt")) {
            out.println(model.currentState);
            out.println(model.hasDeskKey);
            out.println(model.hasJanitorKey);
            out.println(model.hasCrowbar);
            out.println(model.isWet);
            out.println(model.footInjury);
            out.println(model.gradeIsA);
            out.println(model.loginAttempts);
        } catch (Exception e) {
            System.out.println("Error Saving the game.");
        }
    }

    public static void load(GameModel model) {
        try (Scanner in = new Scanner(new File("savegame.txt"))) {
            model.currentState = StateID.valueOf(in.nextLine());
            model.hasDeskKey = Boolean.parseBoolean(in.nextLine());
            model.hasJanitorKey = Boolean.parseBoolean(in.nextLine());
            model.hasCrowbar = Boolean.parseBoolean(in.nextLine());
            model.isWet = Boolean.parseBoolean(in.nextLine());
            model.footInjury = Boolean.parseBoolean(in.nextLine());
            model.gradeIsA = Boolean.parseBoolean(in.nextLine());
            model.loginAttempts = Integer.parseInt(in.nextLine());
        } catch (Exception e) {
            System.out.println("No save file found. Starting new game.");
        }
    }
}
