package link.x4a.pinyin;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * Created by guyacong on 2016/12/28.
 */
//CHECKSTYLE:OFF
public class PinyinForwardLongestMatchSelectorTest {

    PinyinForwardLongestMatchSelector segmentSelector = new PinyinForwardLongestMatchSelector();

    @Test
    public void select_single_hit() throws Exception {
        List<PinyinWordHit> list = new ArrayList<PinyinWordHit>();
        list.add(new PinyinWordHit(0, 4, null));

        List<PinyinWordHit> result = segmentSelector.select(list);

        assertThat(result.size(), is(1));
        assertThat(result.get(0).getStart(), is(0));
        assertThat(result.get(0).getEnd(), is(4));

    }

    @Test
    public void select_multi_hit_no_overlap() throws Exception {
        List<PinyinWordHit> list = new ArrayList<PinyinWordHit>();
        list.add(new PinyinWordHit(0, 5, null));
        list.add(new PinyinWordHit(7, 8, null));
        list.add(new PinyinWordHit(9, 10, null));

        List<PinyinWordHit> result = segmentSelector.select(list);

        assertThat(result.size(), is(3));
        assertThat(result.get(0).getStart(), is(0));
        assertThat(result.get(0).getEnd(), is(5));

        assertThat(result.get(1).getStart(), is(7));
        assertThat(result.get(1).getEnd(), is(8));

        assertThat(result.get(2).getStart(), is(9));
        assertThat(result.get(2).getEnd(), is(10));

    }

    @Test
    public void select_multi_hit_with_overlap() throws Exception {
        List<PinyinWordHit> list = new ArrayList<PinyinWordHit>();
        list.add(new PinyinWordHit(0, 4, null));
        list.add(new PinyinWordHit(0, 4, null));
        list.add(new PinyinWordHit(0, 5, null));
        list.add(new PinyinWordHit(2, 3, null));
        list.add(new PinyinWordHit(2, 10, null));
        list.add(new PinyinWordHit(5, 7, null));
        list.add(new PinyinWordHit(7, 8, null));
        list.add(new PinyinWordHit(8, 9, null));

        List<PinyinWordHit> result = segmentSelector.select(list);

        assertThat(result.size(), is(2));
        assertThat(result.get(0).getStart(), is(0));
        assertThat(result.get(0).getEnd(), is(5));

        assertThat(result.get(1).getStart(), is(7));
        assertThat(result.get(1).getEnd(), is(8));

    }

    @Test
    public void select_null_return_null() throws Exception {

        List<PinyinWordHit> result = segmentSelector.select(null);

        assertThat(result, nullValue());

    }

}
//CHECKSTYLE:ON
