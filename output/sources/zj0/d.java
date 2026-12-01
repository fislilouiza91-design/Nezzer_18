package zj0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75394b;

    public final int a(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1551229758")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1551229758", new Object[]{this, Boolean.valueOf(z12)})).intValue();
        }
        if (z12) {
            return 1;
        }
        return this.f75394b + 1;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "125588891") ? ((Boolean) iSurgeon.surgeon$dispatch("125588891", new Object[]{this})).booleanValue() : this.f75393a;
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480839462")) {
            iSurgeon.surgeon$dispatch("1480839462", new Object[]{this});
        } else {
            this.f75394b++;
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-26041660")) {
            iSurgeon.surgeon$dispatch("-26041660", new Object[]{this});
        } else {
            this.f75394b = 0;
            this.f75393a = false;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-502054978")) {
            iSurgeon.surgeon$dispatch("-502054978", new Object[]{this});
        } else {
            this.f75393a = true;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1861078323")) {
            iSurgeon.surgeon$dispatch("1861078323", new Object[]{this});
        } else {
            this.f75393a = false;
        }
    }
}
