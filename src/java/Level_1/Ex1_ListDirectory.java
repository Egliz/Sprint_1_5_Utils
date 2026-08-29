package Level_1;

import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

public class Ex1_ListDirectory {
    public static void main(String[] args) {

            if (args.length != 1) {
                System.out.println("Error, enter a directory.");
                return;
            }
            File directory = new File(args[0]);

            if (!directory.exists() || !directory.isDirectory()) {
                System.out.println("Error, invalid directory.");
                return;
            }

        sortDirectory(directory);
    }

    public static void sortDirectory(File directory) {

        File[] listedFiles = directory.listFiles();

        Arrays.sort(listedFiles, Comparator.comparing(file -> file.getName()));

        for (File file : listedFiles) {
            System.out.println(file.getName());
        }
    }
}