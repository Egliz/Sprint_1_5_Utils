package Level_1.Ex5_SerializeObject;

import java.io.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {

        if (args.length != 1) {
            System.out.println("Error. Enter a file.");
            return;
        }
        String outPath = args[0];
        if (outPath.endsWith(".ser")) {
            try (FileOutputStream fileOut = new FileOutputStream(outPath);
                 ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {
                Person person = new Person("Mari", 48);
                objectOut.writeObject(person);
                System.out.println("Serialized object");
            } catch (IOException e) {
                System.out.println("Error serializing object:" + e.getMessage());
            }

            try (FileInputStream fileInput = new FileInputStream(outPath);
                 ObjectInputStream objectInput = new ObjectInputStream(fileInput)) {
                Person personFile = (Person) objectInput.readObject();
                System.out.println(personFile);
                System.out.println("Deserialized object");
            } catch (IOException e) {
                System.out.println("Error deserializing object:" + e.getMessage());
            }

        } else {
            System.out.println("Error. Insert a '.ser' file.");
        }
    }
}