package com.huawei.hms.framework.common;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ContainerUtils {
    public static final String FIELD_DELIMITER = "&";
    public static final String KEY_VALUE_DELIMITER = "=";

    public static <K, V> boolean equals(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        boolean z12 = false;
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (map2.get(entry.getKey()) != entry.getValue()) {
                z12 = true;
                break;
            }
        }
        return !z12;
    }

    public static <K, V> int hashCode(Map<K, V> map) {
        return toString(map).hashCode();
    }

    public static <K, V> String toString(Map<K, V> map) {
        if (map == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int i13 = i12 + 1;
            if (i12 > 0) {
                sb2.append(FIELD_DELIMITER);
            }
            sb2.append(entry.getKey().toString());
            sb2.append("=");
            sb2.append(entry.getValue().toString());
            i12 = i13;
        }
        return sb2.toString();
    }

    public static <K> String toString(Set<K> set) {
        if (set == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (K k12 : set) {
            int i13 = i12 + 1;
            if (i12 > 0) {
                sb2.append(FIELD_DELIMITER);
            }
            sb2.append(k12.toString());
            i12 = i13;
        }
        return sb2.toString();
    }

    public static <K> String toString(List<K> list) {
        if (list == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (K k12 : list) {
            int i13 = i12 + 1;
            if (i12 > 0) {
                sb2.append(FIELD_DELIMITER);
            }
            sb2.append(k12.toString());
            i12 = i13;
        }
        return sb2.toString();
    }
}
