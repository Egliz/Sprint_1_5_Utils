package Level_1.Ex4_ReadFile;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Ex4_ReadFile {
    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("Error, enter a file");
            return;
        }
        File file = new File(args[0]);
        if (!file.exists() || !file.isFile()) {
            System.out.println("Error, invalid file.");
            return;
        }

        String nameFile = (args[0]);
        readFile(nameFile);

    }

    public static void readFile(String nameFile) {
        if (nameFile.endsWith(".txt")) {
            try (BufferedReader archive = new BufferedReader(new FileReader(nameFile))) {
                String line = archive.readLine();
                System.out.println("Content of " + nameFile + ":");
                while (line != null) {
                    System.out.println(line);
                    line = archive.readLine();
                }
            } catch (IOException e) {
                System.out.println("The file could not be read: " + e.getMessage());
            }
        } else {
            System.out.println("Enter a 'txt' file.");
        }
    }
}
