import java.nio.charset.StandardCharsets;
import java.util.Base64;


public class EncryptionDecorator extends BaseDataSourceDecorator {
    private static final byte KEY = 0x5A; 

    public EncryptionDecorator(DataSource wrappee) {
        super(wrappee);
    }

    @Override
    public void Write(String data) {
       
        String encrypted = encryptSimple(data);
        _wrappee.Write(encrypted);
    }

    @Override
    public String Read() {
        String stored = _wrappee.Read();
        try {
            return decryptSimple(stored);
        } catch (Exception ex) {
            return stored;
        }
    }

    private String encryptSimple(String plain) {
        byte[] bytes = plain.getBytes(StandardCharsets.UTF_8);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ KEY);
        }
        return Base64.getEncoder().encodeToString(bytes);
    }

    private String decryptSimple(String base64) {
        byte[] bytes = Base64.getDecoder().decode(base64);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = (byte) (bytes[i] ^ KEY);
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
