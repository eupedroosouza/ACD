import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Trie<T> {

    // ascii
    private static final int R = 256;
    private Node root = new Node();

    public static final class Node {
        private Object value;
        private final Node[] next = new Node[R];
    }

    public void put(String key, T value) {
        root = put(root, key, value, 0);
    }

    private Node put(Node x, String key, T value, int at) {
        if (x == null) {
            x = new Node();
        }
        if (at == key.length()) {
            x.value = value;
            return x;
        }
        char c = key.charAt(at);
        x.next[c] = put(x.next[c], key, value, at + 1);
        return x;
    }

    public T get(String key) {
        Node x = get(root, key, 0);
        if (x == null) {
            return null;
        }
        return (T) x.value;
    }

    private Node get(Node x, String key, int at) {
        if (x == null) {
            return null;
        }
        if (at == key.length()) {
            return x;
        }
        char c = key.charAt(at);
        return get(x.next[c], key, at + 1);
    }

    public Iterable<String> keysWithPrefix(String prefix) {
        Queue<String> queue = new LinkedList<>();
        Node x = get(root, prefix, 0);
        collect(x, prefix, queue);
        return queue;
    }

    private void collect(Node x, String prefix, Queue<String> queue) {
        if (x == null) {
            return;
        }
        if (x.value != null) {
            queue.add(prefix);
        }
        for (char c = 0; c < R; c++) {
            collect(x.next[c], prefix + c, queue);
        }
    }

    static void main() {

        Trie<Integer> trie = new Trie<>();
        for (int i = 0; i < Dataset.SENTENCES.size(); i++) {
            trie.put(Dataset.SENTENCES.get(i), i + 1);
        }

        System.out.println("Digite uma prefixo: ");
        Scanner scanner = new Scanner(System.in);
        String word = scanner.next();

        for (String key : trie.keysWithPrefix(word)) {
            System.out.println(key + " - " + trie.get(key));
        }


    }

}
