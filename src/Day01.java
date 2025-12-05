import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Scanner;

public class Day01 {

    public static void run() throws IOException {
        try (InputStream stream = Day01.class.getResourceAsStream("day01-input.txt")) {
            Scanner scanner = new Scanner(Objects.requireNonNull(stream));

            int countedZero = 0;
            int passedZero = 0;
            int dial = 50;
            while ((scanner.hasNextLine())) {
                String line = scanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                char direction = line.charAt(0);
                int amount = Integer.parseInt(line.substring(1));

                DialResults results = moveDial(direction, dial, amount);
                dial = results.newDialPos;
                passedZero += results.passedZero;

                if (dial == 0) {
                    countedZero++;
                }
            }

            System.out.println("1A: The password to the door is: " + countedZero);
            System.out.println("1B: The password to the door is: " + passedZero);
        }
    }

    record DialResults(int newDialPos, int passedZero) {
    }

    private static DialResults moveDial(char direction, int dial, int amount) {
        int hits;
        int newDial;

        if (direction == 'L') {
            int offset = dial;
            hits = amount <= offset ? 0 : 1 + (amount - offset - 1) / 100;
            newDial = dial - amount;
            newDial %= 100;
            if (newDial < 0) newDial += 100;
        } else if (direction == 'R') {
            int offset = (100 - dial) % 100;
            hits = amount <= offset ? 0 : 1 + (amount - offset - 1) / 100;
            newDial = dial + amount;
            newDial %= 100;
            if (newDial < 0) newDial += 100;
        } else {
            throw new IllegalArgumentException("Unexpected dial direction");
        }

        return new DialResults(newDial, hits);
    }

}
