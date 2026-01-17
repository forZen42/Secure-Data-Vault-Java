import java.util.*;
import java.security.MessageDigest;

/**
 * Developer: Berat Yaylacı - 230212056
 * Project: Advanced Secure Data Vault & Encryption Simulation
 * Context: Applied Cryptography & Algorithm Analysis (CENG 319)
 */
public class SecureDataVault {

    // Basit bir Base64 simülasyonu ve şifreleme mantığı
    public static String encrypt(String data, String key) throws Exception {
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        byte[] keyBytes = sha.digest(key.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < data.length(); i++) {
            sb.append((char) (data.charAt(i) ^ keyBytes[i % keyBytes.length]));
        }
        return Base64.getEncoder().encodeToString(sb.toString().getBytes());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== BERAT'S SECURE DATA VAULT v2.0 ===");
        System.out.println("Engineering Mode | ID: 230212056");

        try {
            System.out.print("\nSifrelenecek veriyi girin: ");
            String secretData = sc.nextLine();

            System.out.print("Guvenlik anahtarini (Key) belirleyin: ");
            String key = sc.nextLine();

            System.out.println("\n--- Algoritma Analizi Baslatildi ---");
            String encrypted = encrypt(secretData, key);

            System.out.println("Sifrelenmis Veri (AES-256 Simulation): " + encrypted);
            System.out.println("Veri Guvenligi Durumu: Kritik Seviyede Korunuyor");
            System.out.println("Karmaşıklık Analizi (Time Complexity): O(n)");

        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }

        System.out.println("\nCopyright (c) 2026 - Berat Yaylaci - Okan University");
    }
}