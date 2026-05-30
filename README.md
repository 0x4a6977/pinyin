# x4a-pinyin

Pure Java Chinese pinyin conversion library.

## Origin

This project is a cleaned Java-only extraction of the core code from
`TinyPinyin-master/lib`.

The retained part is the Chinese character to pinyin table, dictionary override
model, and word matching conversion flow. The Android modules, sample app,
JMH benchmark, Gradle scripts, old publishing setup, and unrelated project
files were removed.

The original TinyPinyin project is MIT licensed. This project keeps the same
license; see `LICENSE`.

## Coordinates

```xml
<dependency>
    <groupId>link.x4a</groupId>
    <artifactId>pinyin</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
```

## Usage

```java
import link.x4a.pinyin.Pinyin;

String value = Pinyin.toPinyin("张三", " ");
// ZHANG SAN

String compact = Pinyin.toPinyin("重庆", "");
// ZHONGQING without custom dict
```

For polyphone words, initialize a dictionary or pass `PinyinOverrides`:

```java
String value = Pinyin.toPinyin("重庆", " ", new PinyinOverrides().add("重庆", "CHONG QING"));
```

## Scope

- Core single-character Chinese to pinyin conversion.
- Optional word dictionary support through `PinyinDictionary` / `PinyinMapDictionary`.
- Optional one-off overrides through `PinyinOverrides`.
- Pure Java 8 compatible jar.
- No Android modules, samples, JMH benchmark, or legacy publishing scripts.

## Dependency Notes

Runtime dependencies: none.

Test dependencies:

- `junit:junit`: runs the unit tests.
- `com.belerweb:pinyin4j`: used only in tests as a reference implementation for
  validating the built-in character pinyin table. It is not packaged or required
  at runtime.

Removed during cleanup:

- `org.ahocorasick:ahocorasick`: the original code used it only for `Trie` and
  `Emit` in custom word matching. This project replaced that with a small
  internal trie (`PinyinWordTrie` / `PinyinWordHit`) to avoid a runtime
  dependency for a narrow use case.
- Explicit `org.hamcrest:hamcrest-library`: the tests only need matchers already
  available through JUnit's test dependency.

## License

This project is derived from TinyPinyin and keeps its MIT license. See `LICENSE`.
