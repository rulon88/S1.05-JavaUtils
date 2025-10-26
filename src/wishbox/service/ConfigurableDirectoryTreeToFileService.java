package wishbox.service;

import wishbox.utils.ConfigLoader;
import java.io.File;

public class ConfigurableDirectoryTreeToFileService {

    public static void saveFromConfig(ConfigLoader config) {
        if (config == null) {
            System.err.println(" Configuration not loaded.");
            return;
        }

        String dirPath = config.get("directory");
        String outputPath = config.get("outputFile");

        if (dirPath == null || dirPath.isEmpty()) {
            System.err.println(" Missing property: 'directory'");
            return;
        }

        if (outputPath == null || outputPath.isEmpty()) {
            System.err.println(" Missing property: 'outputFile'");
            return;
        }

        File dir = new File(dirPath);
        if (!dir.exists() || !dir.isDirectory()) {
            System.err.println(" Invalid or non-existent directory: " + dirPath);
            return;
        }

        DirectoryTreeToFileService.saveTreeToTxt(dirPath, outputPath);
        System.out.println(" Tree saved successfully using config properties.");
    }
}
