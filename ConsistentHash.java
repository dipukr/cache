import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;

public class ConsistentHash {
	private TreeMap<Long, Node> ring = new TreeMap<>();
	private List<Node> nodes = new ArrayList<>();
	private final int replicaCount;

	public ConsistentHash(int replicaCount) {
		this.replicaCount = replicaCount;
	}

	public void addNode(Node node) {
		nodes.add(node);
		for (int i = 0; i < replicaCount; i++) {
			long hash = Hashs.hash(node.getId() + ":" + i);
			ring.put(hash, node);
		}
		for (int i = 0; i < replicaCount; i++) {
			long hash = Hashs.hash(node.getId() + ":" + i);
			Entry<Long, Node> lowerEntry = ring.lowerEntry(hash);
			long start = (lowerEntry == null) ? ring.lastKey() : lowerEntry.getKey();
			long end = hash;

			Node predecessor = (lowerEntry == null) ? ring.get(ring.lastKey()) : lowerEntry.getValue();
			Node successor = node;

			// Move only keys in (start, end] range
			moveKeysInRange(predecessor, successor, start, end);
		}
	}
	
	public void removeNode(Node node) {
		nodes.remove(node);
		for (int i = 0; i < replicaCount; i++) {
			long hash = Hashs.hash(node.getId() + ":" + i);
			// Find the next node clockwise
			Entry<Long, Node> nextEntry = ring.higherEntry(hash);
			if (nextEntry == null) nextEntry = ring.firstEntry();
			Node successor = nextEntry.getValue();

			// Move all keys from this node to successor
			successor.getData().putAll(node.getData());
		}
		for (int i = 0; i < replicaCount; i++) {
			long hash = Hashs.hash(node.getId() + ":" + i);
			ring.remove(hash);
		}
	}

	// Move only keys whose hash lies in a specific segment of the ring
	public void moveKeysInRange(Node from, Node to, long start, long end) {
		List<String> toMove = new ArrayList<>();
		for (String key: from.getData().keySet()) {
			long keyHash = Hashs.hash(key);

			// Handle wrap-around case
			boolean inRange = (start < end) ? 
					(keyHash > start && keyHash <= end) : 
					(keyHash > start || keyHash <= end);

			if (inRange) {
				to.put(key, from.get(key));
				toMove.add(key);
			}
		}
		// Remove moved keys from the source node
		from.removeKeys(toMove);
	}

	public Node getNode(String key) {
		if (ring.isEmpty()) return null;
		long hash = Hashs.hash(key);
		Entry<Long, Node> entry = ring.ceilingEntry(hash);
		if (entry == null) entry = ring.firstEntry();
		return entry.getValue();
	}
	
	public List<Node> getAllNodes() {
		return nodes;
	}
}
