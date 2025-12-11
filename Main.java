public class Main {
	public static void main(String[] args) {
		Node a = new Node("Node-A");
		Node b = new Node("Node-B");
		Node c = new Node("Node-C");
		Node d = new Node("Node-D");
		var cluster = new Cluster();
		cluster.addNode(a);
		cluster.addNode(b);
		cluster.addNode(c);
		for (int i = 0; i < 100; i++) {
			String key = String.valueOf(i);
			String val = String.valueOf(i * i);
			cluster.put(key, val);
		}
		cluster.dump();
		cluster.removeNode(b);
		cluster.dump();
	}
}
