import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.InputMismatchException;

public class Day1 {

    public static int puzzle1() throws IOException {
        int result = 0; // Actual counter
        int dial = 50; // Where the dial initally points
        // in some method
        Path path = Paths.get("C:\\Users\\SuperAngyo01\\Desktop\\Coding Programs\\AdventOfCode\\2025\\Day1\\input.txt");
        BufferedReader reader = Files.newBufferedReader(path);
        String line = null;
        while ((line = reader.readLine()) != null) {
            if (line.charAt(0) == 'L') {
                int leftMove = Integer.parseInt(line.substring(1));
                dial = dial - leftMove;
                while (dial < 0) {
                    dial = dial + 100;
                }
                if (dial == 0) {
                    result++;
                }
            } else if (line.charAt(0) == 'R') {
                int rightMove = Integer.parseInt(line.substring(1));
                dial = dial + rightMove;
                while (dial > 99) {
                    dial = dial - 100;
                }
                if (dial == 0) {
                    result++;
                }
            } else {
                throw new InputMismatchException();
            }
        }
        reader.close();
        System.out.println(result);
        return result;
    }

    public static int puzzle2() throws IOException {
        int result = 0; // Actual counter
        int dial = 50; // Where the dial initally points
        Path path = Paths.get(
                "C:\\\\Users\\\\SuperAngyo01\\\\Desktop\\\\Coding Programs\\\\AdventOfCode\\\\2025\\\\Day1\\\\input.txt");
        BufferedReader reader = Files.newBufferedReader(path);
        String line = null;
        while ((line = reader.readLine()) != null) {
            if (line.charAt(0) == 'L') {
                int leftMove = Integer.parseInt(line.substring(1));
                for (int i = 0; i < leftMove; i++) {
                    dial = dial - 1;
                    while (dial < 0) {
                        dial = dial + 100;
                    }
                    if (dial == 0) {
                        result++;
                    }
                }
            } else if (line.charAt(0) == 'R') {
                int rightMove = Integer.parseInt(line.substring(1));
                for (int i = 0; i < rightMove; i++) {
                    dial = dial + 1;
                    while (dial > 99) {
                        dial = dial - 100;
                    }
                    if (dial == 0) {
                        result++;
                    }
                }
            }
        }
        reader.close();
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) throws IOException {
        puzzle1();
        System.out.println("Puzzle 1 is done!");
        puzzle2();
        System.out.println("Puzzle 2 is done!");
    }
}