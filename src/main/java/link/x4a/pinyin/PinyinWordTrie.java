package link.x4a.pinyin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class PinyinWordTrie {

    private final Node root = new Node();

    void add(String word) {
        if (word == null || word.length() == 0) {
            return;
        }
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            Character c = Character.valueOf(word.charAt(i));
            Node next = node.children.get(c);
            if (next == null) {
                next = new Node();
                node.children.put(c, next);
            }
            node = next;
        }
        node.word = word;
    }

    List<PinyinWordHit> parseText(String text) {
        List<PinyinWordHit> hits = new ArrayList<PinyinWordHit>();
        if (text == null || text.length() == 0) {
            return hits;
        }
        for (int start = 0; start < text.length(); start++) {
            Node node = root;
            for (int index = start; index < text.length(); index++) {
                node = node.children.get(Character.valueOf(text.charAt(index)));
                if (node == null) {
                    break;
                }
                if (node.word != null) {
                    hits.add(new PinyinWordHit(start, index, node.word));
                }
            }
        }
        return hits;
    }

    boolean containsMatch(String text) {
        return !parseText(text).isEmpty();
    }

    private static final class Node {
        private final Map<Character, Node> children = new HashMap<Character, Node>();
        private String word;
    }
}
