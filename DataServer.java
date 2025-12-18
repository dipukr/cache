import java.util.Map;
import java.util.HashMap;
import java.net.ServerSocket;

public class DataServer {
	private Map<String, String> data = new HashMap<>();
	private ServerSocket serverSocket;
	private int port;

	public DataServer(int port) {
		this.port = port;
	}

	public void start() {
		try (serverSocket = new ServerSocket(port)) {
			while (true) {
				Socket clientSocket = serverSocket.accept();
				Thread.ofVirtual().start(() -> handle(clientSocket));
			}
		} catch (Exception e) {
			System.out.printf("ERROR: %s\n", e.getMessage());
		}
	}

	public void handle(Socket client) {
		try {
			InputStream inStream = client.getInputStream();
			var inStream = client.getInputStream();
			var reader = new ObjectInputStream(inStream);
			Packet packet = (Packet) reader.readObject();
			
		} catch (Exception e) {
			System.out.printf("ERROR: %s\n", e.getMessage());
		}
	}
}