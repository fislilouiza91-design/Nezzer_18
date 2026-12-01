package com.uc.webview.internal.stats;

import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class o {
    public static final HashSet a;
    public static final HashSet b;
    public static final HashSet c;
    public static final HashSet d;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        b = new HashSet();
        HashSet hashSet2 = new HashSet();
        c = hashSet2;
        HashSet hashSet3 = new HashSet();
        d = hashSet3;
        s6.a.b(hashSet, "jsi", "sdkpv", "sdksat", "sdkfs");
        s6.a.b(hashSet2, "bkpg", "wpk_pv", "proc_stats2", "jsi");
        s6.a.b(hashSet2, "sdkpv", "sdksat", "sdksus", "sdkfs");
        s6.a.b(hashSet2, "embed_req", "core_errpage", "u4cpns", "fea_s");
        hashSet2.add("css_s");
        hashSet2.add("con_s");
        hashSet3.add("sdksus");
        s6.a.b(hashSet3, "sdksat", "sdkpv", "sdkfs", "t1t3detail");
        s6.a.b(hashSet3, "media_stats", "fea_s", "css_s", "und_s");
    }
}
