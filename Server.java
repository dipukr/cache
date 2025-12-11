import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.net.Socket;

public class Server {
	private String id;
	private Socket socket;
	private ObjectInputStream inStream;
	private ObjectOutputStream outStream;

	public String id() {return id;}
	public Socket socket() {return socket;}
	public ObjectInputStream inStream() {return inStream;}
	public ObjectOutputStream outStream() {return outStream;}
}