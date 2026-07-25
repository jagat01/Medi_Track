package com.airtribe.meditrack.util;

import java.io.*;

/**
 * Binary Serialization Utility for persisting state to byte streams.
 * Demonstrates ObjectOutputStream, ObjectInputStream, and try-with-resources.
 */
public final class SerializationUtil {

    private SerializationUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated.");
    }

    public static <T extends Serializable> void serialize(T object, String filePath) throws IOException {
        File file = new File(filePath);
        if (file.getParentFile() != null) file.getParentFile().mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(object);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T extends Serializable> T deserialize(String filePath) throws IOException, ClassNotFoundException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new FileNotFoundException("State file not found at: " + filePath);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (T) ois.readObject();
        }
    }
}
