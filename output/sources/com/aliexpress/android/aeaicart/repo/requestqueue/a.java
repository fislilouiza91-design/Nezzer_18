package com.aliexpress.android.aeaicart.repo.requestqueue;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public String f16458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Integer f16460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public Integer f16462e;

    @Nullable
    public final String a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-129363175") ? (String) iSurgeon.surgeon$dispatch("-129363175", new Object[]{this}) : this.f16458a;
    }

    public final boolean b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1064967397") ? ((Boolean) iSurgeon.surgeon$dispatch("1064967397", new Object[]{this})).booleanValue() : this.f16459b;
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
        return InstrumentAPI.support(iSurgeon, "-1158345066") ? ((Boolean) iSurgeon.surgeon$dispatch("-1158345066", new Object[]{this})).booleanValue() : this.f16461d;
    }

    @Nullable
    public final Integer e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2141977331") ? (Integer) iSurgeon.surgeon$dispatch("-2141977331", new Object[]{this}) : this.f16462e;
    }

    @Nullable
    public final Integer f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "811163230") ? (Integer) iSurgeon.surgeon$dispatch("811163230", new Object[]{this}) : this.f16460c;
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1110383131")) {
            iSurgeon.surgeon$dispatch("-1110383131", new Object[]{this, str});
        } else {
            this.f16458a = str;
        }
    }

    public final void h(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1177527687")) {
            iSurgeon.surgeon$dispatch("1177527687", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f16459b = z12;
        }
    }

    public final void i(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235784714")) {
            iSurgeon.surgeon$dispatch("-235784714", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f16461d = z12;
        }
    }

    public final void j(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-669518499")) {
            iSurgeon.surgeon$dispatch("-669518499", new Object[]{this, num});
        } else {
            this.f16462e = num;
        }
    }

    public final void k(@Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2002293292")) {
            iSurgeon.surgeon$dispatch("2002293292", new Object[]{this, num});
        } else {
            this.f16460c = num;
        }
    }
}
