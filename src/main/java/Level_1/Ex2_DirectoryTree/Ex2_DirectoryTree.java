package Level_1.Ex2_DirectoryTree;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class Ex2_DirectoryTree {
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
        listDirectory(directory);
    }

    public static void listDirectory(File directory) {

        File[] listedFiles = directory.listFiles();
        if(listedFiles == null) {
            return ;
        }

        Arrays.sort(listedFiles, Comparator.comparing(file -> file.getName()));

        final SimpleDateFormat formatDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        for (File file : listedFiles) {
            char type = 'F';

            if (file.isDirectory()) {
                type = 'D';
            }
            Date date = new Date(file.lastModified());
            System.out.println(type + "," + formatDate.format(date) + ", " + file.getName());
            if (file.isDirectory()) {
                listDirectory(file);
            }
        }
    }
}