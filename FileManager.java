/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cyberfaculty;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class FileManager {

    // GENERIC METHOD and SERIALIZATION (writing a file)
    public <T extends Serializable> boolean save(String fileName,
                                                 ArrayList<T> list) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(fileName))) {
            out.writeObject(list);
            return true;
        } catch (IOException e) {
            System.out.println("Could not save " + fileName);
            return false;
        }
    }

    // Returns null when there is no saved data yet
    // DESERIALIZATION (reading a file)
    @SuppressWarnings("unchecked")
    public <T extends Serializable> ArrayList<T> load(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file))) {
            return (ArrayList<T>) in.readObject();
        } catch (EOFException e) {
            System.out.println(fileName + " is incomplete.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not read " + fileName);
        }
        // Keep a copy of the damaged file before it is overwritten
        file.renameTo(new File(fileName + ".bak"));
        return null;
    }
}
