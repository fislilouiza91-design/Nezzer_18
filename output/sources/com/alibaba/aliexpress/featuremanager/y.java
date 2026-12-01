package com.alibaba.aliexpress.featuremanager;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f9812o = kotlin.collections.r.g(0, 200, 500, 1024, 3072, 5120, 7168, 10240, 51200);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f9813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f9822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f9823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f9824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public String f9825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public String f9826n;

    public y(@NotNull String splits, @Nullable String str) {
        kotlin.jvm.internal.i.f(splits, "splits");
        this.f9813a = splits;
        this.f9814b = str;
        this.f9818f = -1;
        this.f9819g = -1L;
        this.f9820h = -1L;
        this.f9821i = -1L;
        this.f9822j = -1L;
        this.f9823k = -1L;
        this.f9824l = -1L;
        this.f9825m = "unknown";
        this.f9826n = "unknown";
    }

    public final void a() {
        this.f9815c = 0;
        this.f9816d = 0;
        this.f9817e = 0;
        this.f9818f = -1;
        this.f9819g = -1L;
        b(-1L);
        this.f9821i = -1L;
        this.f9822j = -1L;
        this.f9823k = -1L;
        this.f9824l = -1L;
        this.f9825m = "unknown";
        this.f9826n = "unknown";
    }

    public final void b(long j12) {
        int iD;
        if (this.f9820h != j12) {
            this.f9820h = j12;
            if (j12 > 0) {
                iD = kotlin.collections.r.d(f9812o, Integer.valueOf((int) (j12 >>> 10)));
                if (iD < 0) {
                    iD = Math.max((-(iD + 1)) - 1, 0);
                }
            } else {
                iD = -1;
            }
            this.f9818f = iD;
        }
    }
}
