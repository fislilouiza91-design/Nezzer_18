package com.alibaba.aliexpress.featuremanager;

import androidx.p004work.Data;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHEDataParserDeviceLevel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class y {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final List<Integer> f7707o = kotlin.collections.r.g(new Integer[]{0, 200, 500, 1024, 3072, 5120, 7168, Integer.valueOf(Data.MAX_DATA_BYTES), 51200});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f7708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f7709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f7713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f7715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f7716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f7717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7718k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7719l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public String f7720m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public String f7721n;

    public y(@NotNull String str, @Nullable String str2) {
        kotlin.jvm.internal.i.f(str, "splits");
        this.f7708a = str;
        this.f7709b = str2;
        this.f7713f = -1;
        this.f7714g = -1L;
        this.f7715h = -1L;
        this.f7716i = -1L;
        this.f7717j = -1L;
        this.f7718k = -1L;
        this.f7719l = -1L;
        this.f7720m = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
        this.f7721n = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    public final void a() {
        this.f7710c = 0;
        this.f7711d = 0;
        this.f7712e = 0;
        this.f7713f = -1;
        this.f7714g = -1L;
        b(-1L);
        this.f7716i = -1L;
        this.f7717j = -1L;
        this.f7718k = -1L;
        this.f7719l = -1L;
        this.f7720m = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
        this.f7721n = AHEDataParserDeviceLevel.PARAM_LEVEL_UNKNOWN;
    }

    public final void b(long j10) {
        int iD;
        if (this.f7715h != j10) {
            this.f7715h = j10;
            if (j10 > 0) {
                iD = kotlin.collections.r.d(f7707o, Integer.valueOf((int) (j10 >>> 10)));
                if (iD < 0) {
                    iD = Math.max((-(iD + 1)) - 1, 0);
                }
            } else {
                iD = -1;
            }
            this.f7713f = iD;
        }
    }
}
