package link.x4a.pinyin;

import java.util.HashMap;
import java.util.Map;

public final class PinyinOverrides {
    private final Map<String, String[]> overrides = new HashMap<String, String[]>();

    public PinyinOverrides add(char c, String pinyin) {
        overrides.put(String.valueOf(c), new String[]{pinyin});
        return this;
    }

    public PinyinOverrides add(String str, String pinyin) {
        overrides.put(str, new String[]{pinyin});
        return this;
    }

    String toPinyin(char c) {
        String[] pinyin = overrides.get(String.valueOf(c));
        return pinyin == null || pinyin.length == 0 ? null : pinyin[0];
    }

    PinyinMapDictionary toPinyinMapDictionary() {
        return new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                return overrides;
            }
        };
    }
}
