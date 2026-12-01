package bb;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4518b;

    public b(int i10, int i11) {
        this.f4517a = i10;
        this.f4518b = i11;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "204795550") ? ((Integer) iSurgeon.surgeon$dispatch("204795550", new Object[]{this})).intValue() : this.f4518b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "888265349") ? ((Integer) iSurgeon.surgeon$dispatch("888265349", new Object[]{this})).intValue() : this.f4517a;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1917708515")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1917708515", new Object[]{this, obj})).booleanValue();
        }
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f4517a == bVar.f4517a && this.f4518b == bVar.f4518b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2112486758")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-2112486758", new Object[]{this})).intValue();
        }
        int i10 = this.f4517a;
        return ((i10 >>> 16) | (i10 << 16)) ^ this.f4518b;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431098026")) {
            return (String) iSurgeon.surgeon$dispatch("431098026", new Object[]{this});
        }
        return this.f4517a + "x" + this.f4518b;
    }
}
