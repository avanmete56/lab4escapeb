
import java.util.Scanner;

public class AnuragComputerLoginState extends State {

    @Override
    public String getDescription(GameModel model) {
        return "The computer screen reads:\n\"Enter Password for Access to CPSC211 Canvas:\"\n"
                + "(Hint: You *should* know this. You are taking the class. I think. Also, the password is somewhere in the desk.)\n"
                + "Attempts so far: " + model.loginAttempts + "/10\n";
    }

    @Override
    public String[] getOptions(GameModel model) {
        return new String[]{
            "Enter Password",
            "Back away from computer"
        };
    }

    @Override
    public StateID handleInput(int choice, GameModel model) {
        switch (choice) {
            case 1:
                System.out.print("Enter Password: ");
                Scanner scnr = new Scanner(System.in);
                String input = scnr.nextLine().trim().toUpperCase();

                if (input.equals("CPSC211")) {
                    return StateID.ANURAG_COMPUTER_CANVAS;
                } else {
                    model.loginAttempts++;

                    if (model.loginAttempts >= 10) {
                        System.out.println("\nThe computer locks you out.\nMaybe if you didn't sleep in class you would know the course code.");
                        model.loginAttempts = 0;
                        return StateID.ANURAG_START;
                    }

                    System.out.println("\nIncorrect password. The computer reads \"Come on, you are in the class\".");
                    return StateID.ANURAG_COMPUTER_LOGIN;
                }
            case 2:
                return StateID.ANURAG_START;
            default:
                return StateID.ANURAG_COMPUTER_LOGIN;
        }
    }
}
