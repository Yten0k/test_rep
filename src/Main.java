import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static List<String> pullLog = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Game test = new Game();
        String[] testInput = new String[]{
                "1 1",
                "1 2",
                "1 3",
                "1 4",
                "3 2",
                "3 4",
                "3 1",
                "3 3",
                "6 3",
                "6 5",
                "6 1",
                "6 4",
                "10 10",
                "10 2",
                "10 3"
        };
        /*while (true){

            if(test.getState().equals(State.FillingShips))
                System.out.println("Enter coordinates:");
            String command = scanner.nextLine();
            pullLog.add(command);
            test.Process(1, command);

        }*/
        for(String command : testInput) {
            System.out.println();
            String action = test.Process(1, command);
        }
    }
}