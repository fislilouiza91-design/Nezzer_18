package com.ahe.android.hybridengine.videoc;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w5.c;
import y5.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AHEVideoControlConfig<VideoData> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5361b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Comparator<VideoData> f5363d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5366g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5362c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5364e = false;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PlayOrder {
    }

    public static AHEVideoControlConfig<c> h() {
        AHEVideoControlConfig<VideoData> aHEVideoControlConfig;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1163711223")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("1163711223", new Object[0]);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1789082168")) {
            aHEVideoControlConfig = (AHEVideoControlConfig) iSurgeon2.surgeon$dispatch("-1789082168", new Object[0]);
        } else {
            AHEVideoControlConfig<VideoData> aHEVideoControlConfigC = new AHEVideoControlConfig().g(0.8f).b(1).c(300L);
            aHEVideoControlConfigC.getClass();
            ISurgeon iSurgeon3 = $surgeonFlag;
            aHEVideoControlConfig = InstrumentAPI.support(iSurgeon3, "1397136105") ? (AHEVideoControlConfig) iSurgeon3.surgeon$dispatch("1397136105", new Object[]{aHEVideoControlConfigC, 0}) : aHEVideoControlConfigC;
        }
        return aHEVideoControlConfig.f(new g());
    }

    public final void a(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1775363742")) {
        } else {
            this.f5364e = z10;
        }
    }

    public final AHEVideoControlConfig<VideoData> b(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851294432")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("1851294432", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f5365f = Math.max(1, i10);
        return this;
    }

    public final AHEVideoControlConfig<VideoData> c(long j10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1432768223")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("1432768223", new Object[]{this, Long.valueOf(j10)});
        }
        this.f5361b = Math.max(j10, 0L);
        return this;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "58238539")) {
        } else {
            this.f5366g = true;
        }
    }

    @SafeVarargs
    public final void e(Class... clsArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1172330443")) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1166518059")) {
            return;
        }
        HashMap map = this.f5362c;
        List arrayList = (List) map.get("video");
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        arrayList.addAll(Arrays.asList(clsArr));
        map.put("video", arrayList);
    }

    public final AHEVideoControlConfig<VideoData> f(@NonNull Comparator<VideoData> comparator) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1636585007")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("1636585007", new Object[]{this, comparator});
        }
        this.f5363d = comparator;
        return this;
    }

    public final AHEVideoControlConfig<VideoData> g(float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-966970241")) {
            return (AHEVideoControlConfig) iSurgeon.surgeon$dispatch("-966970241", new Object[]{this, Float.valueOf(f10)});
        }
        if (f10 > 1.0f || f10 < 0.0f) {
            f10 = 0.8f;
        }
        this.f5360a = f10;
        return this;
    }

    public final int i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-528843764") ? ((Integer) iSurgeon.surgeon$dispatch("-528843764", new Object[]{this})).intValue() : this.f5365f;
    }

    public final long j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1417018575") ? ((Long) iSurgeon.surgeon$dispatch("1417018575", new Object[]{this})).longValue() : this.f5361b;
    }

    public final int k() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1835161379")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1835161379", new Object[]{this})).intValue();
        }
        return 0;
    }

    @NonNull
    public final Map<String, List<Class<? extends AHEWidgetNode>>> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "414159963") ? (Map) iSurgeon.surgeon$dispatch("414159963", new Object[]{this}) : this.f5362c;
    }

    @Nullable
    public final Comparator<VideoData> m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1958627403") ? (Comparator) iSurgeon.surgeon$dispatch("1958627403", new Object[]{this}) : this.f5363d;
    }

    public final float n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1060994599") ? ((Float) iSurgeon.surgeon$dispatch("1060994599", new Object[]{this})).floatValue() : this.f5360a;
    }

    public final boolean o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-859359242")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-859359242", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean p() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "868313256")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("868313256", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean q() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "881571082") ? ((Boolean) iSurgeon.surgeon$dispatch("881571082", new Object[]{this})).booleanValue() : this.f5364e;
    }

    public final boolean r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "304109865") ? ((Boolean) iSurgeon.surgeon$dispatch("304109865", new Object[]{this})).booleanValue() : this.f5366g;
    }

    public final void s(@NonNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006253217")) {
            return;
        }
        HashSet hashSet = new HashSet();
        HashMap map = this.f5362c;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll((List) it.next());
        }
        map.clear();
        map.put(str, new ArrayList(hashSet));
    }
}
