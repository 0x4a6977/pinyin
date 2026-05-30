package link.x4a.pinyin;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * Created by guyacong on 2017/1/1.
 */
public class PinyinTrieBuilderTest {

    @Test
    public void build_null_should_return_null() throws Exception {
        assertThat(PinyinTrieBuilder.build(null), nullValue());
    }

    @Test
    public void build_empty_list_should_return_null() throws Exception {
        List<PinyinDictionary> dicts = new ArrayList<PinyinDictionary>();

        assertThat(PinyinTrieBuilder.build(dicts), nullValue());
    }

    @Test
    public void build_empty_dicts_should_return_null() throws Exception {
        List<PinyinDictionary> dicts = new ArrayList<PinyinDictionary>();
        dicts.add(new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                return null;
            }
        });

        assertThat(PinyinTrieBuilder.build(dicts), nullValue());
    }

    @Test
    public void build_null_item__should_return_null() throws Exception {
        List<PinyinDictionary> dicts = new ArrayList<PinyinDictionary>();
        dicts.add(null);

        assertThat(PinyinTrieBuilder.build(dicts), nullValue());
    }

    @Test
    public void build_nonnull_should_return_trie() throws Exception {
        List<PinyinDictionary> dicts = new ArrayList<PinyinDictionary>();
        dicts.add(new PinyinMapDictionary() {
            @Override
            public Map<String, String[]> mapping() {
                Map<String, String[]> map = new HashMap<String, String[]>();
                map.put("1", null);
                return map;
            }
        });

        assertThat(PinyinTrieBuilder.build(dicts), notNullValue());
    }

}
