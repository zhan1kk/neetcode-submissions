/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if (node == null) return null;

        Queue<Node> q = new LinkedList<>();
        Map<Node, Node> copies = new HashMap<>();

        Node copy = new Node(node.val);
        q.offer(node);
        copies.put(node, copy);

        while (!q.isEmpty()) {
            Node curr = q.poll();
            Node currCopy = copies.get(curr);

            for (Node neighbor : curr.neighbors) {
                if (!copies.containsKey(neighbor)) {
                    Node neighborCopy = new Node(neighbor.val);
                    copies.put(neighbor, neighborCopy);
                    q.offer(neighbor);
                }
                currCopy.neighbors.add(copies.get(neighbor));
            }
        }
        return copy;
   }
}