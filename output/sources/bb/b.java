package bb;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5743b;

    public b(int i12, int i13) {
        this.f5742a = i12;
        this.f5743b = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "204795550") ? ((Integer) iSurgeon.surgeon$dispatch("204795550", new Object[]{this})).intValue() : this.f5743b;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "888265349") ? ((Integer) iSurgeon.surgeon$dispatch("888265349", new Object[]{this})).intValue() : this.f5742a;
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
            if (this.f5742a == bVar.f5742a && this.f5743b == bVar.f5743b) {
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
        int i12 = this.f5742a;
        return ((i12 >>> 16) | (i12 << 16)) ^ this.f5743b;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "431098026")) {
            return (String) iSurgeon.surgeon$dispatch("431098026", new Object[]{this});
        }
        return this.f5742a + "x" + this.f5743b;
    }
}
