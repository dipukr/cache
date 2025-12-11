import java.util.Map;
import java.util.HashMap;
import java.net.ServerSocket;

public class DataServer {
	private Map<String, String> data = new HashMap<>();
	private ServerSocket socket;
	private int port;


	public DataServer(int port) {
		this.port = port;
	}
	public static void main(String[] args) {
		System.out.println(System.getenv("HOME"));
	}
}