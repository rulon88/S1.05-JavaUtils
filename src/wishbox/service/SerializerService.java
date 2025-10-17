package wishbox.service;

import wishbox.model.WishList;

import java.io.*;

public class SerializerService {


    public void serializeWishList(WishList list, String serPath) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(serPath))) {
            out.writeObject(list);
            System.out.println(" Serialized to: " + serPath);
        } catch (IOException e) {
            System.err.println(" Serialization error: " + e.getMessage());
        }
    }


    public WishList deserializeWishList(String serPath) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(serPath))) {
            WishList list = (WishList) in.readObject();
            System.out.println(" Deserialized from: " + serPath);
            return list;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println(" Deserialization error: " + e.getMessage());
            return null;
        }
    }
}
