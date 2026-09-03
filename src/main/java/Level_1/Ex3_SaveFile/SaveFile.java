package Level_1.Ex3_SaveFile;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class SaveFile {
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
        listDirectory(directory, directory);
        System.out.println("File saved in " + directory);

    }

    public static void listDirectory(File directory, File rootDirectory) {
        File[] listedFiles = directory.listFiles();
        if (listedFiles == null) {
            return;
        }
        Arrays.sort(listedFiles, Comparator.comparing(file -> file.getName()));
        for (File file : listedFiles) {
            char type = 'F';
            if (file.isDirectory()) {
                type = 'D';
            }
            saveFile(rootDirectory, type, file);
            if (file.isDirectory()) {
                listDirectory(file, rootDirectory);
            }
        }
    }

    public static void saveFile(File rootDirectory, char type, File file) {
        String filePath = rootDirectory + File.separator + "dateFile.txt";
        final SimpleDateFormat formatDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        Date date = new Date(file.lastModified());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(type + "," + formatDate.format(date) + ", " + file.getName() + "\n");
        } catch (IOException e) {
            System.out.println("Error writing to the directory." + e.getMessage());
        }
    }
}