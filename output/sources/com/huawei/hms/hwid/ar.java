package com.huawei.hms.hwid;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<Integer> f47386a;

    static {
        HashSet hashSet = new HashSet();
        f47386a = hashSet;
        hashSet.add(0);
    }

    public static int a(int i12) {
        return f47386a.contains(Integer.valueOf(i12)) ? 0 : 1;
    }
}
