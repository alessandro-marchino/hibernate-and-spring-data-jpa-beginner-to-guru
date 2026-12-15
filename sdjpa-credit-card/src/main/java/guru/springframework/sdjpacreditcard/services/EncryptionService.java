package guru.springframework.sdjpacreditcard.services;

public interface EncryptionService {
	String encrypt(String freeText);
	String decrypt(String encryptedText);
}
