import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Scanner;

public class Day01 {

    public static void run() throws IOException {
        try (InputStream stream = Day01.class.getResourceAsStream("day01-input.txt")) {
            Scanner scanner = new Scanner(Objects.requireNonNull(stream));

            int countedZero = 0;
            int dial = 50;
            while ((scanner.hasNextLine())) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                char direction = line.charAt(0);
                int amount = Integer.parseInt(line.substring(1));
                dial = moveDial(direction, dial, amount);
                if (dial == 0) {
                    countedZero++;
                }
            }

            System.out.println("1A: The password to the door is: " + countedZero);
        }
    }

    private static int moveDial(char direction, int dial, int amount) {
        if (direction == 'L') {
            dial -= amount;
            while (dial < 0) {
                dial += 100;
            }
        } else if (direction == 'R') {
            dial += amount;
            while (dial > 99) {
                dial -= 100;
            }
        } else {
            throw new IllegalArgumentException("Unexpected dial direction");
        }

        return dial;
    }

}
