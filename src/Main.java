
public class Main {
    public static void main(String[] args) {
     

    StorageDataSource storageDs = new StorageDataSource();

    String plain = "Hello: The quick brown fox jumps over the lazy dog";
    System.out.println("Text original: " + plain);

    // 1) scriem direct (fără criptare)
    storageDs.Write(plain);
    System.out.println("\n(conținut fișier după scriere directă):");
    System.out.println(storageDs.Read());

    // 2) scriem criptat folosind EncryptionDecorator
    DataSource encryptWriter = new EncryptionDecorator(storageDs);
    encryptWriter.Write(plain); // suprascrie fișierul cu versiunea criptată

    // 3) afișăm conținutul brut stocat (acum e codificat Base64)
    System.out.println("\n(conținut fișier după scriere criptată - format Base64):");
    System.out.println(storageDs.Read());

    // 4) citim înapoi prin decoratorul de criptare (care decodifică la Read)
    DataSource decryptReader = new EncryptionDecorator(storageDs);
    String recovered = decryptReader.Read();
    System.out.println("\nText citit înapoi (decriptat): " + recovered);
    }
}