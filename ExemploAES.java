import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class ExemploAES {
    public static void main(String[] args) throws Exception {
        String textoOriginal = "Mensagem Secreta";
        
        // 1. Gerar Chave AES
        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128); // Tamanho da chave
        SecretKey secretKey = keyGen.generateKey();
        
        // 2. Criptografar
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] bytesCriptografados = cipher.doFinal(textoOriginal.getBytes());
        String textoCriptografado = Base64.getEncoder().encodeToString(bytesCriptografados);
        System.out.println("Criptografado: " + textoCriptografado);
        
        // 3. Descriptografar
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] bytesDescriptografados = cipher.doFinal(Base64.getDecoder().decode(textoCriptografado));
        String textoDecriptado = new String(bytesDescriptografados);
        System.out.println("Original: " + textoDecriptado);
    }
}
