public class Client {
	private ConsistentHash ch = new ConsistentHash();

	public Client(String[] servers) {
		for (String server: servers) {
			String[] ss = server.split(":");
			String host = ss[0];
			int port = Integer.valueOf(ss[1]);
			var socket = new Socket(host, port);
			var inStream = socket.getInputStream();
			var outStream = socket.getOutputStream();
			
		}
	}

	public void register(String host, int port) {
		var socket = new Socket(host, port);
		var server = new Server(ip, port)
	}
}