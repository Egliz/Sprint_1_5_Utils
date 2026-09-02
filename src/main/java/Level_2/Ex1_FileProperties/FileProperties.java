package Level_2.Ex1_FileProperties;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Properties;

public class FileProperties {
    public static void main(String[] args) {
        Properties prop = getProperties();

        if(prop == null){
            return ;
        }
        String directory = prop.getProperty("directory");
        File directoryPath = new File(directory);

        String propFileName = prop.getProperty("fileName");
        File fileName = new File (propFileName);

        if (!directoryPath.exists() || !directoryPath.isDirectory()) {
            System.out.println("Error, invalid directory.");
            return;
        }
        listDirectory(directoryPath, directoryPath, fileName);
        System.out.println("File '" + propFileName + "' saved.");
    }

    public static  Properties getProperties() {
        Properties properties = new Properties();

        String configPath =".." + File.separator +
                "Resources" + File.separator
                + "config.properties";
        System.out.println(configPath);
        System.out.println(new File(configPath).getAbsolutePath());
        try(FileInputStream fileInput = new FileInputStream(configPath)) {
            properties.load(fileInput);
        } catch (IOException e) {
            System.out.println("Error loading " + e.getMessage());
            return null;
        }
        return properties;
    }

    public static void listDirectory(File directory, File rootDirectory, File filePath) {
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
            saveFile(rootDirectory, type, file, filePath);
            if (file.isDirectory()) {
                listDirectory(file, rootDirectory, filePath);
            }
        }
    }

    public static void saveFile(File rootDirectory, char type, File file, File fileName) {
        String filePath = rootDirectory + File.separator + fileName;
        final SimpleDateFormat formatDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
        Date date = new Date(file.lastModified());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
            writer.write(type + "," + formatDate.format(date) + ", " + file.getName() + "\n");
        } catch (IOException e) {
            System.out.println("Error writing to the directory." + e.getMessage());
        }
    }
}
