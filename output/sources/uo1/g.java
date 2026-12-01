package uo1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Triple;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<T> implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f70907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Triple f70908c;

    public g(int i12, @Nullable String str, Triple triple) {
        this.f70906a = i12;
        this.f70907b = str;
        this.f70908c = triple;
    }

    public static <E> g<E> a(String str, @Nullable String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1653540478")) {
            return (g) iSurgeon.surgeon$dispatch("-1653540478", new Object[]{str, str2});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "18226654")) {
            return (g) iSurgeon2.surgeon$dispatch("18226654", new Object[]{str, str2, null});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon3, "-2072681670") ? (g) iSurgeon3.surgeon$dispatch("-2072681670", new Object[]{str, str2, null, null}) : new g<>(-1, str2, null);
    }

    public static g d(Triple triple) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "679225839")) {
            return (g) iSurgeon.surgeon$dispatch("679225839", new Object[]{triple});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2092897013")) {
            return (g) iSurgeon2.surgeon$dispatch("-2092897013", new Object[]{triple, null});
        }
        String.valueOf(0);
        return new g(0, null, triple);
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2132153797")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2132153797", new Object[]{this})).booleanValue();
        }
        return this.f70906a == 0;
    }

    @NonNull
    public final T c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629772060")) {
            return (T) iSurgeon.surgeon$dispatch("1629772060", new Object[]{this});
        }
        T t7 = (T) this.f70908c;
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException("model is null");
    }

    @NonNull
    public final Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165090059") ? iSurgeon.surgeon$dispatch("-165090059", new Object[]{this}) : super.clone();
    }
}
