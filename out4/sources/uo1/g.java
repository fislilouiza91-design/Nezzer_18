package uo1;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Triple;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g<T> implements Cloneable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;

    @Nullable
    public final String b;
    public final Triple c;

    public g(int i, @Nullable String str, Triple triple) {
        this.a = i;
        this.b = str;
        this.c = triple;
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
        return this.a == 0;
    }

    @NonNull
    public final T c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629772060")) {
            return (T) iSurgeon.surgeon$dispatch("1629772060", new Object[]{this});
        }
        T t = (T) this.c;
        if (t != null) {
            return t;
        }
        throw new NullPointerException("model is null");
    }

    @NonNull
    public final Object clone() throws CloneNotSupportedException {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-165090059") ? iSurgeon.surgeon$dispatch("-165090059", new Object[]{this}) : super.clone();
    }
}
