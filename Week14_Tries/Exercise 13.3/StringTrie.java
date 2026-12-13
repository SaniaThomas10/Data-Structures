import java.util.HashMap;
import java.util.Map;

public class StringTrie {

    private static class Node {

        HashMap<Character, Node> children = new HashMap<>();

        Node parent;
        char character;

        boolean isEndOfWord;

        String word;
        String minimum;
    }

    private final Node root = new Node();
    private int n = 0;

    public int size() {
        return n;
    }

    public boolean add(String s) {

        Node current = root;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (!current.children.containsKey(c)) {

                Node newNode = new Node();

                newNode.parent = current;
                newNode.character = c;

                current.children.put(c, newNode);
            }

            current = current.children.get(c);
        }

        if (current.isEndOfWord) {
            return false;
        }

        current.isEndOfWord = true;
        current.word = s;

        n++;

        updateMinimum(current);

        return true;
    }

    public boolean remove(String s) {

        Node current = root;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            current = current.children.get(c);

            if (current == null) {
                return false;
            }
        }

        if (!current.isEndOfWord) {
            return false;
        }

        current.isEndOfWord = false;
        current.word = null;

        n--;

        while (current != root
                && !current.isEndOfWord
                && current.children.isEmpty()) {

            Node parent = current.parent;

            parent.children.remove(current.character);

            current = parent;
        }

        updateMinimum(current);

        return true;
    }

    public String find(String s) {

        Node current = root;

        String candidate = null;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            Node greater = null;

            int smallestCharacter = Integer.MAX_VALUE;

            for (Map.Entry<Character, Node> entry
                    : current.children.entrySet()) {

                char key = entry.getKey();

                if (key > c && key < smallestCharacter) {

                    smallestCharacter = key;
                    greater = entry.getValue();
                }
            }

            if (greater != null) {
                candidate = greater.minimum;
            }

            current = current.children.get(c);

            if (current == null) {
                return candidate;
            }
        }

        if (current.minimum != null) {
            return current.minimum;
        }

        return candidate;
    }

    private void updateMinimum(Node current) {

        while (current != null) {

            if (current.isEndOfWord) {

                current.minimum = current.word;

            } else {

                Node smallestChild = null;

                int smallestCharacter = Integer.MAX_VALUE;

                for (Map.Entry<Character, Node> entry
                        : current.children.entrySet()) {

                    char key = entry.getKey();

                    if (key < smallestCharacter) {

                        smallestCharacter = key;
                        smallestChild = entry.getValue();
                    }
                }

                if (smallestChild == null) {
                    current.minimum = null;
                } else {
                    current.minimum = smallestChild.minimum;
                }
            }

            current = current.parent;
        }
    }
}