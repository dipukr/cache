import java.util.List;

public class Cluster {
	private ConsistentHash ch = new ConsistentHash(3);
	
	public void addNode(Node node) {
		ch.addNode(node);
	}
	
	public void removeNode(Node node) {
		ch.removeNode(node);
	}
	
	public void put(String key, String val) {
		Node node = ch.getNode(key);
		node.put(key, val);
	}
	
	public String get(String key) {
		Node node = ch.getNode(key);
		return node.get(key);
	}
	
	public void dump() {
		List<Node> nodes = ch.getAllNodes();
		for (Node node: nodes) {
			System.out.println(node);
			System.out.println(node.getData());
			System.out.println();
		}
	}
}
