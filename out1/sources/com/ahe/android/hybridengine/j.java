package com.ahe.android.hybridengine;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.model.AHELongSparseArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static ub0.d.b f5185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static ub0.d.a f5186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static ub0.g f5187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ub0.d.f f5188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static ub0.i f5189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static ub0.b f5190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static ub0.d.e f5191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static ub0.j f5192o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AHELongSparseArray<v4.a> f5178a = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AHELongSparseArray<String> f5179b = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AHELongSparseArray<a1> f5180c = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AHELongSparseArray<String> f5181d = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5182e = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AHELongSparseArray<String> f5183f = new AHELongSparseArray<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AHELongSparseArray<com.ahe.android.hybridengine.widget.u> f5184g = new AHELongSparseArray<>(50);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final ConcurrentHashMap f5193p = new ConcurrentHashMap();

    static {
        k.a();
    }

    public static com.ahe.android.hybridengine.widget.s a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "687441827")) {
            return (com.ahe.android.hybridengine.widget.s) iSurgeon.surgeon$dispatch("687441827", new Object[0]);
        }
        return null;
    }

    @Nullable
    public static m4.b b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2035003133") ? (m4.b) iSurgeon.surgeon$dispatch("-2035003133", new Object[0]) : f5189l;
    }

    public static IAHEHardwareInterface c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1094126276") ? (IAHEHardwareInterface) iSurgeon.surgeon$dispatch("-1094126276", new Object[0]) : f5188k;
    }

    public static com.ahe.android.hybridengine.widget.w d(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "851857457") ? (com.ahe.android.hybridengine.widget.w) iSurgeon.surgeon$dispatch("851857457", new Object[]{aHERuntimeContext}) : f5186i;
    }

    public static com.ahe.android.hybridengine.widget.x e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-479304181") ? (com.ahe.android.hybridengine.widget.x) iSurgeon.surgeon$dispatch("-479304181", new Object[0]) : f5187j;
    }

    public static com.ahe.android.hybridengine.widget.y f(AHERuntimeContext aHERuntimeContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1534976663") ? (com.ahe.android.hybridengine.widget.y) iSurgeon.surgeon$dispatch("1534976663", new Object[]{aHERuntimeContext}) : f5185h;
    }

    public static com.ahe.android.hybridengine.widget.z g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1260114435") ? (com.ahe.android.hybridengine.widget.z) iSurgeon.surgeon$dispatch("-1260114435", new Object[0]) : f5190m;
    }

    public static Map<String, Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2081085645") ? (Map) iSurgeon.surgeon$dispatch("-2081085645", new Object[0]) : f5193p;
    }

    public static com.ahe.android.hybridengine.widget.t i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1763122711") ? (com.ahe.android.hybridengine.widget.t) iSurgeon.surgeon$dispatch("1763122711", new Object[0]) : f5192o;
    }

    public static AHELongSparseArray<a1> j() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1396217303") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("-1396217303", new Object[0]) : f5180c;
    }

    public static AHELongSparseArray<v4.a> k() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1208346888") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("-1208346888", new Object[0]) : f5178a;
    }

    public static AHELongSparseArray<com.ahe.android.hybridengine.widget.u> l() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1534424511") ? (AHELongSparseArray) iSurgeon.surgeon$dispatch("1534424511", new Object[0]) : f5182e;
    }

    public static z0 m() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1839612575") ? (z0) iSurgeon.surgeon$dispatch("1839612575", new Object[0]) : f5191n;
    }
}
