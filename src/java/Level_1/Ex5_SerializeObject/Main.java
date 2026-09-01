package Level_1.Ex5_SerializeObject;

import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

            Person person = new Person("Mari", 48);
            FileOutputStream fileOut = new FileOutputStream("SerializeObject.ser");
            ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);
            objectOut.writeObject(person);
            objectOut.close();
            System.out.println("Serialized object");

            FileInputStream fileInput = new FileInputStream("SerializeObject.ser");
            ObjectInputStream objectInput = new ObjectInputStream(fileInput);
            Person personFile = (Person) objectInput.readObject();
            objectInput.close();
            System.out.println("Deserialized object");

        }
}
