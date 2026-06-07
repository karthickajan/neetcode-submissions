class PrefixTree {
    private class Node {
        Node[] links = new Node[26];
        boolean isEnd = false;
    }

    private Node root = new Node();

    public void insert(String word) {
        Node curr = root;
        for (char c : word.toCharArray()) {
            int i = c - 'a';
            if (curr.links[i] == null) curr.links[i] = new Node();
            curr = curr.links[i];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    private Node find(String s) {
        Node curr = root;
        for (char c : s.toCharArray()) {
            int i = c - 'a';
            if (curr.links[i] == null) return null;
            curr = curr.links[i];
        }
        return curr;
    }
}