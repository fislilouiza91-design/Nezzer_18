package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SymbolTable {
    private final int indexMask;
    private final Entry[] symbols;

    public static class Entry {
        final char[] chars;
        final int hashCode;
        final String value;

        public Entry(String str, int i12) {
            this.value = str;
            this.chars = str.toCharArray();
            this.hashCode = i12;
        }
    }

    public SymbolTable(int i12) {
        this.indexMask = i12 - 1;
        this.symbols = new Entry[i12];
        addSymbol("$ref", 0, 4, 1185263);
        addSymbol(JSON.DEFAULT_TYPE_KEY, 0, 5, 62680954);
    }

    private static String subString(String str, int i12, int i13) {
        char[] cArr = new char[i13];
        str.getChars(i12, i13 + i12, cArr, 0);
        return new String(cArr);
    }

    public String addSymbol(char[] cArr, int i12, int i13, int i14) {
        int i15 = this.indexMask & i14;
        Entry entry = this.symbols[i15];
        if (entry == null) {
            String strIntern = new String(cArr, i12, i13).intern();
            this.symbols[i15] = new Entry(strIntern, i14);
            return strIntern;
        }
        if (i14 == entry.hashCode && i13 == entry.chars.length) {
            for (int i16 = 0; i16 < i13; i16++) {
                if (cArr[i12 + i16] == entry.chars[i16]) {
                }
            }
            return entry.value;
        }
        return new String(cArr, i12, i13);
    }

    public String addSymbol(String str, int i12, int i13, int i14) {
        int i15 = this.indexMask & i14;
        Entry entry = this.symbols[i15];
        if (entry != null) {
            if (i14 == entry.hashCode && i13 == entry.chars.length && str.regionMatches(i12, entry.value, 0, i13)) {
                return entry.value;
            }
            return subString(str, i12, i13);
        }
        if (i13 != str.length()) {
            str = subString(str, i12, i13);
        }
        String strIntern = str.intern();
        this.symbols[i15] = new Entry(strIntern, i14);
        return strIntern;
    }
}
