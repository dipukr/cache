import java.io.Serializable;

public class Packet implements Serializable {
	public String cmd;
	public String key;
	public String val;
	public Map<String, String> data;

	public Packet(String cmd, String key) {
		this(cmd, key, null);
	}

	public Packet(String cmd, String key, String val) {
		this.cmd = cmd;
		this.key = key;
		this.val = val;
	}

	@Override
	public String toString() {
		return String.format("Packet{cmd=%s, key=%s, val=%s, data=%s}",
			cmd, key, val, data);
	}
}