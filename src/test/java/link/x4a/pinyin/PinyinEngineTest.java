package link.x4a.pinyin;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static link.x4a.pinyin.PinyinTrieBuilder.build;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.core.Is.is;

/**
 * Created by guyacong on 2016/12/23.
 */
public class PinyinEngineTest {

    List<PinyinDictionary> dictionaries;

    @Before
    public void setUp() {
        dictionaries = new ArrayList<PinyinDictionary>();
    }

    @Test
    public void toPinyin_withOneDict() throws Exception {
        dictionaries.add(new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                Map<String, String[]> map = new HashMap<String, String[]>();
                map.put("重庆", new String[]{"CHONG", "QING"});
                map.put("长安", new String[]{"CHANG", "AN"});
                map.put("四川", new String[]{"SI", "CHUAN"});
                return map;
            }
        });
        String result = PinyinEngine.toPinyin("重庆和长安都很棒!四川", build(dictionaries), dictionaries, ",", new PinyinForwardLongestMatchSelector());

        String expect = "CHONG,QING,HE,CHANG,AN,DOU,HEN,BANG,!,SI,CHUAN";
        assertThat(expect, is(result));
    }

    @Test
    public void toPinyin_withZeroDict() throws Exception {
        dictionaries.clear();
        String result = PinyinEngine.toPinyin("重庆和长安都很棒!", build(dictionaries), dictionaries, ",", new PinyinForwardLongestMatchSelector());

        String expect = "ZHONG,QING,HE,ZHANG,AN,DOU,HEN,BANG,!";
        assertThat(expect, is(result));
    }

    @Test
    public void toPinyin_withNullDict() throws Exception {
        String result = PinyinEngine.toPinyin("重庆和长安都很棒!", null, null, ",", new PinyinForwardLongestMatchSelector());

        String expect = "ZHONG,QING,HE,ZHANG,AN,DOU,HEN,BANG,!";
        assertThat(expect, is(result));
    }

    @Test
    public void toPinyin_withMultiDict() throws Exception {
        // First one wins，按照顺序匹配
        dictionaries.add(new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                Map<String, String[]> map = new HashMap<String, String[]>();
                map.put("重庆", new String[]{"CHONG", "QING"});
                return map;
            }
        });

        dictionaries.add(new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                Map<String, String[]> map = new HashMap<String, String[]>();
                map.put("重庆", new String[]{"NOT", "MATCH"});
                map.put("长安", new String[]{"CHANG", "AN"});
                return map;
            }
        });
        String result = PinyinEngine.toPinyin("重庆和长安都很棒!", build(dictionaries), dictionaries,  ",", new PinyinForwardLongestMatchSelector());

        String expect = "CHONG,QING,HE,CHANG,AN,DOU,HEN,BANG,!";
        assertThat(expect, is(result));
    }

}
