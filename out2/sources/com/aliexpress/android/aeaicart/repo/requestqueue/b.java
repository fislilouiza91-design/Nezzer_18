package com.aliexpress.android.aeaicart.repo.requestqueue;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public List<a> a;

    @Nullable
    public Map<String, a> b;
    public boolean c;

    @Nullable
    public a d;

    @Nullable
    public final a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1081532515") ? (a) iSurgeon.surgeon$dispatch("1081532515", new Object[]{this}) : this.d;
    }

    @Nullable
    public final List<a> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1575415176") ? (List) iSurgeon.surgeon$dispatch("1575415176", new Object[]{this}) : this.a;
    }

    @Nullable
    public final Map<String, a> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "973006980") ? (Map) iSurgeon.surgeon$dispatch("973006980", new Object[]{this}) : this.b;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1062377014") ? ((Boolean) iSurgeon.surgeon$dispatch("-1062377014", new Object[]{this})).booleanValue() : this.c;
    }

    public final void e(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2089817287")) {
            iSurgeon.surgeon$dispatch("-2089817287", new Object[]{this, aVar});
        } else {
            this.d = aVar;
        }
    }

    public final void f(@Nullable List<a> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1340129092")) {
            iSurgeon.surgeon$dispatch("1340129092", new Object[]{this, list});
        } else {
            this.a = list;
        }
    }

    public final void g(@Nullable Map<String, a> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "332379274")) {
            iSurgeon.surgeon$dispatch("332379274", new Object[]{this, map});
        } else {
            this.b = map;
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-405346238")) {
            iSurgeon.surgeon$dispatch("-405346238", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }
}
