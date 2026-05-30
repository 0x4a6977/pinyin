package link.x4a.pinyin;


import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 字符串转拼音引擎，支持字典和{@link PinyinSegmentSelector}
 *
 * Created by guyacong on 2016/12/23.
 */

final class PinyinEngine {

    static final WordHitComparator WORD_HIT_COMPARATOR = new WordHitComparator();

    private PinyinEngine() {
        //no instance
    }

    static String toPinyin(final String inputStr, Pinyin.Config config, String separator) {
        List<PinyinDictionary> dictionaries = Collections.unmodifiableList(config.getPinyinDictionaries());
        PinyinWordTrie trie = PinyinTrieBuilder.build(config.getPinyinDictionaries());
        PinyinSegmentSelector selector = config.getSegmentSelector();

        return toPinyin(inputStr, trie, dictionaries, separator, selector);
    }

    static String toPinyin(final String inputStr, final PinyinWordTrie trie, final  List<PinyinDictionary> pinyinDictList,
            final String separator, final PinyinSegmentSelector selector) {
        if (inputStr == null || inputStr.length() == 0) {
            return inputStr;
        }


        if (trie == null || selector == null) {
            // 没有提供字典或选择器，按单字符转换输出
            StringBuffer resultPinyinStrBuf = new StringBuffer();
            for (int i = 0; i < inputStr.length(); i++) {
                resultPinyinStrBuf.append(Pinyin.toPinyin(inputStr.charAt(i)));
                if (i != inputStr.length() - 1) {
                    resultPinyinStrBuf.append(separator);
                }
            }
            return resultPinyinStrBuf.toString();
        }

        List<PinyinWordHit> selectedHits = selector.select(trie.parseText(inputStr));

        Collections.sort(selectedHits, WORD_HIT_COMPARATOR);

        StringBuffer resultPinyinStrBuf = new StringBuffer();

        int nextHitIndex = 0;

        for (int i = 0; i < inputStr.length();) {
            // 首先确认是否有以第i个字符作为begin的hit
            if (nextHitIndex < selectedHits.size() && i == selectedHits.get(nextHitIndex).getStart()) {
                // 有以第i个字符作为begin的hit
                String[] fromDicts = pinyinFromDict(selectedHits.get(nextHitIndex).getWord(), pinyinDictList);
                for (int j = 0; j < fromDicts.length; j++) {
                    resultPinyinStrBuf.append(fromDicts[j].toUpperCase());
                    if (j != fromDicts.length - 1) {
                        resultPinyinStrBuf.append(separator);
                    }
                }

                i = i + selectedHits.get(nextHitIndex).size();
                nextHitIndex++;
            } else {
                // 将第i个字符转为拼音
                resultPinyinStrBuf.append(Pinyin.toPinyin(inputStr.charAt(i)));
                i++;
            }

            if (i != inputStr.length()) {
                resultPinyinStrBuf.append(separator);
            }
        }

        return resultPinyinStrBuf.toString();
    }

    static String[] pinyinFromDict(String wordInDict, List<PinyinDictionary> pinyinDictSet) {
        if (pinyinDictSet != null) {
            for (PinyinDictionary dict : pinyinDictSet) {
                if (dict != null && dict.words() != null
                        && dict.words().contains(wordInDict)) {
                    return dict.toPinyin(wordInDict);
                }
            }
        }
        throw new IllegalArgumentException("No pinyin dict contains word: " + wordInDict);
    }

    static final class WordHitComparator implements Comparator<PinyinWordHit> {

        @Override
        public int compare(PinyinWordHit o1, PinyinWordHit o2) {
            if (o1.getStart() == o2.getStart()) {
                // 起点相同时，更长的排前面
                return (o1.size() < o2.size()) ? 1 : ((o1.size() == o2.size()) ? 0 : -1);
            } else {
                // 起点小的放前面
                return (o1.getStart() < o2.getStart()) ? -1 : ((o1.getStart() == o2.getStart()) ? 0 : 1);
            }
        }
    }

}
