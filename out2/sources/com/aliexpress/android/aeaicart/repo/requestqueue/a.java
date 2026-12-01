package com.aliexpress.android.aeaicart.repo.requestqueue;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;
    public boolean b;

    @Nullable
    public Integer c;
    public boolean d;

    @Nullable
    public Integer e;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-129363175") ? (String) iSurgeon.surgeon$dispatch("-129363175", new Object[]{this}) : this.a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064967397") ? ((Boolean) iSurgeon.surgeon$dispatch("1064967397", new Object[]{this})).booleanValue() : this.b;
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951677133")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-951677133", new Object[]{this})).booleanValue();
        }
        return false;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1158345066") ? ((Boolean) iSurgeon.surgeon$dispatch("-1158345066", new Object[]{this})).booleanValue() : this.d;
    }

    @Nullable
    public final Integer e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2141977331") ? (Integer) iSurgeon.surgeon$dispatch("-2141977331", new Object[]{this}) : this.e;
    }

    @Nullable
    public final Integer f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811163230") ? (Integer) iSurgeon.surgeon$dispatch("811163230", new Object[]{this}) : this.c;
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110383131")) {
            iSurgeon.surgeon$dispatch("-1110383131", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177527687")) {
            iSurgeon.surgeon$dispatch("1177527687", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    public final void i(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235784714")) {
            iSurgeon.surgeon$dispatch("-235784714", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.d = z;
        }
    }

    public final void j(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669518499")) {
            iSurgeon.surgeon$dispatch("-669518499", new Object[]{this, num});
        } else {
            this.e = num;
        }
    }

    public final void k(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002293292")) {
            iSurgeon.surgeon$dispatch("2002293292", new Object[]{this, num});
        } else {
            this.c = num;
        }
    }
}
