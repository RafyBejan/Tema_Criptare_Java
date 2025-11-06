import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class CompressDecorator extends BaseDataSourceDecorator {

    public CompressDecorator(DataSource wrappee) {
        super(wrappee);
    }

    @Override
    public void Write(String data) {
        try {
            String compressed = compressToBase64(data);
            _wrappee.Write(compressed);
        } catch (IOException e) {
            throw new RuntimeException("Compression failed", e);
        }
    }

    @Override
    public String Read() {
        String stored = _wrappee.Read();
        try {
            return decompressFromBase64(stored);
        } catch (IOException e) {
            return stored;
        }
    }


    private String compressToBase64(String text) throws IOException {
        byte[] input = text.getBytes(StandardCharsets.UTF_8);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try (GZIPOutputStream gzip = new GZIPOutputStream(baos)) {
            gzip.write(input);
        }
        byte[] compressed = baos.toByteArray();
        return Base64.getEncoder().encodeToString(compressed);
    }


    private String decompressFromBase64(String base64) throws IOException {
        byte[] compressed = Base64.getDecoder().decode(base64);
        try (ByteArrayInputStream bais = new ByteArrayInputStream(compressed);
             GZIPInputStream gzip = new GZIPInputStream(bais);
             ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[1024];
            int n;
            while ((n = gzip.read(buffer)) != -1) {
                baos.write(buffer, 0, n);
            }
            return new String(baos.toByteArray(), StandardCharsets.UTF_8);
        }
    }
}
