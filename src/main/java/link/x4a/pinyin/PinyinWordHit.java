package link.x4a.pinyin;

final class PinyinWordHit implements Comparable<PinyinWordHit> {

    private final int start;
    private final int end;
    private final String word;

    PinyinWordHit(int start, int end, String word) {
        this.start = start;
        this.end = end;
        this.word = word;
    }

    int getStart() {
        return start;
    }

    int getEnd() {
        return end;
    }

    String getWord() {
        return word;
    }

    int size() {
        return end - start + 1;
    }

    @Override
    public int compareTo(PinyinWordHit other) {
        if (start != other.start) {
            return start < other.start ? -1 : 1;
        }
        if (end != other.end) {
            return end < other.end ? -1 : 1;
        }
        if (word == null && other.word == null) {
            return 0;
        }
        if (word == null) {
            return -1;
        }
        if (other.word == null) {
            return 1;
        }
        return word.compareTo(other.word);
    }
}
