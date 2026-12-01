package com.taobao.metrickit.utils;

import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CollectionUtils {
    public static boolean addAll(Collection<Integer> collection, int[] iArr) {
        boolean zAdd = false;
        for (int i : iArr) {
            zAdd |= collection.add(Integer.valueOf(i));
        }
        return zAdd;
    }

    public static int[] concat(@NonNull int[] iArr, @NonNull int[] iArr2) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + iArr2.length);
        System.arraycopy(iArr2, 0, iArrCopyOf, iArr.length, iArr2.length);
        return iArrCopyOf;
    }

    public static boolean contains(int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static int[] toArray(@NonNull Set<Integer> set) {
        int[] iArr = new int[set.size()];
        int i = 0;
        for (Integer num : set) {
            if (num != null) {
                iArr[i] = num.intValue();
            }
            i++;
        }
        return iArr;
    }

    public static boolean contains(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str2 == null && str == null) {
                return true;
            }
            if (str2 != null && str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
