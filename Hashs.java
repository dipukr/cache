import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hashs {
	public static MessageDigest md = getAlgorithm("SHA-256");
	
	public static MessageDigest getAlgorithm(String algo) {
		try {
			return MessageDigest.getInstance(algo);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalArgumentException(e.getMessage());
		}
	}
	
	public static long hash(String key) {
		md.reset();
		md.update(key.getBytes());
		byte[] digest = md.digest();
		long hash = ((long) (digest[0] & 0xFF) << 56) |
			((long) (digest[0] & 0xFF) << 48) |
			((long) (digest[0] & 0xFF) << 40) |
			((long) (digest[0] & 0xFF) << 32) |
			((long) (digest[0] & 0xFF) << 24) |
			((long) (digest[0] & 0xFF) << 16) |
			((long) (digest[0] & 0xFF) << 8) |
			((long) (digest[0] & 0xFF));
		return hash;
	}
}
