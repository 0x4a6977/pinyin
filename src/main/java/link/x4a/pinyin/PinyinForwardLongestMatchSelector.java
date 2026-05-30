package link.x4a.pinyin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * 正向最大匹配选择器
 *
 * Created by guyacong on 2016/12/28.
 */

final class PinyinForwardLongestMatchSelector implements PinyinSegmentSelector {

    static final PinyinEngine.WordHitComparator HIT_COMPARATOR = new PinyinEngine.WordHitComparator();

    @Override
    public List<PinyinWordHit> select(final Collection<PinyinWordHit> hits) {
        if (hits == null) {
            return null;
        }

        List<PinyinWordHit> results = new ArrayList<PinyinWordHit>(hits);

        Collections.sort(results, HIT_COMPARATOR);

        int endValueToRemove = -1;

        Set<PinyinWordHit> hitToRemove = new TreeSet<PinyinWordHit>();

        for (PinyinWordHit hit : results) {
            if (hit.getStart() > endValueToRemove && hit.getEnd() > endValueToRemove) {
                endValueToRemove = hit.getEnd();
            } else {
                hitToRemove.add(hit);
            }
        }

        results.removeAll(hitToRemove);

        return results;
    }
}
