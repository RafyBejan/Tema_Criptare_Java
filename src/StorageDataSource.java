import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StorageDataSource implements DataSource{
    private final Path filePath;

    public StorageDataSource() {
        this("storage.bin");
    }

    public StorageDataSource(String filename) {
        this.filePath = Paths.get(filename);
    }

    @Override
    public void Write(String data) {
        try {
            Files.write(filePath, data.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException("Failed to write to storage file: " + filePath, e);
        }
    }

    @Override
    public String Read() {
        try {
            if (!Files.exists(filePath)) return "";
            byte[] bytes = Files.readAllBytes(filePath);
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read from storage file: " + filePath, e);
        }
    }
}
