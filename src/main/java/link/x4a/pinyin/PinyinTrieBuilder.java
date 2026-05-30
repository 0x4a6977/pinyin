package link.x4a.pinyin;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * Created by guyacong on 2016/12/28.
 */

final class PinyinTrieBuilder {

    private PinyinTrieBuilder() {
        //no instance
    }

    static PinyinWordTrie build(List<PinyinDictionary> pinyinDicts) {
        Set<String> all = new TreeSet<String>();

        if (pinyinDicts != null) {
            for (PinyinDictionary dict : pinyinDicts) {
                if (dict != null && dict.words() != null) {
                    all.addAll(dict.words());
                }
            }
            if (all.size() > 0) {
                PinyinWordTrie trie = new PinyinWordTrie();
                for (String key : all) {
                    trie.add(key);
                }
                return trie;
            }
        }

        return null;
    }
}
