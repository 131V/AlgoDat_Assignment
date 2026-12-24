package Graph;

public class VertexNode {
    String name;
    Edge adjHead;
    int degree;
    VertexNode next;

    public VertexNode(String name) {
        this.name = name;
        this.adjHead = null;
        this.degree = 0;
        this.next = null;
    }

    public String getName() {
        return name;
    }

    public int getDegree() {
        return degree;
    }

    Edge findNeighbor(String target) {
        Edge current = adjHead;
        while (current != null) {
            if (current.to.equals(target)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    void addOrUpdateNeighbor(String target, int weight) {
        Edge existing = findNeighbor(target);
        if (existing != null) {
            existing.weight = weight;
            return;
        }

        Edge newEdge = new Edge(name, target, weight);
        if (adjHead == null) {
            adjHead = newEdge;
        } else {
            Edge current = adjHead;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newEdge;
        }
        degree++;
    }

    boolean removeNeighbor(String target) {
        Edge prev = null;
        Edge current = adjHead;

        while (current != null) {
            if (current.to.equals(target)) {
                if (prev == null) {
                    adjHead = current.next;
                } else {
                    prev.next = current.next;
                }
                degree--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    Edge[] getEdges() {
        Edge[] result = new Edge[degree];
        Edge current = adjHead;
        int i = 0;
        while (current != null) {
            result[i++] = current;
            current = current.next;
        }
        return result;
    }

    String[] getNeighborNames() {
        String[] result = new String[degree];
        Edge current = adjHead;
        int i = 0;
        while (current != null) {
            result[i++] = current.to;
            current = current.next;
        }
        return result;
    }
}
