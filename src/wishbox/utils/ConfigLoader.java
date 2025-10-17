package wishbox.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigLoader {
    private final Properties props = new Properties();

    public void load(String path) {
        try (FileInputStream fis = new FileInputStream(path)) {
            props.load(fis);
            System.out.println(" Config loaded: " + path);
        } catch (IOException e) {
            System.err.println(" Error loading config: " + e.getMessage());
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
}
